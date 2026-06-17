package com.example.ui

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import retrofit2.HttpException

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AppRepository(application)

    // Current Session
    private val _currentUserEmail = MutableStateFlow<String?>(null)
    val currentUserEmail: StateFlow<String?> = _currentUserEmail.asStateFlow()

    // Observe user profile reactively when logged in
    val currentUser: StateFlow<User?> = _currentUserEmail
        .flatMapLatest { email ->
            if (email != null) repository.getUserFlow(email) else flowOf(null)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    // Observe current user's quiz progress
    val userProgress: StateFlow<List<QuizProgress>> = _currentUserEmail
        .flatMapLatest { email ->
            if (email != null) repository.getUserProgressFlow(email) else flowOf(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // All stations flow
    val allStations: StateFlow<List<FireStation>> = repository.getStationsFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // All competitors flow (Leaderboard support)
    private val _competitors = repository.getCompetitorsFlow()
    val leaderboard: StateFlow<List<LeaderboardItem>> = combine(
        _competitors,
        currentUser,
        userProgress
    ) { compList, user, progressList ->
        val list = mutableListOf<LeaderboardItem>()
        
        // Add existing competitors
        compList.forEach { comp ->
            list.add(
                LeaderboardItem(
                    name = comp.name,
                    designation = comp.designation,
                    team = comp.team,
                    score = comp.score,
                    avatarIndex = comp.avatarIndex,
                    isCurrentUser = false
                )
            )
        }

        // Add current user if logged in
        if (user != null) {
            val totalQuizScore = progressList.sumOf { it.score }
            list.add(
                LeaderboardItem(
                    name = user.name,
                    designation = user.designation,
                    team = "আমার স্টেশন (My Station)",
                    score = totalQuizScore * 50, // 50 points per correct answer
                    avatarIndex = user.avatarIndex,
                    isCurrentUser = true
                )
            )
        }

        // Sort by score descending
        list.sortByDescending { it.score }
        list
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Auth States
    val loginEmail = MutableStateFlow("")
    val loginPassword = MutableStateFlow("")
    val authError = MutableStateFlow<String?>(null)

    val regName = MutableStateFlow("")
    val regDesignation = MutableStateFlow("ফায়ার ফাইটার (Firefighter)")
    val regPin = MutableStateFlow("")
    val regMobile = MutableStateFlow("")
    val regEmail = MutableStateFlow("")
    val regPassword = MutableStateFlow("")
    val regError = MutableStateFlow<String?>(null)
    val regSuccess = MutableStateFlow(false)

    // Language selector state ("bn" / "en")
    val appLanguage = currentUser.map { it?.selectedLanguage ?: "bn" }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "bn")

    // Stations Search
    val stationSearchQuery = MutableStateFlow("")
    val filteredStations = combine(allStations, stationSearchQuery) { stations, query ->
        if (query.isBlank()) {
            stations
        } else {
            stations.filter {
                it.nameBn.contains(query, ignoreCase = true) ||
                it.nameEn.contains(query, ignoreCase = true) ||
                it.divisionBn.contains(query, ignoreCase = true) ||
                it.divisionEn.contains(query, ignoreCase = true)
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Quiz Mode States
    private val _activeQuizModule = MutableStateFlow<TrainingModule?>(null)
    val activeQuizModule: StateFlow<TrainingModule?> = _activeQuizModule.asStateFlow()

    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex: StateFlow<Int> = _currentQuestionIndex.asStateFlow()

    private val _selectedOptionIndex = MutableStateFlow(-1)
    val selectedOptionIndex: StateFlow<Int> = _selectedOptionIndex.asStateFlow()

    private val _isAnswerSubmitted = MutableStateFlow(false)
    val isAnswerSubmitted: StateFlow<Boolean> = _isAnswerSubmitted.asStateFlow()

    private val _quizScore = MutableStateFlow(0)
    val quizScore: StateFlow<Int> = _quizScore.asStateFlow()

    private val _quizFinished = MutableStateFlow(false)
    val quizFinished: StateFlow<Boolean> = _quizFinished.asStateFlow()

    init {
        viewModelScope.launch {
            repository.checkAndPrepopulate()
            val existingUser = repository.getFirstUser()
            if (existingUser != null) {
                _currentUserEmail.value = existingUser.email
            }
        }
    }

    // Auth Actions
    fun handleLogin(onSuccess: () -> Unit) {
        val email = loginEmail.value.trim()
        val password = loginPassword.value

        if (email.isBlank() || password.isBlank()) {
            authError.value = "অনুগ্রহ করে জিমেইল এবং পাসওয়ার্ড প্রদান করুন।"
            return
        }

        viewModelScope.launch {
            if (FirebaseService.isConfigured) {
                try {
                    authError.value = null
                    // 1. Authenticate with Firebase Auth via REST API
                    val authResponse = FirebaseService.authApi.signIn(
                        FirebaseService.firebaseApiKey,
                        FirebaseAuthRequest(email, password)
                    )
                    
                    // 2. Fetch specific profile from Realtime Database using UID
                    var firebaseUser = FirebaseService.databaseApi.getUserProfile(
                        authResponse.localId,
                        authResponse.idToken
                    )
                    
                    if (firebaseUser == null) {
                        // Create user in Database if credentials are valid but no profile has been saved
                        firebaseUser = User(
                            email = email,
                            name = email.substringBefore("@"),
                            designation = "ফায়ার ফাইটার (Firefighter)",
                            pinNumber = "FSCD-UNKNOWN",
                            mobileNumber = "",
                            passwordHash = password,
                            selectedLanguage = "bn"
                        )
                        FirebaseService.databaseApi.saveUserProfile(
                            authResponse.localId,
                            firebaseUser,
                            authResponse.idToken
                        )
                    }
                    
                    // 3. Save into local SQLite Room DB for continuous offline session access
                    repository.insertUser(firebaseUser)
                    _currentUserEmail.value = firebaseUser.email
                    onSuccess()
                } catch (e: HttpException) {
                    val parsedMsg = FirebaseService.parseError(e.response()?.errorBody())
                    authError.value = parsedMsg
                } catch (e: Exception) {
                    Log.e("MainViewModel", "Firebase Login failed", e)
                    authError.value = "নেটওয়ার্ক ত্রুটি বা ফায়ারবেস কনফিগারেশনে সমস্যা। আবার চেষ্টা করুন বা ইন্টারনেট চেক করুন।"
                }
            } else {
                // FALLBACK: Offline SQLite Sandbox Mode
                val user = repository.getUserByEmail(email)
                if (user != null && user.passwordHash == password) {
                    authError.value = null
                    _currentUserEmail.value = user.email
                    onSuccess()
                } else {
                    authError.value = "ভুল জিমেইল অথবা পাসওয়ার্ড। আবার চেষ্টা করুন।"
                }
            }
        }
    }

    fun handleRegister(onSuccess: () -> Unit) {
        val name = regName.value.trim()
        val designation = regDesignation.value
        val pin = regPin.value.trim()
        val mobile = regMobile.value.trim()
        val email = regEmail.value.trim()
        val password = regPassword.value

        if (name.isBlank() || pin.isBlank() || mobile.isBlank() || email.isBlank() || password.isBlank()) {
            regError.value = "অনুগ্রহ করে সব তথ্য সঠিকভাবে পূরণ করুন।"
            return
        }

        if (!email.contains("@")) {
            regError.value = "সঠিক জিমেইল ঠিকানা প্রদান করুন।"
            return
        }

        viewModelScope.launch {
            if (FirebaseService.isConfigured) {
                try {
                    regError.value = null
                    
                    // 1. Sign up on Firebase Auth using Web REST API
                    val authResponse = FirebaseService.authApi.signUp(
                        FirebaseService.firebaseApiKey,
                        FirebaseAuthRequest(email, password)
                    )
                    
                    val newUser = User(
                        email = email,
                        name = name,
                        designation = designation,
                        pinNumber = pin,
                        mobileNumber = mobile,
                        passwordHash = password,
                        selectedLanguage = "bn"
                    )
                    
                    // 2. Save complete profile data to Firebase Realtime Database
                    FirebaseService.databaseApi.saveUserProfile(
                        authResponse.localId,
                        newUser,
                        authResponse.idToken
                    )
                    
                    // 3. Synchronize with local SQLite databases for continuous user progress tracking
                    repository.insertUser(newUser)
                    
                    regError.value = null
                    regSuccess.value = true
                    clearRegFields()
                    onSuccess()
                } catch (e: HttpException) {
                    val parsedMsg = FirebaseService.parseError(e.response()?.errorBody())
                    regError.value = parsedMsg
                } catch (e: Exception) {
                    Log.e("MainViewModel", "Firebase Register failed", e)
                    regError.value = "রেজিস্ট্রেশন সম্পূর্ণ করা যায়নি। দয়া করে ইন্টারনেট বা কনফিগারেশন চেক করুন।"
                }
            } else {
                // FALLBACK: Offline SQLite Sandbox Mode
                val existingUser = repository.getUserByEmail(email)
                if (existingUser != null) {
                    regError.value = "এই জিমেইল আইডি ইতিমধ্যে নিবন্ধিত রয়েছে।"
                } else {
                    val newUser = User(
                        email = email,
                        name = name,
                        designation = designation,
                        pinNumber = pin,
                        mobileNumber = mobile,
                        passwordHash = password,
                        selectedLanguage = "bn"
                    )
                    repository.insertUser(newUser)
                    regError.value = null
                    regSuccess.value = true
                    clearRegFields()
                    onSuccess()
                }
            }
        }
    }

    fun handleLogout(onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                repository.deleteAllUsers()
            } catch (e: Exception) {
                Log.e("MainViewModel", "Error deleting users", e)
            }
            _currentUserEmail.value = null
            loginEmail.value = ""
            loginPassword.value = ""
            onSuccess()
        }
    }

    fun handleAutoEntry(name: String, designation: String, onSuccess: () -> Unit) {
        if (name.isBlank()) {
            authError.value = "অনুগ্রহ করে আপনার নাম প্রদান করুন।"
            return
        }
        viewModelScope.launch {
            authError.value = null
            val email = "firefighter@fscd.gov.bd"
            val autoUser = User(
                email = email,
                name = name,
                designation = designation,
                pinNumber = "FSCD-AUTO",
                mobileNumber = "",
                passwordHash = "Auto",
                selectedLanguage = "bn"
            )
            try {
                repository.insertUser(autoUser)
                _currentUserEmail.value = email
                onSuccess()
            } catch (e: Exception) {
                Log.e("MainViewModel", "Error saving auto user", e)
                authError.value = "তথ্য সংরক্ষণ করা যায়নি। আবার চেষ্টা করুন।"
            }
        }
    }

    private fun clearRegFields() {
        regName.value = ""
        regPin.value = ""
        regMobile.value = ""
        regEmail.value = ""
        regPassword.value = ""
    }

    // Toggle Language
    fun toggleLanguage() {
        val email = _currentUserEmail.value ?: return
        viewModelScope.launch {
            val currentLang = appLanguage.value
            val newLang = if (currentLang == "bn") "en" else "bn"
            repository.updateSelectedLanguage(email, newLang)
        }
    }

    // Update Avatar
    fun selectAvatar(avatarIndex: Int) {
        val email = _currentUserEmail.value ?: return
        viewModelScope.launch {
            repository.updateSelectedAvatar(email, avatarIndex)
        }
    }

    // Quiz Actions
    fun startQuiz(module: TrainingModule) {
        _activeQuizModule.value = module
        _currentQuestionIndex.value = 0
        _selectedOptionIndex.value = -1
        _isAnswerSubmitted.value = false
        _quizScore.value = 0
        _quizFinished.value = false
    }

    fun selectQuizOption(index: Int) {
        if (!_isAnswerSubmitted.value) {
            _selectedOptionIndex.value = index
        }
    }

    fun submitAnswer() {
        val module = _activeQuizModule.value ?: return
        val currentQuestion = module.quizQuestions[_currentQuestionIndex.value]
        
        if (_selectedOptionIndex.value == -1) return
        
        _isAnswerSubmitted.value = true
        if (_selectedOptionIndex.value == currentQuestion.correctIndex) {
            _quizScore.value += 1
        }
    }

    fun nextQuestion() {
        val module = _activeQuizModule.value ?: return
        val nextIdx = _currentQuestionIndex.value + 1
        if (nextIdx < module.quizQuestions.size) {
            _currentQuestionIndex.value = nextIdx
            _selectedOptionIndex.value = -1
            _isAnswerSubmitted.value = false
        } else {
            finishQuiz()
        }
    }

    private fun finishQuiz() {
        _quizFinished.value = true
        val email = _currentUserEmail.value ?: return
        val module = _activeQuizModule.value ?: return
        
        viewModelScope.launch {
            val progressKey = "${email}_${module.id}"
            val existingProgressList = repository.getUserProgressSync(email)
            val existing = existingProgressList.find { it.moduleId == module.id }
            
            val newScore = _quizScore.value
            val max = module.quizQuestions.size
            
            // Only overwrite if score is higher, or if first completion
            val scoreToSave = if (existing != null) maxOf(existing.score, newScore) else newScore
            val isCompleted = scoreToSave >= (max / 2) // passed if at least half is correct
            
            val newProgress = QuizProgress(
                key = progressKey,
                email = email,
                moduleId = module.id,
                score = scoreToSave,
                maxScore = max,
                isCompleted = isCompleted
            )
            repository.saveQuizProgress(newProgress)
        }
    }

    fun exitQuiz() {
        _activeQuizModule.value = null
    }

    // Certificate Validation Check
    fun hasEarnedCertificateList(progressList: List<QuizProgress>): Boolean {
        // Must complete all 6 modules
        if (progressList.size < 6) return false
        return progressList.all { it.isCompleted }
    }
}

data class LeaderboardItem(
    val name: String,
    val designation: String,
    val team: String,
    val score: Int,
    val avatarIndex: Int,
    val isCurrentUser: Boolean
)
