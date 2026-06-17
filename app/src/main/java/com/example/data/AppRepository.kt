package com.example.data

import android.content.Context
import androidx.room.Room
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull

class AppRepository(private val context: Context) {

    private val database: AppDatabase by lazy {
        Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "mfs_firefighter_db"
        ).build()
    }

    private val userDao = database.userDao()
    private val fireStationDao = database.fireStationDao()
    private val quizProgressDao = database.quizProgressDao()
    private val competitorDao = database.competitorDao()

    // Users
    fun getUserFlow(email: String): Flow<User?> = userDao.getUserFlow(email)
    suspend fun getUserByEmail(email: String): User? = userDao.getUserByEmail(email)
    suspend fun getFirstUser(): User? = userDao.getFirstUser()
    suspend fun insertUser(user: User) = userDao.insertUser(user)
    suspend fun updateSelectedLanguage(email: String, lang: String) = userDao.updateSelectedLanguage(email, lang)
    suspend fun updateSelectedAvatar(email: String, avatarIndex: Int) = userDao.updateSelectedAvatar(email, avatarIndex)
    suspend fun deleteAllUsers() = userDao.deleteAllUsers()

    // Stations
    fun getStationsFlow(): Flow<List<FireStation>> = fireStationDao.getStationsFlow()
    suspend fun insertStations(stations: List<FireStation>) = fireStationDao.insertStations(stations)

    // Quiz Progress
    fun getUserProgressFlow(email: String): Flow<List<QuizProgress>> = quizProgressDao.getUserProgressFlow(email)
    suspend fun getUserProgressSync(email: String): List<QuizProgress> = quizProgressDao.getUserProgressSync(email)
    suspend fun saveQuizProgress(progress: QuizProgress) = quizProgressDao.insertOrUpdateProgress(progress)

    // Competitors
    fun getCompetitorsFlow(): Flow<List<Competitor>> = competitorDao.getCompetitorsFlow()

    // Prepopulate DB with beautiful real-life data
    suspend fun checkAndPrepopulate() {
        // Prepopulate Fire Stations
        val currentStations = fireStationDao.getStationsFlow().first()
        if (currentStations.isEmpty()) {
            val defaultStations = listOf(
                FireStation(
                    nameBn = "ফায়ার সার্ভিস সদরদপ্তর (কন্ট্রোল রুম)",
                    nameEn = "Fire Service HQ (Control Room)",
                    phone = "02223355555",
                    divisionBn = "ঢাকা",
                    divisionEn = "Dhaka"
                ),
                FireStation(
                    nameBn = "তেজগাঁও ফায়ার স্টেশন",
                    nameEn = "Tejgaon Fire Station",
                    phone = "0248111613",
                    divisionBn = "ঢাকা",
                    divisionEn = "Dhaka"
                ),
                FireStation(
                    nameBn = "সদরঘাট ফায়ার স্টেশন",
                    nameEn = "Sadarghat Fire Station",
                    phone = "02223390315",
                    divisionBn = "ঢাকা",
                    divisionEn = "Dhaka"
                ),
                FireStation(
                    nameBn = "মিরপুর ফায়ার স্টেশন",
                    nameEn = "Mirpur Fire Station",
                    phone = "0258052136",
                    divisionBn = "ঢাকা",
                    divisionEn = "Dhaka"
                ),
                FireStation(
                    nameBn = "মোহাম্মদপুর ফায়ার স্টেশন",
                    nameEn = "Mohammadpur Fire Station",
                    phone = "0222241619",
                    divisionBn = "ঢাকা",
                    divisionEn = "Dhaka"
                ),
                FireStation(
                    nameBn = "উত্তরা ফায়ার স্টেশন",
                    nameEn = "Uttara Fire Station",
                    phone = "0248955117",
                    divisionBn = "ঢাকা",
                    divisionEn = "Dhaka"
                ),
                FireStation(
                    nameBn = "সাভার ফায়ার স্টেশন",
                    nameEn = "Savar Fire Station",
                    phone = "027741613",
                    divisionBn = "ঢাকা",
                    divisionEn = "Dhaka"
                ),
                FireStation(
                    nameBn = "চট্টগ্রাম আগ্রাবাদ ফায়ার স্টেশন",
                    nameEn = "Chattogram Agrabad Fire Station",
                    phone = "031710444",
                    divisionBn = "চট্টগ্রাম",
                    divisionEn = "Chattogram"
                ),
                FireStation(
                    nameBn = "সিলেট সদর ফায়ার স্টেশন",
                    nameEn = "Sylhet Sadar Fire Station",
                    phone = "0821716323",
                    divisionBn = "সিলেট",
                    divisionEn = "Sylhet"
                ),
                FireStation(
                    nameBn = "খুলনা সদর ফায়ার স্টেশন",
                    nameEn = "Khulna Sadar Fire Station",
                    phone = "041720133",
                    divisionBn = "খুলনা",
                    divisionEn = "Khulna"
                ),
                FireStation(
                    nameBn = "রাজশাহী ফায়ার স্টেশন",
                    nameEn = "Rajshahi Fire Station",
                    phone = "0721772222",
                    divisionBn = "রাজশাহী",
                    divisionEn = "Rajshahi"
                ),
                FireStation(
                    nameBn = "বরিশাল সদর ফায়ার স্টেশন",
                    nameEn = "Barishal Sadar Fire Station",
                    phone = "04312175066",
                    divisionBn = "বরিশাল",
                    divisionEn = "Barishal"
                ),
                FireStation(
                    nameBn = "রংপুর ফায়ার স্টেশন",
                    nameEn = "Rangpur Fire Station",
                    phone = "052162111",
                    divisionBn = "রংপুর",
                    divisionEn = "Rangpur"
                ),
                FireStation(
                    nameBn = "ময়মনসিংহ ফায়ার স্টেশন",
                    nameEn = "Mymensingh Fire Station",
                    phone = "09165333",
                    divisionBn = "ময়মনসিংহ",
                    divisionEn = "Mymensingh"
                ),
                FireStation(
                    nameBn = "কক্সবাজার ফায়ার স্টেশন",
                    nameEn = "Cox's Bazar Fire Station",
                    phone = "034163333",
                    divisionBn = "চট্টগ্রাম",
                    divisionEn = "Chattogram"
                )
            )
            fireStationDao.insertStations(defaultStations)
        }

        // Prepopulate Competitors for Leaderboard
        val currentCompetitors = competitorDao.getCompetitorsFlow().first()
        if (currentCompetitors.isEmpty()) {
            val defaultCompetitors = listOf(
                Competitor(1, "মাহবুবুর রহমান", "অফিসার (Officer)", "ঢাকা সদর", 450, 1),
                Competitor(2, "রফিক ইসলাম", "লিডার (Leader)", "চট্টগ্রাম সদর", 380, 2),
                Competitor(3, "জসিম উদ্দিন", "লিডার (Leader)", "সিলেট স্টেশন", 410, 3),
                Competitor(4, "রাজিব আহমেদ", "ফায়ার ফাইটার (Firefighter)", "খুলনা স্টেশন", 340, 4),
                Competitor(5, "সুমন আলী", "ফায়ার ফাইটার (Firefighter)", "রাজশাহী ফায়ার", 290, 5),
                Competitor(6, "নুরুল হাসান", "অফিসার (Officer)", "বরিশাল সদর", 480, 0),
                Competitor(7, "তারেক রহমান", "ফায়ার ফাইটার (Firefighter)", "রংপুর স্টেশন", 210, 2),
                Competitor(8, "মাসুদ রানা", "লিডার (Leader)", "সাভার ফায়ার", 320, 3)
            )
            competitorDao.insertCompetitors(defaultCompetitors)
        }
    }
}
