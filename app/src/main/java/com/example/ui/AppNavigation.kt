package com.example.ui

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.*

// Simple screens representing navigation
enum class Screen {
    Welcome,
    Login,
    Register,
    Dashboard
}

// Sub-views of Dashboard
enum class DashboardTab {
    Home,
    Stations,
    Leaderboard,
    Certificate
}

@Composable
fun FirefighterAvatar(index: Int, size: Dp = 50.dp, modifier: Modifier = Modifier) {
    val colors = listOf(
        Color(0xFFD32F2F), // Fire Red
        Color(0xFFFF8F00), // Flame Amber
        Color(0xFF0288D1), // Safety Blue
        Color(0xFF388E3C), // Rescue Green
        Color(0xFF7B1FA2), // Comm Command Purple
        Color(0xFF455A64)  // Slate Grey
    )
    val color = colors[index % colors.size]
    
    val badgeChars = listOf("👨‍🚒", "🚒", "🚨", "🛡️", "🔥", "🎓")
    val badge = badgeChars[index % badgeChars.size]

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(
                Brush.radialGradient(
                    colors = listOf(color.copy(alpha = 0.9f), color.copy(alpha = 0.4f)),
                )
            )
            .border(2.dp, MaterialTheme.colorScheme.tertiary, CircleShape)
    ) {
        Text(
            text = badge,
            fontSize = (size.value * 0.5f).sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun FireFighterAppContent(viewModel: MainViewModel) {
    var currentScreen by remember { mutableStateOf(Screen.Welcome) }
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()
    val appLanguage by viewModel.appLanguage.collectAsStateWithLifecycle()
    
    // Automatically navigate to Dashboard if user profile is loaded
    LaunchedEffect(currentUser) {
        if (currentUser != null && currentScreen != Screen.Dashboard) {
            currentScreen = Screen.Dashboard
        } else if (currentUser == null && currentScreen == Screen.Dashboard) {
            currentScreen = Screen.Welcome
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentScreen) {
                Screen.Welcome -> WelcomeScreen(
                    viewModel = viewModel,
                    language = appLanguage
                )
                Screen.Login -> { /* Unused */ }
                Screen.Register -> { /* Unused */ }
                Screen.Dashboard -> DashboardScreen(
                    viewModel = viewModel,
                    language = appLanguage,
                    onLogout = {
                        viewModel.handleLogout {
                            currentScreen = Screen.Welcome
                        }
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WelcomeScreen(
    viewModel: MainViewModel,
    language: String
) {
    var name by remember { mutableStateOf("") }
    val designations = listOf(
        if (language == "bn") "ফায়ার ফাইটার (Firefighter)" else "Firefighter",
        if (language == "bn") "লিডার (Leader)" else "Leader",
        if (language == "bn") "স্টেশন অফিসার (Officer)" else "Station Officer",
        if (language == "bn") "উপ-সহকারী পরিচালক" else "Deputy Asst Director"
    )
    var selectedDesignation by remember { mutableStateOf(designations[0]) }
    var expandedDesignations by remember { mutableStateOf(false) }
    var localError by remember { mutableStateOf<String?>(null) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        // App Logo Icon & Emblem
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(90.dp)
                .clip(RoundedCornerShape(20.dp))
                .border(2.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(20.dp))
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_app_icon),
                contentDescription = "App Logo",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // App Name (multi-lingual)
        Text(
            text = if (language == "bn") "ফায়ার ফাইটার" else "Fire Fighter",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )

        Text(
            text = if (language == "bn") "বাংলাদেশ ফায়ার সার্ভিস ও সিভিল ডিফেন্স" else "Bangladesh Fire Service & Civil Defense",
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.secondary,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 2.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Main Login Container
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = if (language == "bn") "এ্যাপে প্রবেশ করুন" else "Enter Application",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                if (localError != null) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp)
                    ) {
                        Text(
                            text = localError ?: "",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }

                // Input field: Name
                OutlinedTextField(
                    value = name,
                    onValueChange = { 
                        name = it
                        if (it.isNotBlank()) localError = null
                    },
                    label = { Text(if (language == "bn") "আপনার নাম" else "Your Name") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("welcome_name_input"),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Input field: Designation Dropdown
                ExposedDropdownMenuBox(
                    expanded = expandedDesignations,
                    onExpandedChange = { expandedDesignations = !expandedDesignations },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = selectedDesignation,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text(if (language == "bn") "আপনার পদবী" else "Your Designation") },
                        leadingIcon = { Icon(Icons.Default.Star, contentDescription = null, tint = MaterialTheme.colorScheme.secondary) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedDesignations) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = expandedDesignations,
                        onDismissRequest = { expandedDesignations = false }
                    ) {
                        designations.forEach { selection ->
                            DropdownMenuItem(
                                text = { Text(selection) },
                                onClick = {
                                    selectedDesignation = selection
                                    expandedDesignations = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Submit Button: "পরবর্তী"
                Button(
                    onClick = {
                        if (name.trim().isBlank()) {
                            localError = if (language == "bn") "অনুগ্রহ করে আপনার নাম প্রদান করুন।" else "Please provide your name."
                        } else {
                            viewModel.handleAutoEntry(name.trim(), selectedDesignation) {
                                // Auto-navigated by VM reactive state flow which updates currentUser
                            }
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("welcome_enter_button")
                ) {
                    Icon(Icons.Default.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (language == "bn") "পরবর্তী" else "Next",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Subtle indication that database is synced offline via room
        Text(
            text = if (language == "bn") "🛡️ সুরক্ষিত অফলাইন ডেটাবেস সক্রিয় রয়েছে" else "🛡️ Secure local database enabled",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun FirebaseStatusIndicator(language: String) {
    val isConfigured = remember { FirebaseService.isConfigured }
    val cardColor = if (isConfigured) {
        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f)
    } else {
        MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.25f)
    }
    val borderColor = if (isConfigured) {
        MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
    } else {
        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.5f)
    }
    val iconColor = if (isConfigured) {
        Color(0xFF2E7D32) // bright green
    } else {
        Color(0xFFD84315) // orange
    }

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        border = BorderStroke(1.dp, borderColor),
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(iconColor)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                if (isConfigured) {
                    Text(
                        text = if (language == "bn") "ফায়ারবেস ক্লাউড ডেটাবেস সক্রিয়" else "Firebase Cloud Connected",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (language == "bn") "নিবন্ধনকারীদের সকল তথ্য সরাসরি ফায়ারবেসে জমা হচ্ছে।" else "All firefighter registration profiles are securely saved to Firebase.",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        lineHeight = 14.sp
                    )
                } else {
                    Text(
                        text = if (language == "bn") "ফায়ারবেস স্যান্ডবক্স মোড সক্রিয়" else "Firebase Sandbox Active",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (language == "bn") {
                            "ফায়ারবেস এপিআই কী সেট নেই। গুগল ফায়ারবেস যুক্ত করতে অনুগ্রহ করে এআই স্টুডিওর Secrets প্যানেলে Keys দিন।"
                        } else {
                            "To connect your live Firebase console, configure FIREBASE_API_KEY and FIREBASE_PROJECT_ID secrets in the Secrets manager."
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        lineHeight = 14.sp
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    viewModel: MainViewModel,
    language: String,
    onBack: () -> Unit,
    onLoginSuccess: () -> Unit
) {
    val email by viewModel.loginEmail.collectAsStateWithLifecycle()
    val password by viewModel.loginPassword.collectAsStateWithLifecycle()
    val error by viewModel.authError.collectAsStateWithLifecycle()

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        // Back Button & Heading
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = if (language == "bn") "নিরাপদ লগইন" else "Secure Log In",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(modifier = Modifier.weight(0.1f))

        // Illustrated Emblem
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .size(90.dp)
                .background(MaterialTheme.colorScheme.primaryContainer, CircleShape)
        ) {
            Icon(
                Icons.Default.Lock,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(45.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Errors Display Banner
        if (error != null) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {
                Row(modifier = Modifier.padding(12.dp)) {
                    Icon(Icons.Default.Warning, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = error ?: "",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
        }

        // Firebase Activation Status Banner
        FirebaseStatusIndicator(language = language)

        // Field: Email Address
        OutlinedTextField(
            value = email,
            onValueChange = { viewModel.loginEmail.value = it },
            label = { Text(if (language == "bn") "জিমেইল ঠিকানা" else "Gmail Address") },
            placeholder = { Text("fire@gmail.com") },
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("login_email_input"),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Field: Password
        OutlinedTextField(
            value = password,
            onValueChange = { viewModel.loginPassword.value = it },
            label = { Text(if (language == "bn") "পাসওয়ার্ড" else "Password") },
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("login_password_input"),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Button: Submit Login
        Button(
            onClick = {
                viewModel.handleLogin {
                    Toast.makeText(
                        context,
                        if (language == "bn") "সাফল্যের সাথে লগইন সম্পন্ন হয়েছে।" else "Logged in successfully.",
                        Toast.LENGTH_SHORT
                    ).show()
                    onLoginSuccess()
                }
            },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("login_submit_button")
        ) {
            Text(
                if (language == "bn") "লগইন তথ্য প্রদান করুন" else "Authenticate Profile",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.weight(0.2f))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    viewModel: MainViewModel,
    language: String,
    onBack: () -> Unit,
    onRegisterSuccess: () -> Unit
) {
    val name by viewModel.regName.collectAsStateWithLifecycle()
    val designation by viewModel.regDesignation.collectAsStateWithLifecycle()
    val pin by viewModel.regPin.collectAsStateWithLifecycle()
    val mobile by viewModel.regMobile.collectAsStateWithLifecycle()
    val email by viewModel.regEmail.collectAsStateWithLifecycle()
    val password by viewModel.regPassword.collectAsStateWithLifecycle()
    val error by viewModel.regError.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val designations = listOf(
        if (language == "bn") "ফায়ার ফাইটার (Firefighter)" else "Firefighter",
        if (language == "bn") "লিডার (Leader)" else "Leader",
        if (language == "bn") "স্টেশন অফিসার (Officer)" else "Station Officer",
        if (language == "bn") "উপ-সহকারী পরিচালক" else "Deputy Asst Director"
    )
    var expandedDesignations by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        item {
            // Header Row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (language == "bn") "ফায়ার ফাইটার রেজিস্ট্রেশন" else "Fire Fighter Registration",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            // Description Tip card
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {
                Text(
                    text = if (language == "bn") 
                        "প্রশিক্ষণ ও দক্ষতা ট্র্যাক করার জন্য আপনার কর্মী আইডি ও সঠিক পদবি দিয়ে নিবন্ধন করুন।" 
                        else 
                        "Use your official employee badge details and designation to enroll.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        if (error != null) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                ) {
                    Text(
                        text = error ?: "",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }

        item {
            FirebaseStatusIndicator(language = language)
        }

        item {
            // Input Fields
            OutlinedTextField(
                value = name,
                onValueChange = { viewModel.regName.value = it },
                label = { Text(if (language == "bn") "পূর্ণ নাম" else "Full Name") },
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("reg_name_input"),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            // Dropdown Menu for Designation Selection
            ExposedDropdownMenuBox(
                expanded = expandedDesignations,
                onExpandedChange = { expandedDesignations = !expandedDesignations },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = designation,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text(if (language == "bn") "পদবী" else "Designation") },
                    leadingIcon = { Icon(Icons.Default.Star, contentDescription = null) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedDesignations) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    shape = RoundedCornerShape(12.dp)
                )
                ExposedDropdownMenu(
                    expanded = expandedDesignations,
                    onDismissRequest = { expandedDesignations = false }
                ) {
                    designations.forEach { selection ->
                        DropdownMenuItem(
                            text = { Text(selection) },
                            onClick = {
                                viewModel.regDesignation.value = selection
                                expandedDesignations = false
                            }
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            OutlinedTextField(
                value = pin,
                onValueChange = { viewModel.regPin.value = it },
                label = { Text(if (language == "bn") "পি এন নাম্বার (PIN Number)" else "Employee PIN Number") },
                placeholder = { Text("e.g. FSCD-4029") },
                leadingIcon = { Icon(Icons.Default.Info, contentDescription = null) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("reg_pin_input"),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            OutlinedTextField(
                value = mobile,
                onValueChange = { viewModel.regMobile.value = it },
                label = { Text(if (language == "bn") "মোবাইল নম্বর" else "Mobile Number") },
                leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("reg_mobile_input"),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            OutlinedTextField(
                value = email,
                onValueChange = { viewModel.regEmail.value = it },
                label = { Text(if (language == "bn") "জিমেইল ঠিকানা" else "Gmail Address") },
                placeholder = { Text("example@gmail.com") },
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("reg_email_input"),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            OutlinedTextField(
                value = password,
                onValueChange = { viewModel.regPassword.value = it },
                label = { Text(if (language == "bn") "পাসওয়ার্ড" else "Password") },
                leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("reg_password_input"),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(20.dp))
        }

        item {
            // Register Submission Button
            Button(
                onClick = {
                    viewModel.handleRegister {
                        Toast.makeText(
                            context,
                            if (language == "bn") "রেজিস্ট্রেশন সফল হয়েছে! লগইন করুন।" else "Registration completed! Please log in now.",
                            Toast.LENGTH_LONG
                        ).show()
                        onRegisterSuccess()
                    }
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("reg_submit_button")
            ) {
                Text(
                    if (language == "bn") "রেজিস্ট্রেশন সম্পন্ন করুন" else "Register Account",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun DashboardScreen(
    viewModel: MainViewModel,
    language: String,
    onLogout: () -> Unit
) {
    var activeTab by remember { mutableStateOf(DashboardTab.Home) }
    
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()
    val userProgress by viewModel.userProgress.collectAsStateWithLifecycle()
    val activeQuizModule by viewModel.activeQuizModule.collectAsStateWithLifecycle()

    var showAvatarChooser by remember { mutableStateOf(false) }

    // If a quiz is active, we full-screen override the view to keep the firefighter completely focused!
    if (activeQuizModule != null) {
        ActiveQuizView(viewModel = viewModel, language = language)
    } else {
        Scaffold(
            topBar = {
                DashboardHeader(
                    user = currentUser,
                    language = language,
                    onToggleLanguage = { viewModel.toggleLanguage() },
                    onAvatarClick = { showAvatarChooser = true },
                    onGoToStations = { activeTab = DashboardTab.Stations },
                    onLogout = onLogout
                )
            },
            bottomBar = {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    NavigationBarItem(
                        selected = activeTab == DashboardTab.Home,
                        onClick = { activeTab = DashboardTab.Home },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                        label = { Text(if (language == "bn") "প্রশিক্ষণ" else "Training", fontSize = 11.sp) }
                    )
                    NavigationBarItem(
                        selected = activeTab == DashboardTab.Stations,
                        onClick = { activeTab = DashboardTab.Stations },
                        icon = { Icon(Icons.Default.Phone, contentDescription = "Stations") },
                        label = { Text(if (language == "bn") "স্টেশন কল" else "Stations", fontSize = 11.sp) }
                    )
                    NavigationBarItem(
                        selected = activeTab == DashboardTab.Leaderboard,
                        onClick = { activeTab = DashboardTab.Leaderboard },
                        icon = { Icon(Icons.Default.Star, contentDescription = "Leaderboard") },
                        label = { Text(if (language == "bn") "র‍্যাংক" else "Leaderboard", fontSize = 11.sp) }
                    )
                    NavigationBarItem(
                        selected = activeTab == DashboardTab.Certificate,
                        onClick = { activeTab = DashboardTab.Certificate },
                        icon = { Icon(Icons.Default.CheckCircle, contentDescription = "Certificate") },
                        label = { Text(if (language == "bn") "সনদপত্র" else "Certificate", fontSize = 11.sp) }
                    )
                }
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                when (activeTab) {
                    DashboardTab.Home -> HomeScreen(
                        viewModel = viewModel,
                        language = language,
                        progressList = userProgress
                    )
                    DashboardTab.Stations -> StationsDirectoryScreen(
                        viewModel = viewModel,
                        language = language
                    )
                    DashboardTab.Leaderboard -> LeaderboardScreen(
                        viewModel = viewModel,
                        language = language
                    )
                    DashboardTab.Certificate -> CertificateScreen(
                        viewModel = viewModel,
                        language = language,
                        progressList = userProgress
                    )
                }

                // Avatar Chooser Modal Dialog
                if (showAvatarChooser) {
                    AlertDialog(
                        onDismissRequest = { showAvatarChooser = false },
                        title = { Text(if (language == "bn") "প্রোফাইল ব্যাজ নির্বাচন করুন" else "Change Profile Badge") },
                        text = {
                            Column {
                                Text(
                                    text = if (language == "bn") "আপনার পছন্দের ফায়ার সার্ভিস ব্যাজটি পছন্দ করুন:" else "Choose a firefighter badge below:",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(bottom = 12.dp)
                                )
                                // Grid of 6 avatars
                                LazyVerticalGrid(
                                    columns = GridCells.Fixed(3),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(12.dp),
                                    modifier = Modifier.height(130.dp)
                                ) {
                                    items(6) { index ->
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier
                                                .clip(CircleShape)
                                                .clickable {
                                                    viewModel.selectAvatar(index)
                                                    showAvatarChooser = false
                                                }
                                                .padding(4.dp)
                                        ) {
                                            FirefighterAvatar(index = index, size = 54.dp)
                                        }
                                    }
                                }
                            }
                        },
                        confirmButton = {
                            TextButton(onClick = { showAvatarChooser = false }) {
                                Text(if (language == "bn") "বন্ধ করুন" else "Cancel")
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun DashboardHeader(
    user: User?,
    language: String,
    onToggleLanguage: () -> Unit,
    onAvatarClick: () -> Unit,
    onGoToStations: () -> Unit,
    onLogout: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        tonalElevation = 0.dp,
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 1.dp, color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), shape = RoundedCornerShape(0.dp))
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            // Left Profile Side: Photo, Name, Designation
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .clickable { onAvatarClick() }
                        .testTag("avatar_button")
                ) {
                    FirefighterAvatar(
                        index = user?.avatarIndex ?: 0,
                        size = 52.dp
                    )
                    // Pencil indicator
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(16.dp)
                            .background(MaterialTheme.colorScheme.tertiary, CircleShape)
                    ) {
                        Icon(
                            Icons.Default.Add,
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier.size(10.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    // Designation in prominent primary red, exactly like the requested design mockup!
                    Text(
                        text = user?.designation ?: "ফায়ার ফাইটার",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    
                    Text(
                        text = user?.name ?: "অপরিচিত ব্যবহারকারী",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Right Utilities Side: Emergency Directory phone locator, language toggle, and logout
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Call icon - premium circular red badge as in web mockup!
                IconButton(
                    onClick = onGoToStations,
                    modifier = Modifier
                        .padding(end = 4.dp)
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary)
                        .testTag("header_call_button")
                ) {
                    Icon(
                        Icons.Default.Phone,
                        contentDescription = "Stations call directory",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Spacer(modifier = Modifier.width(4.dp))

                // Multi-lingual Toggle Button (styled with outlined border)
                TextButton(
                    onClick = onToggleLanguage,
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.onSurface),
                    modifier = Modifier
                        .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                        .padding(horizontal = 2.dp)
                        .testTag("lang_toggle_button")
                ) {
                    Text(
                        text = if (language == "bn") "EN" else "বাংলা",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.width(4.dp))

                // Exit Icon
                IconButton(onClick = onLogout) {
                    Icon(
                        Icons.Default.Close,
                        contentDescription = "Log out",
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }
        }
    }
}

@Composable
fun ChapterDetailOverlay(
    chapter: Chapter,
    language: String,
    onClose: () -> Unit
) {
    Surface(
        color = Color(0xFF0F0E0E), // deep rich near-black canvas as requested
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "📖",
                        fontSize = 24.sp,
                        modifier = Modifier.padding(end = 12.dp)
                    )
                    Column {
                        Text(
                            text = if (language == "bn") "অধ্যায় আলোচনা" else "Chapter Studies",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = if (language == "bn") "ফায়ার ফাইটিং নলেজ" else "Emergency Tactical Knowledge",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )
                    }
                }
                
                // Beautiful circular close button
                IconButton(
                    onClick = onClose,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF1E1E1E))
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = if (language == "bn") "বন্ধ করুন" else "Close",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            // Divider
            HorizontalDivider(
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                modifier = Modifier.padding(bottom = 20.dp)
            )

            // Content Card holding the book details
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.15f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .padding(20.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    // Chapter Title
                    Text(
                        text = if (language == "bn") chapter.titleBn else chapter.titleEn,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 0.5.sp
                        ),
                        color = Color.White
                    )
                    
                    // Subtitle
                    Text(
                        text = if (language == "bn") chapter.titleEn else chapter.titleBn,
                        style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                        color = Color.Gray,
                        modifier = Modifier.padding(top = 4.dp, bottom = 20.dp)
                    )

                    // Material decoration image or crest watermark placeholder
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                                RoundedCornerShape(12.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Text(text = "🛡️", fontSize = 18.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (language == "bn") "ফায়ার কুইজ প্রিপারেশন গাইড" else "Firefighting Combat Standard Manual",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    val isFireStagesChapter = chapter.titleBn.contains("আগুন") && chapter.titleBn.contains("স্তর")
                    val isStationClassChapter = (chapter.titleBn.contains("শ্রেণিবিভাগ") && chapter.titleBn.contains("স্টেশন")) || chapter.titleEn.contains("Station")
                    val isFireClassificationChapter = chapter.titleBn.contains("শ্রেণি") && !isStationClassChapter
                    val isFireExtinctionChapter = chapter.titleBn.contains("নির্বাপণ") || chapter.titleEn.contains("Extinguish")
                    val isMonogramChapter = chapter.titleBn.contains("মনোগ্রাম") || chapter.titleEn.contains("Monogram")
                    val isHistoryChapter = chapter.titleBn.contains("ইতিহাস") || chapter.titleEn.contains("History")
                    val isFlameSmokeChapter = chapter.titleBn.contains("শিখা") || chapter.titleBn.contains("ধোঁয়া") || chapter.titleEn.contains("Flame") || chapter.titleEn.contains("Smoke")
                    val isNfpaChapter = chapter.titleBn.contains("বিপজ্জনক রাসায়নিক") || chapter.titleBn.contains("চেনার উপায়") || chapter.titleBn.contains("চেনার উপায়") || chapter.titleEn.contains("Hazardous") || chapter.titleEn.contains("NFPA")
                    val isScubaChapter = chapter.titleBn.contains("ডাইভিং") || chapter.titleBn.contains("সংকেত") || chapter.titleEn.contains("Diving") || chapter.titleEn.contains("Diver")
                    val isCprChapter = chapter.titleBn.contains("সিপিআর") || chapter.titleBn.contains("CPR") || chapter.titleEn.contains("CPR")
                    val isVitalChapter = chapter.titleBn.contains("ভাইটাল") || chapter.titleEn.contains("Vital")

                    if (isFireStagesChapter) {
                        FireStagesVisuals(language = language)
                        Spacer(modifier = Modifier.height(24.dp))
                    } else if (isStationClassChapter) {
                        StationClassVisuals(language = language)
                        Spacer(modifier = Modifier.height(24.dp))
                    } else if (isFireClassificationChapter) {
                        FireClassificationVisuals(language = language)
                        Spacer(modifier = Modifier.height(24.dp))
                    } else if (isFireExtinctionChapter) {
                        FireExtinguishVisuals(language = language)
                        Spacer(modifier = Modifier.height(24.dp))
                    } else if (isMonogramChapter) {
                        MonogramVisuals(language = language)
                        Spacer(modifier = Modifier.height(24.dp))
                    } else if (isHistoryChapter) {
                        HistoryTimelineVisuals(language = language)
                        Spacer(modifier = Modifier.height(24.dp))
                    } else if (isFlameSmokeChapter) {
                        FlameSmokeColorVisuals(language = language)
                        Spacer(modifier = Modifier.height(24.dp))
                    } else if (isNfpaChapter) {
                        NFPADiamondVisuals(language = language)
                        Spacer(modifier = Modifier.height(24.dp))
                    } else if (isScubaChapter) {
                        ScubaSignalsVisuals(language = language)
                        Spacer(modifier = Modifier.height(24.dp))
                    } else if (isCprChapter) {
                        CprCoachVisuals(language = language)
                        Spacer(modifier = Modifier.height(24.dp))
                    } else if (isVitalChapter) {
                        VitalSignsMonitor(language = language)
                        Spacer(modifier = Modifier.height(24.dp))
                    }

                    // Chapter Text Description
                    Text(
                        text = if (language == "bn") chapter.contentBn else chapter.contentEn,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            lineHeight = 28.sp,
                            letterSpacing = 0.2.sp
                        ),
                        color = Color.White.copy(alpha = 0.95f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Massive high-contrast primary action button to close/finish studies
            Button(
                onClick = onClose,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Icon(Icons.Default.Check, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (language == "bn") "পড়া সম্পন্ন হয়েছে - বন্ধ করুন" else "I've Studied - Close Module",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    language: String,
    progressList: List<QuizProgress>
) {
    var selectedModuleForPreview by remember { mutableStateOf<TrainingModule?>(null) }
    var activeChapterForDetail by remember { mutableStateOf<Chapter?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            if (selectedModuleForPreview == null) {
                // 1. Hero visual block
                item {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .padding(bottom = 16.dp)
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            Image(
                                painter = painterResource(id = R.drawable.img_hero_banner),
                                contentDescription = "Bangladesh Firefighting banner",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = if (language == "bn") "ফায়ার কুইক গাইড ও ট্রেনিং" else "FSCD Quick Guide",
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                                Text(
                                    text = if (language == "bn") "নিজেকে দক্ষ করুন, শতভাগ প্রুফ প্রশিক্ষণ নিন।" else "Build complete operational skill on field drills.",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = Color.White.copy(alpha = 0.9f)
                                    )
                                )
                            }
                        }
                    }
                }

                // Sophisticated Dark Daily Training Progress Card
                item {
                    val totalModules = 6
                    val completedCount = progressList.count { it.isCompleted }
                    val pct = ((completedCount.toFloat() / totalModules) * 100).toInt()
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Bottom,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column {
                                    Text(
                                        text = if (language == "bn") "দৈনিক প্রশিক্ষণ প্রগতি" else "Daily Training Progress",
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                        color = Color.Gray
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = if (language == "bn") "$pct% সম্পন্ন" else "$pct% Completed",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = Color.White
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = if (language == "bn") "লেভেল ১২" else "Lvl 12",
                                        color = MaterialTheme.colorScheme.primary,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            LinearProgressIndicator(
                                progress = { completedCount / 6f },
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = Color(0xFF27272A),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp))
                            )
                        }
                    }
                }

                // Quick Menu Header text
                item {
                    Text(
                        text = if (language == "bn") "কুইক মেনু (৬ টি প্রশিক্ষণ মডিউল)" else "Quick Menu (6 Training Modules)",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                }

                // Grid of 6 modules representing the core Bangladesh firefighter training modules
                item {
                    val list = TrainingData.modules
                    Column(
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // Let's make beautiful responsive row pairing for a clean vertical matrix
                        for (i in list.indices step 2) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                // First item in row
                                val itemLeft = list[i]
                                val progressLeft = progressList.find { it.moduleId == itemLeft.id }
                                Box(modifier = Modifier.weight(1f)) {
                                    ModuleGridCard(
                                        module = itemLeft,
                                        progress = progressLeft,
                                        language = language,
                                        onClick = { selectedModuleForPreview = itemLeft }
                                    )
                                }

                                // Second item in row
                                if (i + 1 < list.size) {
                                    val itemRight = list[i + 1]
                                    val progressRight = progressList.find { it.moduleId == itemRight.id }
                                    Box(modifier = Modifier.weight(1f)) {
                                        ModuleGridCard(
                                            module = itemRight,
                                            progress = progressRight,
                                            language = language,
                                            onClick = { selectedModuleForPreview = itemRight }
                                        )
                                    }
                                } else {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }

                // Sophisticated Dark Leaderboard Shortcut Card (appended below grid)
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF131111)),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(text = "🏆", fontSize = 28.sp)
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = if (language == "bn") "লিডারবোর্ড" else "Leaderboard",
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = Color.White
                                    )
                                    Text(
                                        text = if (language == "bn") "আপনি বর্তমানে ৩য় অবস্থানে আছেন" else "You are currently in 3rd place",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.Gray
                                    )
                                }
                            }
                            Icon(
                                imageVector = Icons.Default.KeyboardArrowRight,
                                contentDescription = "View Leaderboard",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            } else {
                // 2. Training detailed module presentation
                val mod = selectedModuleForPreview!!
                val savedProgress = progressList.find { it.moduleId == mod.id }

                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                    ) {
                        IconButton(onClick = { selectedModuleForPreview = null }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (language == "bn") "মডিউল বিবরণী" else "Module Details",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }

                item {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = if (language == "bn") mod.titleBn else mod.titleEn,
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (language == "bn") mod.descriptionBn else mod.descriptionEn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Chapter Header
                item {
                    Text(
                        text = if (language == "bn") "অধ্যায়সমূহ (${mod.chapters.size}টি)" else "Chapters (${mod.chapters.size} Topics)",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White,
                        modifier = Modifier.padding(vertical = 12.dp)
                    )
                }

                // Chapters Interactive List
                mod.chapters.forEachIndexed { index, ch ->
                    item {
                        val chNum = index + 1
                        val chNumBn = when (chNum) {
                            1 -> "১"
                            2 -> "২"
                            3 -> "৩"
                            4 -> "৪"
                            5 -> "৫"
                            6 -> "৬"
                            7 -> "৭"
                            else -> "$chNum"
                        }
                        
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.15f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 10.dp)
                                .clickable { activeChapterForDetail = ch }
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 14.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    // Circular numeric index badge
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .size(32.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f))
                                    ) {
                                        Text(
                                            text = if (language == "bn") chNumBn else "$chNum",
                                            color = MaterialTheme.colorScheme.primary,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    
                                    Spacer(modifier = Modifier.width(12.dp))
                                    
                                    Column {
                                        Text(
                                            text = if (language == "bn") ch.titleBn else ch.titleEn,
                                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                            color = Color.White,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = if (language == "bn") "পড়ুন ও বিস্তারিত জানুন" else "Tap to read chapter detail",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color.Gray
                                        )
                                    }
                                }
                                
                                Icon(
                                    imageVector = Icons.Default.KeyboardArrowRight,
                                    contentDescription = "Read Details",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }

                // Progress Indicators
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = if (language == "bn") "প্রোগ্রেস ট্র্যাকিং (Progress)" else "Progress Tracking",
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                if (savedProgress != null) {
                                    Text(
                                        text = if (language == "bn") {
                                            "সর্বোচ্চ স্কোর: ${savedProgress.score}/${savedProgress.maxScore} (${if (savedProgress.isCompleted) "উত্তীর্ণ" else "অনুত্তীর্ণ"})"
                                        } else {
                                            "Highest Score: ${savedProgress.score}/${savedProgress.maxScore} (${if (savedProgress.isCompleted) "PASS" else "FAIL"})"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (savedProgress.isCompleted) Color(0xFF388E3C) else MaterialTheme.colorScheme.error
                                    )
                                } else {
                                    Text(
                                        text = if (language == "bn") "কোনো পূর্ব ইতিহাস নেই" else "No Quiz taken yet",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                                    )
                                }
                            }

                            // Button to initiate the quiz evaluation
                            Button(
                                onClick = { viewModel.startQuiz(mod) },
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Icon(Icons.Default.PlayArrow, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(if (language == "bn") "কুইজ শুরু করুন" else "Start Quiz")
                            }
                        }
                    }
                }
            }
        }

        // Dedicated Fullscreen Overlay for Chapter Details
        if (activeChapterForDetail != null) {
            ChapterDetailOverlay(
                chapter = activeChapterForDetail!!,
                language = language,
                onClose = { activeChapterForDetail = null }
            )
        }
    }
}

@Composable
fun ModuleGridCard(
    module: TrainingModule,
    progress: QuizProgress?,
    language: String,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (progress?.isCompleted == true) {
                Color(0xFF132F1A) // deep translucent emerald green for completed modules
            } else {
                MaterialTheme.colorScheme.surfaceVariant
            }
        ),
        border = BorderStroke(
            width = 1.dp,
            color = if (progress?.isCompleted == true) Color(0xFF2E7D32).copy(alpha = 0.5f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
        ),
        elevation = CardDefaults.cardElevation(0.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag("module_card_${module.id}")
    ) {
        Column(
            modifier = Modifier
                .padding(14.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Upper Info Indicators
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Circle visual Badge
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(36.dp)
                        .background(
                            if (progress?.isCompleted == true) Color(0xFF1B5E20) else MaterialTheme.colorScheme.background,
                            CircleShape
                        )
                ) {
                    Text(
                        text = when (module.id) {
                            1 -> "🚒"
                            2 -> "🔥"
                            3 -> "🚨"
                            4 -> "🪜"
                            5 -> "🩹"
                            else -> "⚖️"
                        },
                        fontSize = 18.sp
                    )
                }

                if (progress?.isCompleted == true) {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = "Completed",
                        tint = Color(0xFF81C784),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Module Title
            Text(
                text = if (language == "bn") module.titleBn else module.titleEn,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                maxLines = 2,
                minLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 18.sp,
                color = if (progress?.isCompleted == true) Color(0xFF81C784) else MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Score Tracker inside grid card
            Text(
                text = if (progress != null) {
                    if (language == "bn") "কুইজ স্কোর: ${progress.score}/${progress.maxScore}" else "Score: ${progress.score}/${progress.maxScore}"
                } else {
                    if (language == "bn") "প্রোগ্রেস: ০%" else "No Attempt"
                },
                style = MaterialTheme.typography.bodySmall,
                color = if (progress?.isCompleted == true) Color(0xFF81C784) else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun StationsDirectoryScreen(
    viewModel: MainViewModel,
    language: String
) {
    val context = LocalContext.current
    val searchQuery by viewModel.stationSearchQuery.collectAsStateWithLifecycle()
    val stationsList by viewModel.filteredStations.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Upper Intro Callout
        Text(
            text = if (language == "bn") "বাংলাদেশ ফায়ার স্টেশন ডিরেক্টরি" else "Bangladesh Fire Stations Directory",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = if (language == "bn") "দ্রুত যোগাযোগের জন্য স্টেশন নির্বাচন করে কল আইকনে ক্লিক করুন।" else "Call any command station directly. Search or filter below.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Comprehensive Search Box
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { viewModel.stationSearchQuery.value = it },
            placeholder = { Text(if (language == "bn") "স্টেশনের নাম বা বিভাগের নাম লিখুন..." else "Search by station, city, or division...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { viewModel.stationSearchQuery.value = "" }) {
                        Icon(Icons.Default.Close, contentDescription = "Clear search")
                    }
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("station_search_field")
                .padding(bottom = 12.dp),
            shape = RoundedCornerShape(12.dp)
        )

        // Lazy vertical column of stations
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f)
        ) {
            if (stationsList.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "❌",
                            fontSize = 32.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (language == "bn") "কোনো ফায়ার স্টেশন মেলেনি।" else "No matching fire stations found.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                items(stationsList) { st ->
                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.15f)),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (language == "bn") st.nameBn else st.nameEn,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        Icons.Default.LocationOn,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.secondary,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = if (language == "bn") "বিভাগ: ${st.divisionBn}" else "Division: ${st.divisionEn}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "📞 ${st.phone}",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                )
                            }

                            // Interactive Phone Dial Caller Anchor
                            IconButton(
                                onClick = {
                                    try {
                                        val intent = Intent(Intent.ACTION_DIAL).apply {
                                            data = Uri.parse("tel:${st.phone}")
                                        }
                                        context.startActivity(intent)
                                    } catch (e: Exception) {
                                        Toast.makeText(context, "Cannot open dialer.", Toast.LENGTH_SHORT).show()
                                    }
                                },
                                modifier = Modifier
                                    .size(44.dp)
                                    .background(MaterialTheme.colorScheme.primaryContainer, CircleShape)
                                    .testTag("dial_button_${st.phone}")
                            ) {
                                Icon(
                                    Icons.Default.Phone,
                                    contentDescription = "Trigger dialing pad",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LeaderboardScreen(
    viewModel: MainViewModel,
    language: String
) {
    val leaderboardList by viewModel.leaderboard.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Leaderboard title
        Text(
            text = if (language == "bn") "লিডারবোর্ড (র‍্যাংক তালিকা)" else "Training Leaderboard",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 2.dp)
        )
        Text(
            text = if (language == "bn") "প্রশিক্ষণ কুইজের মাধ্যমে পয়েন্ট বাড়িয়ে আপনার পজিশন উন্নত করুন।" else "Compete with other firefighters. 50 points per correct answer.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(leaderboardList.size) { position ->
                val competitor = leaderboardList[position]
                val rank = position + 1

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (competitor.isCurrentUser) {
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        }
                    ),
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (competitor.isCurrentUser) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.outline.copy(alpha = 0.15f)
                        }
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Rank Numerical Badge
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(
                                    when (rank) {
                                        1 -> Color(0xFFFFD700) // Gold Medal
                                        2 -> Color(0xFFC0C0C0) // Silver
                                        3 -> Color(0xFFCD7F32) // Bronze
                                        else -> MaterialTheme.colorScheme.surfaceVariant
                                    }
                                )
                        ) {
                            Text(
                                text = rank.toString(),
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (rank <= 3) Color.Black else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        // Avatar
                        FirefighterAvatar(index = competitor.avatarIndex, size = 42.dp)

                        Spacer(modifier = Modifier.width(12.dp))

                        // Competitor Info details
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${competitor.name}${if (competitor.isCurrentUser) if (language == "bn") " (আমি)" else " (Me)" else ""}",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${competitor.designation} • ${competitor.team}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                            )
                        }

                        // Score Point Badge
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "${competitor.score} PTS",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Black,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CertificateScreen(
    viewModel: MainViewModel,
    language: String,
    progressList: List<QuizProgress>
) {
    val hasEarned = viewModel.hasEarnedCertificateList(progressList)
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        if (hasEarned) {
            // Highly high-craft Certificate widget
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(6.dp),
                border = BorderStroke(4.dp, MaterialTheme.colorScheme.primary),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Color(0xFFFFFDF5), Color(0xFFFFF9E6))
                            )
                        )
                        .padding(24.dp)
                ) {
                    // Emblem
                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = "Verified Seal",
                        tint = Color(0xFFD32F2F),
                        modifier = Modifier.size(54.dp)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "বাংলাদেশ ফায়ার সার্ভিস ও সিভিল ডিফেন্স",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                        color = Color(0xFF1B5E20),
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "প্রশিক্ষণ ও দক্ষতা একাডেমি সনদপত্র",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = Color(0xFFC62828),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 2.dp)
                    )

                    Divider(
                        color = Color(0xFFFBC02D),
                        thickness = 2.dp,
                        modifier = Modifier
                            .width(80.dp)
                            .padding(vertical = 12.dp)
                    )

                    Text(
                        text = if (language == "bn") "এই মর্মে প্রত্যয়ন করা হচ্ছে যে," else "This is to certify that,",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.DarkGray
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // User name in beautiful highlight
                    Text(
                        text = currentUser?.name ?: "অফিসার",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                        color = Color.Black,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = currentUser?.designation ?: "ফায়ার ফাইটার",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.DarkGray,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "ID: ${currentUser?.pinNumber ?: "FSCD-0000"}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = if (language == "bn") "তিনি অত্যন্ত নিষ্ঠা ও দক্ষতার সাথে সফলভাবে ফায়ার সার্ভিসের ৬টি কুইক প্রশিক্ষণ মডিউল (যেমন: অগ্নি বিজ্ঞান, বিপজ্জনক পরিস্থিতি ও উদ্ধার ডিল) সম্পন্ন করেছেন এবং একটি বিশেষ মানদণ্ড বজায় রেখেছেন।" else "has successfully completed all 6 training modules of Firefighting and Rescue Drills with excellent evaluation stats.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.DarkGray,
                        textAlign = TextAlign.Center,
                        lineHeight = 18.sp,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Seal image/badge
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "🎓",
                                fontSize = 28.sp
                            )
                            Text(
                                text = if (language == "bn") "অনুমোদিত প্রশিক্ষক" else "Authorized Instructor",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }

            Text(
                text = if (language == "bn") "🎉 অভিনন্দন! আপনি প্রশিক্ষণ সমাপ্তির যোগ্যতা অর্জন করেছেন।" else "🎉 Congratulations! You have successfully certified.",
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )
        } else {
            // Content showing what to complete to earn a certificate
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(90.dp)
                    .background(MaterialTheme.colorScheme.secondaryContainer, CircleShape)
            ) {
                Icon(
                    Icons.Default.Star,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(45.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = if (language == "bn") "সনদপত্র অর্জন করুন" else "Earn Your Professional Certification",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (language == "bn") "সনদপত্রটি আনলক করতে কুইক মেনুর ৬টি মডিউলের প্রতেকটিতে অংশগ্রহণ করে ন্যূনতম ৫০% স্কোরসহ পাশ নিশ্চিত করুন।" else "Complete all 6 firefighting training modules in the Quick Menu with a passing score (at least 50% correct) to unlock your FSCD Academy digital certificate.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                lineHeight = 22.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Progress overview of modules completed
            val totalCompleted = progressList.count { it.isCompleted }
            LinearProgressIndicator(
                progress = { totalCompleted / 6f },
                modifier = Modifier
                    .width(180.dp)
                    .height(8.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.primaryContainer
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (language == "bn") "মডিউল সম্পন্ন হয়েছে: $totalCompleted/৬" else "Modules Completed: $totalCompleted/6",
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun ActiveQuizView(
    viewModel: MainViewModel,
    language: String
) {
    val activeModule by viewModel.activeQuizModule.collectAsStateWithLifecycle()
    val currentIndex by viewModel.currentQuestionIndex.collectAsStateWithLifecycle()
    val selectedIndex by viewModel.selectedOptionIndex.collectAsStateWithLifecycle()
    val isSubmitted by viewModel.isAnswerSubmitted.collectAsStateWithLifecycle()
    val score by viewModel.quizScore.collectAsStateWithLifecycle()
    val isFinished by viewModel.quizFinished.collectAsStateWithLifecycle()

    if (activeModule == null) return
    val module = activeModule!!
    val questions = module.quizQuestions

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp)
    ) {
        if (!isFinished) {
            val q = questions[currentIndex]

            // 1. Progress Bar
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (language == "bn") "প্রশ্ন: ${currentIndex + 1}/${questions.size}" else "Question: ${currentIndex + 1}/${questions.size}",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
                
                IconButton(onClick = { viewModel.exitQuiz() }) {
                    Icon(Icons.Default.Close, contentDescription = "Exit Quiz")
                }
            }

            LinearProgressIndicator(
                progress = { (currentIndex + 1) / questions.size.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape)
                    .padding(vertical = 2.dp),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.primaryContainer
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 2. Question View Box
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    Text(
                        text = if (language == "bn") q.questionBn else q.questionEn,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 3. Dynamic options selection matrix
            val options = if (language == "bn") q.optionsBn else q.optionsEn
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                options.forEachIndexed { i, opt ->
                    val isSelected = selectedIndex == i
                    val borderStrokeColor = when {
                        isSubmitted && i == q.correctIndex -> Color(0xFF2E7D32) // green for correct option match
                        isSubmitted && isSelected && selectedIndex != q.correctIndex -> MaterialTheme.colorScheme.error // red for incorrect selection
                        isSelected -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                    }

                    val containerBg = when {
                        isSubmitted && i == q.correctIndex -> Color(0xFFE8F5E9)
                        isSubmitted && isSelected && selectedIndex != q.correctIndex -> Color(0xFFFFEBEE)
                        isSelected -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                        else -> MaterialTheme.colorScheme.surface
                    }

                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = containerBg),
                        border = BorderStroke(2.dp, borderStrokeColor),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.selectQuizOption(i) }
                            .testTag("quiz_option_$i")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            RadioButton(
                                selected = isSelected,
                                onClick = { viewModel.selectQuizOption(i) },
                                colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.primary)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = opt,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 4. Verification Explanation Callout if submitted
            if (isSubmitted) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = if (selectedIndex == q.correctIndex) Color(0xFFE8F5E9) else Color(0xFFFFEBEE)
                    )
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = if (selectedIndex == q.correctIndex) {
                                if (language == "bn") "✅ সঠিক উত্তর!" else "✅ Correct Answer!"
                            } else {
                                if (language == "bn") "❌ ভুল উত্তর!" else "❌ Incorrect Answer!"
                            },
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                            color = if (selectedIndex == q.correctIndex) Color(0xFF2D7D32) else Color(0xFFC62828)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (language == "bn") q.explanationBn else q.explanationEn,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Black
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // 5. Submit action button
            if (!isSubmitted) {
                Button(
                    onClick = { viewModel.submitAnswer() },
                    shape = RoundedCornerShape(12.dp),
                    enabled = selectedIndex != -1,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("quiz_submit_button")
                ) {
                    Text(if (language == "bn") "উত্তর যাচাই করুন" else "Verify Answer")
                }
            } else {
                Button(
                    onClick = { viewModel.nextQuestion() },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("quiz_next_button")
                ) {
                    Text(
                        if (currentIndex + 1 < questions.size) {
                            if (language == "bn") "পরবর্তী প্রশ্ন" else "Next Question"
                        } else {
                            if (language == "bn") "ফলাফল দেখুন" else "Show Results"
                        }
                    )
                }
            }
        } else {
            // Quiz Summary screen
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Text(
                    text = "🏆",
                    fontSize = 54.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = if (language == "bn") "কুইজ মূল্যায়ন ফলাফল" else "Evaluation Completed!",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(12.dp))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    shape = RoundedCornerShape(16.dp),
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(24.dp)
                    ) {
                        Text(
                            text = if (language == "bn") "আপনার স্কোর" else "Your Final Score",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "$score / ${questions.size}",
                            style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.Black),
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        val pass = score >= (questions.size / 2)
                        Text(
                            text = if (pass) {
                                if (language == "bn") "✅ আপনি মডিউলটিতে উত্তীর্ণ হয়েছেন!" else "✅ Passed Module!"
                            } else {
                                if (language == "bn") "❌ আপনি মডিউলটিতে অনুত্তীর্ণ হয়েছেন।" else "❌ Did not pass."
                            },
                            fontWeight = FontWeight.SemiBold,
                            color = if (pass) Color(0xFF388E3C) else MaterialTheme.colorScheme.error
                        )
                    }
                }

                Spacer(modifier = Modifier.height(30.dp))

                // Exit button to return to Training overview
                Button(
                    onClick = { viewModel.exitQuiz() },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .width(200.dp)
                        .height(50.dp)
                        .testTag("quiz_exit_button")
                ) {
                    Text(if (language == "bn") "প্রশিক্ষণ মডিউলে ফিরে যান" else "Return to Module")
                }
            }
        }
    }
}
