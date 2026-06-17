package com.example.ui

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FireStagesVisuals(language: String) {
    var selectedTab by remember { mutableStateOf(0) } // 0 = Elements, 1 = Over Time Graph
    val tabs = if (language == "bn") {
        listOf("আগুনের উপাদান (Chemistry)", "আগুনের ৪টি স্তর (Stages Curve)")
    } else {
        listOf("Chemistry (Triangle)", "4 Stages (Interactive Curve)")
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        // Tab selector
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color(0xFF161414),
            contentColor = MaterialTheme.colorScheme.primary,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    color = MaterialTheme.colorScheme.primary
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .border(1.dp, Color(0xFF27272A), RoundedCornerShape(12.dp))
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = {
                        Text(
                            text = title,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (selectedTab == 0) {
            ChemistryInteractiveView(language)
        } else {
            StagesInteractiveView(language)
        }
    }
}

@Composable
fun ChemistryInteractiveView(language: String) {
    var isTetrahedron by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF131111)),
        border = BorderStroke(1.dp, Color(0xFF27272A)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Graphic header explanation
            Text(
                text = if (language == "bn") "উপাদান সংযোগ মডেল" else "Reaction Models",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Switch layout button for Triangle vs Tetrahedron
            Row(
                modifier = Modifier
                    .background(Color(0xFF221F1F), RoundedCornerShape(20.dp))
                    .padding(4.dp)
            ) {
                Button(
                    onClick = { isTetrahedron = false },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (!isTetrahedron) MaterialTheme.colorScheme.primary else Color.Transparent,
                        contentColor = if (!isTetrahedron) Color.White else Color.Gray
                    ),
                    shape = RoundedCornerShape(16.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                    modifier = Modifier.height(34.dp)
                ) {
                    Text(
                        text = if (language == "bn") "ফায়ার ট্রায়াঙ্গেল" else "Fire Triangle",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Button(
                    onClick = { isTetrahedron = true },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isTetrahedron) MaterialTheme.colorScheme.primary else Color.Transparent,
                        contentColor = if (isTetrahedron) Color.White else Color.Gray
                    ),
                    shape = RoundedCornerShape(16.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                    modifier = Modifier.height(34.dp)
                ) {
                    Text(
                        text = if (language == "bn") "ফায়ার টেট্রাহেড্রন" else "Fire Tetrahedron",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Visual diagram container
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
            ) {
                // Drawing dynamic visual lines in background
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val midX = size.width / 2
                    val topY = 24.dp.toPx()
                    val botY = size.height - 24.dp.toPx()
                    val leftX = size.width * 0.15f
                    val rightX = size.width * 0.85f

                    // Triangle lines
                    if (!isTetrahedron) {
                        drawLine(Color(0xFFEF4444).copy(alpha = 0.4f), Offset(midX, topY), Offset(leftX, botY), strokeWidth = 6f) // Oxygen-Heat
                        drawLine(Color(0xFFF59E0B).copy(alpha = 0.4f), Offset(midX, topY), Offset(rightX, botY), strokeWidth = 6f) // Oxygen-Fuel
                        drawLine(Color(0xFF3B82F6).copy(alpha = 0.4f), Offset(leftX, botY), Offset(rightX, botY), strokeWidth = 6f) // Heat-Fuel
                    } else {
                        // Tetrahedron center lines representing chemical chain reactions linked to all vertices
                        val centY = size.height / 2 + 10.dp.toPx()
                        drawLine(Color(0xFF8B5CF6).copy(alpha = 0.5f), Offset(midX, topY), Offset(midX, centY), strokeWidth = 5f)
                        drawLine(Color(0xFF8B5CF6).copy(alpha = 0.5f), Offset(leftX, botY), Offset(midX, centY), strokeWidth = 5f)
                        drawLine(Color(0xFF8B5CF6).copy(alpha = 0.5f), Offset(rightX, botY), Offset(midX, centY), strokeWidth = 5f)

                        // Outer edges
                        drawLine(Color(0xFFEF4444).copy(alpha = 0.3f), Offset(midX, topY), Offset(leftX, botY), strokeWidth = 4f)
                        drawLine(Color(0xFFF59E0B).copy(alpha = 0.3f), Offset(midX, topY), Offset(rightX, botY), strokeWidth = 4f)
                        drawLine(Color(0xFF3B82F6).copy(alpha = 0.3f), Offset(leftX, botY), Offset(rightX, botY), strokeWidth = 4f)
                    }
                }

                // Badges overlays corresponding to mathematical coordinates
                // Top Vertex: Oxygen
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .background(Color(0xFF3B82F6), RoundedCornerShape(10.dp))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (language == "bn") "অক্সিজেন (Oxygen) 💨" else "Oxygen",
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Bottom Left: Heat
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(start = 16.dp)
                        .background(Color(0xFFEF4444), RoundedCornerShape(10.dp))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (language == "bn") "পরিমিত তাপ (Heat) 🌡️" else "Heat",
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Bottom Right: Fuel
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = 16.dp)
                        .background(Color(0xFFF59E0B), RoundedCornerShape(10.dp))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (language == "bn") "দাহ্যবস্তু (Fuel) 🪵" else "Fuel",
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Center Icon / Tetrahedron vertex (Chain Reaction)
                if (isTetrahedron) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .background(Color(0xFF8B5CF6), RoundedCornerShape(12.dp))
                            .border(1.5.dp, Color.White, RoundedCornerShape(12.dp))
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "⛓️",
                                fontSize = 16.sp
                            )
                            Text(
                                text = if (language == "bn") "অবিচ্ছিন্ন রাসায়নিক বিক্রিয়া" else "Chain Reaction",
                                color = Color.White,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                } else {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFEF4444).copy(alpha = 0.15f))
                            .border(1.dp, Color(0xFFEF4444).copy(alpha = 0.5f), CircleShape)
                    ) {
                        Text(text = "🔥", fontSize = 28.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Explanation Card
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1B1B)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isTetrahedron) "⛓️" else "📐",
                        fontSize = 24.sp,
                        modifier = Modifier.padding(end = 12.dp)
                    )
                    Column {
                        Text(
                            text = if (isTetrahedron) {
                                if (language == "bn") "ফায়ার টেট্রাহেড্রন (Fire Tetrahedron)" else "Fire Tetrahedron"
                            } else {
                                if (language == "bn") "ফায়ার ট্রায়াঙ্গেল (Fire Triangle)" else "Fire Triangle"
                            },
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = Color.White
                        )
                        Text(
                            text = if (isTetrahedron) {
                                if (language == "bn") "শুধু ৩টি উপাদান থাকলেই আগুন জ্বলে না, এদের মধ্যে অবশ্যই একটি অবিচ্ছিন্ন রাসায়নিক বিক্রিয়া (Chain Reaction) বজায় থাকতে হবে।"
                                else "Fire is sustained only when all 4 factors, including the chemical reaction loop, interact within self-sustaining combustion parameters."
                            } else {
                                if (language == "bn") "দাহ্যবস্তু, অক্সিজেন এবং পরিমিত তাপমাত্রা—এই ৩টি উপাদান মিলে একটি আদর্শ জ্বলন ক্ষেত্র তৈরি করে।"
                                else "Combustion requires Fuel, Oxygen, and Ignition Heat to generate an active thermal hazard."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray,
                            lineHeight = 16.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StagesInteractiveView(language: String) {
    var selectedStage by remember { mutableStateOf(1) } // 1, 2, 3, 4

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF131111)),
        border = BorderStroke(1.dp, Color(0xFF27272A)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Visual Header text
            Text(
                text = if (language == "bn") "তাপমাত্রা ও সময় প্রবাহ সূচক" else "Time vs Temperature Curve",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(10.dp))

            // Curve Graph Canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .background(Color(0xFF0F0E0E), RoundedCornerShape(10.dp))
                    .border(0.5.dp, Color(0xFF27272A), RoundedCornerShape(10.dp))
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val width = size.width
                    val height = size.height
                    val padding = 12.dp.toPx()

                    // Grid and Axes
                    drawLine(Color.DarkGray.copy(alpha = 0.3f), Offset(padding, padding), Offset(padding, height - padding), strokeWidth = 1f)
                    drawLine(Color.DarkGray.copy(alpha = 0.3f), Offset(padding, height - padding), Offset(width - padding, height - padding), strokeWidth = 1f)

                    // Curve path drawing
                    val path = Path()
                    path.moveTo(padding, height - padding)
                    // Bezier points representing standard combustion curve
                    // Incipient -> Growth (rising) -> Peak (Fully Developed) -> Decay (dropping down)
                    val p1X = padding + (width - padding * 2) * 0.2f
                    val p1Y = height - padding * 1.2f
                    
                    val p2X = padding + (width - padding * 2) * 0.45f
                    val p2Y = height - padding * 3.5f

                    val p3X = padding + (width - padding * 2) * 0.65f
                    val p3Y = padding * 1.5f

                    val p4X = width - padding * 1.2f
                    val p4Y = height - padding * 1.8f

                    path.lineTo(p1X, p1Y)
                    path.quadraticTo(p2X - 20, p2Y + 40, p2X, p2Y)
                    path.quadraticTo(p3X - 30, p3Y + 10, p3X, p3Y)
                    path.quadraticTo(p3X + 40, p3Y + 5, p4X, p4Y)

                    // Draw filled Area under curve with dynamic gradient
                    val areaPath = Path().apply {
                        addPath(path)
                        lineTo(width - padding, height - padding)
                        lineTo(padding, height - padding)
                        close()
                    }

                    drawPath(
                        path = areaPath,
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFFEF4444).copy(alpha = 0.4f),
                                Color(0xFFF59E0B).copy(alpha = 0.1f),
                                Color.Transparent
                            )
                        )
                    )

                    // Draw main glowing line
                    drawPath(
                        path = path,
                        color = Color(0xFFEF4444),
                        style = Stroke(width = 5f)
                    )

                    // Render Stage Dots based on which is selected
                    // Dot 1: Incipient
                    drawCircle(
                        color = if (selectedStage == 1) Color.White else Color(0xFF3B82F6),
                        radius = if (selectedStage == 1) 8.dp.toPx() else 4.dp.toPx(),
                        center = Offset(p1X, p1Y)
                    )
                    if (selectedStage == 1) {
                        drawCircle(color = Color(0xFF3B82F6).copy(alpha = 0.4f), radius = 14.dp.toPx(), center = Offset(p1X, p1Y))
                    }

                    // Dot 2: Growth
                    drawCircle(
                        color = if (selectedStage == 2) Color.White else Color(0xFFF59E0B),
                        radius = if (selectedStage == 2) 8.dp.toPx() else 4.dp.toPx(),
                        center = Offset(p2X, p2Y)
                    )
                    if (selectedStage == 2) {
                        drawCircle(color = Color(0xFFF59E0B).copy(alpha = 0.4f), radius = 14.dp.toPx(), center = Offset(p2X, p2Y))
                    }

                    // Dot 3: Fully Developed
                    drawCircle(
                        color = if (selectedStage == 3) Color.White else Color(0xFFEF4444),
                        radius = if (selectedStage == 3) 8.dp.toPx() else 4.dp.toPx(),
                        center = Offset(p3X, p3Y)
                    )
                    if (selectedStage == 3) {
                        drawCircle(color = Color(0xFFEF4444).copy(alpha = 0.4f), radius = 14.dp.toPx(), center = Offset(p3X, p3Y))
                    }

                    // Dot 4: Decay
                    drawCircle(
                        color = if (selectedStage == 4) Color.White else Color.Gray,
                        radius = if (selectedStage == 4) 8.dp.toPx() else 4.dp.toPx(),
                        center = Offset(p4X, p4Y)
                    )
                    if (selectedStage == 4) {
                        drawCircle(color = Color.Gray.copy(alpha = 0.4f), radius = 14.dp.toPx(), center = Offset(p4X, p4Y))
                    }
                }

                // Indicators overlay tags
                Text(
                    text = if (language == "bn") "তাপমাত্রা (Temperature) 🌡️" else "Temp 🌡️",
                    fontSize = 7.sp,
                    color = Color.LightGray,
                    modifier = Modifier.align(Alignment.TopStart).padding(5.dp)
                )
                Text(
                    text = if (language == "bn") "সময় (Time) ⏳" else "Time ⏳",
                    fontSize = 7.sp,
                    color = Color.LightGray,
                    modifier = Modifier.align(Alignment.BottomEnd).padding(5.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Step Buttons - 4 Stages Selection Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                val stagesButtons = listOf("1", "2", "3", "4")
                stagesButtons.forEachIndexed { index, title ->
                    val stageIndex = index + 1
                    val isSelected = selectedStage == stageIndex
                    val btnBg = when (stageIndex) {
                        1 -> Color(0xFF3B82F6)
                        2 -> Color(0xFFF59E0B)
                        3 -> Color(0xFFEF4444)
                        else -> Color.Gray
                    }
                    Button(
                        onClick = { selectedStage = stageIndex },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isSelected) btnBg else Color(0xFF221F1F),
                            contentColor = if (isSelected) Color.White else Color.Gray
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(36.dp),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text(
                            text = title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Active Stage Detailed Text Box
            val activeStageTitle = when (selectedStage) {
                1 -> if (language == "bn") "১. ইনসিপিয়েন্ট (Incipient Stage)" else "1. Incipient Stage"
                2 -> if (language == "bn") "২. গ্রোথ (Growth / Flashover ⚡)" else "2. Growth Stage"
                3 -> if (language == "bn") "৩. ফুল্লি ডেভেলপড (Fully Developed 🔥)" else "3. Fully Developed"
                else -> if (language == "bn") "৪. ডিকে (Decay / Backdraft ⚠️)" else "4. Decay Stage"
            }

            val activeStageDesc = when (selectedStage) {
                1 -> if (language == "bn") {
                    "দাহ্যবস্তু ইগনেশন তাপমাত্রায় পৌঁছে যায় এবং আগুন সবেমাত্র জ্বলতে শুরু করে। এই প্রাথমিক স্তরে ধোঁয়া ও তাপমাত্রার পরিমাণ সবচেয়ে কম থাকে। আগুন খালি চোখে সহজে ধরা নাও পড়তে পারে।"
                } else {
                    "Fuel reaches its ignition point. Fire begins to ignite but thermal energy output, visible flame emissions, and smoke concentration are extremely low."
                }
                2 -> if (language == "bn") {
                    "দাহ্যবস্তু দ্রুত ও ব্যাপকভাবে পুড়তে শুরু করে। প্রচুর তাপ ও ধোঁয়া উৎপন্ন হয়। এই স্তরেই সংলগ্ন সমস্ত বস্তু ফুটন্ত তাপমাত্রায় পৌঁছে আকস্মিক অগ্নিকাণ্ড ছড়িয়ে ফেলার ঘটনা বা 'ফ্ল্যাশওভার' (Flashover) ঘটে থাকে।"
                } else {
                    "Combustion escalates rapidly as thermal radiation catches adjacent fuel loads. Severe heat and smoke generate, culminating in a dangerous thermal flare-up known as a Flashover."
                }
                3 -> if (language == "bn") {
                    "এটি আগুনের চরমতম বিন্দু। কক্ষের বা কারখানার বেশিরভাগ দাহ্যবস্তু সম্পূর্ণ আগুনে জ্বলতে থাকে এবং ফায়ার সার্ভিসের জন্য সবচেয়ে ঝুঁকিপূর্ণ সর্বোচ্চ তাপমাত্রা ও চরম তাপ বিকিরণ সৃষ্টি করে।"
                } else {
                    "The peak stage of fire. Every available solid or gas fuel within the combustion chamber is fully ignited, producing absolute structural thermal limits."
                }
                else -> if (language == "bn") {
                    "জ্বালানি ফুরিয়ে আসার ফলে ধীরে ধীরে তাপ উৎপাদন হ্রাস পায়। তবে বদ্ধ কক্ষে ধিকিধিকি জ্বলতে থাকা আগুন অক্সিজেনের হঠাৎ প্রবেশে প্রচণ্ড বিস্ফোরণ ঘটাতে পারে, যাকে 'ব্যাকড্রাফট' (Backdraft) বলা হয়।"
                } else {
                    "Heat dropping, turning fuel to smoldering ashes. Warning: Closed rooms with dying fires are highly prone to aggressive explosive re-ignitions called backdrafts if oxygen sweeps in."
                }
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1B1B)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = activeStageTitle,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = activeStageDesc,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.LightGray,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
fun FireClassificationVisuals(language: String) {
    val fireClasses = remember {
        listOf(
            FireClassItem(
                classId = "A",
                titleBn = "শ্রেণি 'এ' বা কঠিন পদার্থ",
                titleEn = "Class A: Solids",
                icon = "🪵",
                color = Color(0xFF8B5E3C), // Brown/Wood
                materialsBn = "কাঠ, কাপড়, তুলা, পাট, কাগজ, বাঁশ, প্লাস্টিক ইত্যাদি।",
                materialsEn = "Wood, textiles, clothing, paper, jute, plastics.",
                methodBn = "সবচেয়ে কার্যকরী মাধ্যম হলো পানি (Water Type)। এছাড়া ড্রাই কেমিক্যাল পাউডার (এবিসি টাইপ) এক্সটিংগুইসার পোর্টেবল উপায়ে ব্যবহার্য।",
                methodEn = "Water is the ideal primary agent. Dry Chemical Powder (ABC-type) extinguishers can also be operated.",
                warningBn = "আগুন সম্পূর্ণ নিভেছে কি না নিশ্চিত করতে আড়ালে ধিকিধিকি জ্বলতে থাকা কয়লা সম্পূর্ণ ভেজাতে হবে।",
                warningEn = "Ensure deep embedded embers are soaked fully to avoid silent re-ignition.",
                dangerIndex = 0
            ),
            FireClassItem(
                classId = "B",
                titleBn = "শ্রেণি 'বি' বা তরল পদার্থ",
                titleEn = "Class B: Liquids",
                icon = "⛽",
                color = Color(0xFFEF4444), // Red Gasoline
                materialsBn = "পেট্রোল, অকটেন, ডিজেল, কেরোসিন, তারপিন, বার্নিশ, স্পিরিট ইত্যাদি।",
                materialsEn = "Gasoline, diesel, octane, varnish, spirits, kerosene.",
                methodBn = "সবচেয়ে উত্তম মাধ্যম হলো ফোম (Foam Extinguisher)। ফোম তেলের উপর আবরণ তৈরি করে বাতাস বিচ্ছিন্ন করে। এছাড়া ড্রাই কেমিক্যাল পাউডার উপকারী।",
                methodEn = "Foam is the premier agent as it floats over flammable oil to cut off air. Dry chemical powder is also highly effective.",
                warningBn = "সরাসরি বা তীব্র ফ্লো পানিতে তেলের ওপর স্প্রে করলে তেল ছিটকে আগুন আরও বৃদ্ধি পাবে!",
                warningEn = "Never use straight high-pressure water streams on liquid fires; it will splash and spread the flame!",
                dangerIndex = 2 // Warning included
            ),
            FireClassItem(
                classId = "C",
                titleBn = "শ্রেণি 'সি' বা গ্যাসীয় পদার্থ",
                titleEn = "Class C: Gases",
                icon = "💨",
                color = Color(0xFF0EA5E9), // Sky Blue Gas
                materialsBn = "মিথেন, প্রোপেন, বিউটেন, এসিটিলিন, এলপিজি (LPG), সিএনজি (CNG) ইত্যাদি।",
                materialsEn = "LPG, methane, propane, CNG, town gases.",
                methodBn = "প্রথম ও প্রধান দায়িত্ব রাইজার বা রেগুলেটরের মূল বাল্ব বন্ধ করা। অগ্নি নিভাতে সিওটু (CO2) বা ড্রাই কেমিক্যাল স্প্রে ব্যবহার করা যায়। ভিজা মোটা চট বা কম্বল জড়িয়ে অক্সিজেন বিচ্ছিন্ন করা যায়।",
                methodEn = "The absolute priority is turning off the main supply valve. Apply carbon dioxide (CO2) or dry powder to repress, or drape with heavy damp fabrics.",
                warningBn = "গ্যাস প্রবাহ বন্ধ না করে কেবল আগুন নিভালে বিষাক্ত গ্যাস বাতাসে জমাট বেঁধে পরে বিস্ফোরণ ঘটাতে পারে!",
                warningEn = "Extinguishing the flame without shutting off the gas supply can cause explosive concentration leaks!",
                dangerIndex = 2
            ),
            FireClassItem(
                classId = "D",
                titleBn = "শ্রেণি 'ডি' বা ধাতব পদার্থ",
                titleEn = "Class D: Metals",
                icon = "⚙️",
                color = Color(0xFFEAB308), // Yellow/Golden Metal
                materialsBn = "সোডিয়াম, পটাশিয়াম, ইউরেনিয়াম, লিথিয়াম, ম্যাগনেসিয়াম, টাইটানিয়াম ইত্যাদি।",
                materialsEn = "Sodium, potassium, magnesium, titanium, lithium.",
                methodBn = "বিশেষজ্ঞ 'ডি টাইপ' ড্রাই কেমিক্যাল পাউডার (TEC, TEF, TBM)। এটি মেটালের চারপাশ ঢেকে শক্ত জ্যাকেট তৈরি করে ও অণুসমূহ শীতল করে।",
                methodEn = "Requires specialized D-type dry powders (TEC, TEF, TBM) which smother and form a heat-absorbing crust over reactive metals.",
                warningBn = "ধাতব আগুনে কখনো পানি ব্যবহার করা যাবে না! পানি মেটালের সাথে বিক্রিয়া করে প্রচণ্ড তাপ বিস্ফোরণ এবং হাইড্রোজেন বিস্ফোরণ ঘটাতে পারে!",
                warningEn = "NEVER use water on metal fires! Metal reacts radically with water, creating high thermal reactions and immediate hydrogen explosions!",
                dangerIndex = 1 // High danger warning!
            ),
            FireClassItem(
                classId = "E",
                titleBn = "শ্রেণি 'ই' বা বৈদ্যুতিক আগুন",
                titleEn = "Class E: Electrical",
                icon = "⚡",
                color = Color(0xFFF97316), // Orange high-voltage spark
                materialsBn = "সার্কিট ব্রেকার, কম্পিউটার, ওভেন, হিটার, এসি ও সকল লাইভ বিদ্যুৎবাহী সরঞ্জাম।",
                materialsEn = "Live machinery, transformers, wiring, consoles, heaters.",
                methodBn = "সর্বাগ্রে প্রধান সুইচ বন্ধ করুন। প্রধান নির্বাপণ মাধ্যম হলো সিওটু (CO2) বা ড্রাই কেমিক্যাল পাউডার এক্সটিংগুইসার।",
                methodEn = "Always isolate the circuit first. CO2 or dry chemical powder are non-conductive and ideal to put down the sparks.",
                warningBn = "বিদ্যুৎ সংযোগ বিচ্ছিন্ন না করা পর্যন্ত পানি ব্যবহার করা সম্পূর্ণ নিষিদ্ধ ও মারাত্মক ঝুঁকিপূর্ণ! কারণ সাধারণ পানি বিদ্যুৎ পরিবাহী।",
                warningEn = "NEVER throw water on a live electrical fire! Water conducts electricity, presenting fatal electrocution risks to responders.",
                dangerIndex = 1
            ),
            FireClassItem(
                classId = "F",
                titleBn = "শ্রেণি 'এফ' বা ভোজ্যতেল ও চর্বি",
                titleEn = "Class F: Kitchen Fats",
                icon = "🍳",
                color = Color(0xFF64748B), // Steel gray pan
                materialsBn = "সয়াবিন তেল, সরিষার তেল, ঘি, ডালডা এবং প্রাণিজ চর্বি বা স্যাক চর্বি।",
                materialsEn = "Commercial cooking oils, butter, frying grease, lard.",
                methodBn = "সবচেয়ে উত্তম মাধ্যম হলো 'ওয়েট কেমিক্যাল' (Wet Chemical) এক্সটিংগুইসার (পটাশিয়াম কার্বোনেট বেজড)। এছাড়া ফায়ার ব্ল্যাঙ্কেট বা ভিজা মোটা বস্তা দিয়ে ঢেকে দেয়া সহজ।",
                methodEn = "Superb rating is Wet Chemical extinguishers which soapify and cool lipids. Thin fire blankets operate nicely with ease.",
                warningBn = "পানি দিলে তেল বা চর্বি ছিটকে উপরে উঠে শরীরে এবং চারপাশের দেয়ালে প্রচণ্ডভাবে আগুন ছড়িয়ে পড়বে!",
                warningEn = "Using water on hot cooking oil fires causes extreme steam eruptions, instantly throwing burning lipids over responders and structures!",
                dangerIndex = 2
            )
        )
    }

    var expandedClassId by remember { mutableStateOf<String?>("A") }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = if (language == "bn") "৬টি আগুনের শ্রেণি ও নির্বাপণ পদ্ধতি" else "6 Classes of Fire & Tactics",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        fireClasses.forEach { item ->
            val isExpanded = expandedClassId == item.classId
            
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF131111)),
                border = BorderStroke(
                    width = if (isExpanded) 1.5.dp else 1.dp,
                    color = if (isExpanded) item.color else Color(0xFF27272A)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        expandedClassId = if (isExpanded) null else item.classId
                    }
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    // Header Row
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(item.color.copy(alpha = 0.15f))
                            ) {
                                Text(text = item.icon, fontSize = 18.sp)
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = if (language == "bn") item.titleBn else item.titleEn,
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                                color = Color.White
                            )
                        }
                        
                        Icon(
                            imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                            contentDescription = "Expand",
                            tint = Color.Gray
                        )
                    }

                    // Expanded Section
                    AnimatedVisibility(
                        visible = isExpanded,
                        enter = expandVertically() + fadeIn(),
                        exit = shrinkVertically() + fadeOut()
                    ) {
                        Column(modifier = Modifier.padding(top = 14.dp)) {
                            HorizontalDivider(color = Color(0xFF27272A), modifier = Modifier.padding(bottom = 12.dp))

                            // Fuel Materials Details
                            Text(
                                text = if (language == "bn") "🔥 অন্তর্ভুক্ত দাহ্যবস্তুসমূহ:" else "🔥 Burning Materials:",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                color = item.color
                            )
                            Text(
                                text = if (language == "bn") item.materialsBn else item.materialsEn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.9f),
                                modifier = Modifier.padding(bottom = 12.dp, top = 2.dp)
                            )

                            // Extinction Method Details
                            Text(
                                text = if (language == "bn") "🧯 নির্বাপণ রণকৌশল ও মাধ্যম:" else "🧯 Tactical Extinguishing Guide:",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = if (language == "bn") item.methodBn else item.methodEn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.9f),
                                modifier = Modifier.padding(bottom = 12.dp, top = 2.dp)
                            )

                            // Warnings block
                            val warningBoxBg = if (item.dangerIndex == 1) Color(0xFFEF4444).copy(alpha = 0.12f) else Color(0xFFF97316).copy(alpha = 0.08f)
                            val warningBoxBorder = if (item.dangerIndex == 1) Color(0xFFEF4444).copy(alpha = 0.3f) else Color(0xFFF97316).copy(alpha = 0.2f)
                            val warningIconTint = if (item.dangerIndex == 1) Color(0xFFEF4444) else Color(0xFFF97316)

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(warningBoxBg, RoundedCornerShape(8.dp))
                                    .border(1.dp, warningBoxBorder, RoundedCornerShape(8.dp))
                                    .padding(10.dp)
                            ) {
                                Row(verticalAlignment = Alignment.Top) {
                                    Icon(
                                        imageVector = if (item.dangerIndex == 1) Icons.Default.Warning else Icons.Default.Info,
                                        contentDescription = "Warning",
                                        tint = warningIconTint,
                                        modifier = Modifier.size(16.dp).padding(top = 2.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = if (language == "bn") item.warningBn else item.warningEn,
                                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp, lineHeight = 16.sp),
                                        color = Color.White.copy(alpha = 0.85f)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

data class FireClassItem(
    val classId: String,
    val titleBn: String,
    val titleEn: String,
    val icon: String,
    val color: Color,
    val materialsBn: String,
    val materialsEn: String,
    val methodBn: String,
    val methodEn: String,
    val warningBn: String,
    val warningEn: String,
    val dangerIndex: Int // 1 = Critical hazard, 2 = warning alert
)

@Composable
fun FireExtinguishVisuals(language: String) {
    var selectedMethod by remember { mutableStateOf(1) } // 1 = Smothering, 2 = Cooling, 3 = Starvation, 4 = Poisoning
    var isSimulated by remember { mutableStateOf(false) }

    // Reset simulator when switching tabs
    LaunchedEffect(selectedMethod) {
        isSimulated = false
    }

    val methodTitle = when (selectedMethod) {
        1 -> if (language == "bn") "১. স্মুদারিং (অক্সিজেন সীমিতকরণ) 💨" else "1. Smothering (Oxygen Deprivation)"
        2 -> if (language == "bn") "২. কুলিং (তাপমাত্রা ও হিট সীমিতকরণ) 🌡️" else "2. Cooling (Heat Suppressing)"
        3 -> if (language == "bn") "৩. স্টারভেশন (দাহ্যবস্তু কমিয়ে অনাহারকরণ) 🪵" else "3. Starvation (Fuel Deprivation)"
        else -> if (language == "bn") "৪. পয়জনিং দ্যা ফ্লেম (রাসায়নিক বন্ধন ভাঙা) ⛓️" else "4. Poisoning the Flame (Chain Breaking)"
    }

    val systemDesc = when (selectedMethod) {
        1 -> if (language == "bn") {
            "বাতাসে প্রজ্জ্বলনের জন্য আবশ্যক ২০.৯৩% অক্সিজেনের পরিমাণ ন্যূনতম ১৬% এর নিচে নামিয়ে এনে বাতাস প্রবাহ সম্পূর্ণ বিচ্ছিন্ন করার নীতি। এটি প্রজ্জ্বলনক্ষেত্রে চাদর বা প্রলেপ দেওয়ার মতো অক্সিজেন বন্ধ করে দেয়।"
        } else {
            "Reducing ambient oxygen content below the 16% threshold. It blocks fresh atmospheric air currents from fueling active combustion chambers."
        }
        2 -> if (language == "bn") {
            "আগুন থেকে চরম গতিতে তাপ বের করে তা দহন তাপের নিম্নে নামিয়ে আনা। পানি এখানে তাপের সুগ্রাহী শোষক হিসেবে কাজ করে এবং তাপের মাত্রা রাসায়নিক বিক্রিয়া এলাকার বাইরে ফেলে দেয়।"
        } else {
            "Abruptly removing thermal energy from burning fuels to bring it below the exact flash/ignition point. Water absorbs massive units of heat instantly."
        }
        3 -> if (language == "bn") {
            "জ্বালানি বা দাহ্য পদার্থ সরিয়ে নেওয়া। এর ২টি প্রধান ব্যবহারিক উপায় রয়েছে: (ক) অক্ষত জ্বালানিকে আগুন থেকে দূরে নেওয়া, এবং (খ) ছিটকে পড়া জ্বলন্ত জ্বলনকে মূল অক্ষত স্তূপ থেকে বিচ্ছিন্ন করে আলাদা নিভানো।"
        } else {
            "De-escalating fuel support. It involves two operational pathways: (a) removing unburnt fuel from the fire field, and (b) isolating fragment flames into small manageable segments."
        }
        else -> if (language == "bn") {
            "মুক্ত র‍্যাডিক্যালের অবিচ্ছিন্ন রাসায়নিক বিক্রিয়া চেইনকে বন্ধ করা। ড্রাই রাসায়নিক ডাস্ট (DCP) সরাসরি হাইড্রোজেন-অক্সাইড চেইন মলিকিউলগুলোকে আক্রমণ করে প্রজ্জ্বলন শক্তি অকেজো করে দেয়।"
        } else {
            "Suppressing free radical molecular conversions. Dry chemical powders physically encapsulate and quench high-velocity combustion intermediates."
        }
    }

    val actionButtonText = when (selectedMethod) {
        1 -> if (language == "bn") "ভেজা কম্বল বা চট দিয়ে ঢেকে দিন" else "Apply Damp Fire Blanket"
        2 -> if (language == "bn") "পানি স্প্রে করুন (Cooling Spray)" else "Discharge Cooling Water Spray"
        3 -> if (language == "bn") "অক্ষত দাহ্যবস্তু সরিয়ে দিন (Isolate Fuel)" else "Isolate and Remove Unburnt Fuel"
        else -> if (language == "bn") "DCP ড্রাই কেমিক্যাল স্প্রে করুন" else "Shoot DCP (Dry Chemical Powder)"
    }

    val successText = when (selectedMethod) {
        1 -> if (language == "bn") "অক্সিজেন সরবরাহ ০% এ নেমে গেছে! আগুন সম্পূর্ণ স্মুদারিং হয়েছে। ✅" else "Oxygen flow choked! Combustion smothered successfully. ✅"
        2 -> if (language == "bn") "তাপমাত্রা ইগনিশন লিমিটের নিচে অর্জিত হয়েছে! কুলিং সম্পূর্ণ সফল। ✅" else "Heat lowered below vaporization threshold! Cooling complete. ✅"
        3 -> if (language == "bn") "জ্বালানি সম্পূর্ণ বিচ্ছিন্ন! নতুন জ্বলন কণা তৈরি হওয়ার ক্ষেত্র নাই। ✅" else "Fuel source fully isolated! Starvation complete. ✅"
        else -> if (language == "bn") "রাসায়নিক চেইন বিক্রিয়া ভেঙে দেওয়া গেছে! পয়েন্ট অফ সায়েন্স শেষ। ✅" else "Chemical combustion chain severed! Poisoning complete. ✅"
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF131111)),
        border = BorderStroke(1.dp, Color(0xFF27272A)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Section Title
            Text(
                text = if (language == "bn") "অগ্নি নির্বাপণের ৪টি বৈজ্ঞানিক কৌশল (ইন্টারেক্টিভ সিমুলেটর)" else "4 Fire Extinction Scientific Tactics (Interactive)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            // Dynamic Interactive Canvas representation
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF0F0E0E))
                    .border(1.dp, Color(0xFF27272A), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                // Background visual vectors or grid
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val width = size.width
                    val height = size.height
                    
                    // Draw a visual representing the breaking elements of the tetrahedron
                    val centerX = width / 2
                    val centerY = height / 2

                    // Draw abstract orbits showing connections
                    drawCircle(
                        color = Color.DarkGray.copy(alpha = 0.2f),
                        radius = 65.dp.toPx(),
                        center = Offset(centerX, centerY),
                        style = Stroke(width = 2f)
                    )
                }

                // Fire state illustration
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    if (!isSimulated) {
                        // High danger state
                        Text(
                            text = "🔥",
                            fontSize = 62.sp,
                            modifier = Modifier.animateContentSize()
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Box(
                            modifier = Modifier
                                .background(Color(0xFFEF4444).copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                                .border(1.dp, Color(0xFFEF4444).copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (language == "bn") "সিলিন্ডার দাহ্যমান / আগুন জ্বলন্ত" else "Combustion Sustained (Active)",
                                color = Color(0xFFFCA5A5),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    } else {
                        // Safely put out state
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.size(62.dp)
                        ) {
                            Text(
                                text = "💨",
                                fontSize = 54.sp
                            )
                            Text(
                                text = "✅",
                                fontSize = 28.sp,
                                modifier = Modifier.align(Alignment.BottomEnd)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .background(Color(0xFF10B981).copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                                .border(1.dp, Color(0xFF10B981).copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (language == "bn") "নির্বাপিত / বিপদ মুক্ত" else "Extinguished / Fire Out",
                                color = Color(0xFF6EE7B7),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Interactive tetrahedron visual badges
                // Top-left node (Oxygen)
                val oxyAlpha = if (selectedMethod == 1 && isSimulated) 0.15f else 1.0f
                val oxyColor = if (selectedMethod == 1) Color(0xFF3B82F6).copy(alpha = oxyAlpha) else Color(0xFF3B82F6).copy(alpha = 0.4f)
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                        .background(oxyColor, RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (language == "bn") "অক্সিজেন 💨" else "Oxygen 💨",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Top-right node (Heat)
                val heatAlpha = if (selectedMethod == 2 && isSimulated) 0.15f else 1.0f
                val heatColor = if (selectedMethod == 2) Color(0xFFEF4444).copy(alpha = heatAlpha) else Color(0xFFEF4444).copy(alpha = 0.4f)
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                        .background(heatColor, RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (language == "bn") "তাপমাত্রা 🌡️" else "Heat 🌡️",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Bottom-left node (Fuel)
                val fuelAlpha = if (selectedMethod == 3 && isSimulated) 0.15f else 1.0f
                val fuelColor = if (selectedMethod == 3) Color(0xFFF59E0B).copy(alpha = fuelAlpha) else Color(0xFFF59E0B).copy(alpha = 0.4f)
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(12.dp)
                        .background(fuelColor, RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (language == "bn") "দাহ্যবস্তু 🪵" else "Fuel 🪵",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Bottom-right node (Chain Reaction)
                val chainAlpha = if (selectedMethod == 4 && isSimulated) 0.15f else 1.0f
                val chainColor = if (selectedMethod == 4) Color(0xFF8B5CF6).copy(alpha = chainAlpha) else Color(0xFF8B5CF6).copy(alpha = 0.4f)
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(12.dp)
                        .background(chainColor, RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (language == "bn") "রাসায়নিক বিক্রিয়া ⛓️" else "Chain Rxn ⛓️",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Selector Tabs Grid 2x2
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    // Method 1
                    Button(
                        onClick = { selectedMethod = 1 },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedMethod == 1) Color(0xFF3B82F6) else Color(0xFF221F1F),
                            contentColor = if (selectedMethod == 1) Color.White else Color.Gray
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp),
                        contentPadding = PaddingValues(4.dp)
                    ) {
                        Text(
                            text = if (language == "bn") "স্থায়ী স্মুদারিং" else "Smothering",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }

                    // Method 2
                    Button(
                        onClick = { selectedMethod = 2 },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedMethod == 2) Color(0xFFEF4444) else Color(0xFF221F1F),
                            contentColor = if (selectedMethod == 2) Color.White else Color.Gray
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp),
                        contentPadding = PaddingValues(4.dp)
                    ) {
                        Text(
                            text = if (language == "bn") "জরুরি কুলিং" else "Cooling",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    // Method 3
                    Button(
                        onClick = { selectedMethod = 3 },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedMethod == 3) Color(0xFFF59E0B) else Color(0xFF221F1F),
                            contentColor = if (selectedMethod == 3) Color.White else Color.Gray
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp),
                        contentPadding = PaddingValues(4.dp)
                    ) {
                        Text(
                            text = if (language == "bn") "দাহ্যবস্তু স্টারভেশন" else "Starvation",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }

                    // Method 4
                    Button(
                        onClick = { selectedMethod = 4 },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedMethod == 4) Color(0xFF8B5CF6) else Color(0xFF221F1F),
                            contentColor = if (selectedMethod == 4) Color.White else Color.Gray
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp),
                        contentPadding = PaddingValues(4.dp)
                    ) {
                        Text(
                            text = if (language == "bn") "রাসায়নিক পয়জনিং" else "Poisoning",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Action / Simulator button inside a cool box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF1E1B1B), RoundedCornerShape(12.dp))
                    .padding(14.dp)
            ) {
                Column {
                    Text(
                        text = methodTitle,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = systemDesc,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.LightGray,
                        lineHeight = 16.sp
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    if (!isSimulated) {
                        Button(
                            onClick = { isSimulated = true },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = when (selectedMethod) {
                                    1 -> Color(0xFF3B82F6)
                                    2 -> Color(0xFFEF4444)
                                    3 -> Color(0xFFF59E0B)
                                    else -> Color(0xFF8B5CF6)
                                }
                            ),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(40.dp)
                        ) {
                            Text(text = actionButtonText, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    } else {
                        // Success warning card
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFF10B981).copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                                .border(1.dp, Color(0xFF10B981).copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                                .padding(12.dp)
                        ) {
                            Text(
                                text = successText,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFF6EE7B7)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MonogramVisuals(language: String) {
    var selectedElement by remember { mutableStateOf(1) } // 1: Anchor, 2: Torch, 3: Axes
    
    val detailsTitle = when (selectedElement) {
        1 -> if (language == "bn") "৩ ডানা বিশিষ্ট নোঙর ⚓" else "3-Winged Anchor ⚓"
        2 -> if (language == "bn") "জ্বলন্ত মশাল 🔥" else "Burning Torch 🔥"
        else -> if (language == "bn") "অগ্নি নির্বাপক কুঠার 🪓" else "Crossed Axes 🪓"
    }
    
    val detailsDesc = when (selectedElement) {
        1 -> if (language == "bn") "জলপথ, আকাশপথ ও স্থলপথের যেকোনো দুর্যোগে ত্রিমাত্রিক সাড়াদানের দৃঢ় প্রতীক। বাংলাদেশ যে কোনো উদ্ধারকার্যে সক্ষম তা এই নোঙর দিয়ে প্রকাশ পায়।" else "Represents tri-dimensional hazard response capacity across water, air, and terrain. Highlighting 360-degree readiness."
        2 -> if (language == "bn") "সার্বক্ষণিক প্রস্তুতি, প্রখর আত্মবিশ্বাস ও অতুলনীয় সাহসিকতার বার্তা প্রকাশ করে। বিপদের আঁধারে ফায়ার সার্ভিসের অবিরাম আশার আলো।" else "Signifies unwavering courage, alert readiness, and hope during the darkest hour of emergency."
        else -> if (language == "bn") "মাঠপর্যায়ে উদ্ধার অভিযানের সবচেয়ে গুরুত্বপূর্ণ, ঐতিহ্যবাহী ও কার্যকর হাতিয়ার নির্দেশ করে। ধ্বংসাবশেষ ও বাধা কেটে পথ তৈরির প্রতীক।" else "Represents direct, active, and ground-level tactical rescue operations. An emblem of breaking obstacles."
    }
    
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF131111)),
        border = BorderStroke(1.dp, Color(0xFF27272A)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = if (language == "bn") "ইন্টারেক্টিভ মনোগ্রাম এক্সপ্লোরার" else "Interactive Monogram Explorer",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .background(Color(0xFF0F0E0E), CircleShape)
                    .border(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(100.dp)) {
                    // Draw symbolic emblem
                    drawCircle(
                        color = Color(0xFFEF4444).copy(alpha = 0.15f),
                        radius = size.width / 2
                    )
                    
                    // Draw outer border orbit
                    drawCircle(
                        color = Color(0xFFEF4444).copy(alpha = 0.3f),
                        radius = size.width * 0.45f,
                        style = Stroke(width = 2f)
                    )
                }
                
                // Overlay text representing the symbol with animated highlighted parts
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = when (selectedElement) {
                            1 -> "⚓"
                            2 -> "🔥"
                            else -> "🪓"
                        },
                        fontSize = 48.sp,
                        modifier = Modifier.animateContentSize()
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = { selectedElement = 1 },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedElement == 1) Color(0xFF3B82F6) else Color(0xFF221F1F)
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.weight(1f).height(40.dp)
                ) {
                    Text(text = if (language == "bn") "নোঙ্গর" else "Anchor", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
                
                Button(
                    onClick = { selectedElement = 2 },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedElement == 2) Color(0xFFEF4444) else Color(0xFF221F1F)
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.weight(1f).height(40.dp)
                ) {
                    Text(text = if (language == "bn") "মশাল" else "Torch", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
                
                Button(
                    onClick = { selectedElement = 3 },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedElement == 3) Color(0xFFF59E0B) else Color(0xFF221F1F)
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.weight(1f).height(40.dp)
                ) {
                    Text(text = if (language == "bn") "কুঠার" else "Axe", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF1E1B1B), RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Column {
                    Text(text = detailsTitle, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = detailsDesc, style = MaterialTheme.typography.bodySmall, color = Color.LightGray, lineHeight = 16.sp)
                }
            }
        }
    }
}

@Composable
fun HistoryTimelineVisuals(language: String) {
    var selectedIndex by remember { mutableStateOf(4) } // Default 1981
    val years = listOf("1942", "1947", "1950", "1971", "1981")
    
    val titleBn = when (selectedIndex) {
        0 -> "১৯৪২: দ্বিতীয় বিশ্বযুদ্ধ ও এয়ার রেইড প্রিকশন্স (ARP)"
        1 -> "১৯৪৭: ভারত বিভক্তি ও পূর্ব পাকিস্তান ফায়ার ডাইরেক্টরেট"
        2 -> "১৯৫০: পাকিস্তান সিভিল ডিফেন্স ও আইনি স্বীকৃতি"
        3 -> "১৯৭১: মহান মুক্তিযুদ্ধ ও লালবাগ-পলাশী বীরদের প্রতিরোধ"
        else -> "১৯৮১: আধুনিক রূপ এবং ৩টি বিভাগের ঐতিহাসিক একীকরণ"
    }
    val titleEn = when (selectedIndex) {
        0 -> "1942: World War II Air Raid Precautions (ARP)"
        1 -> "1947: Partition & East Pakistan Fire Service"
        2 -> "1950: Pakistan Civil Defense Formation"
        3 -> "1971: Liberation War & Heroism at Palashi"
        else -> "1981: Formation of Modern Integrated FSCD"
    }
    
    val descBn = when (selectedIndex) {
        0 -> "দ্বিতীয় বিশ্বযুদ্ধের অবহেলা এড়াতে যুদ্ধে আক্রান্ত এলাকায় জরুরি প্রস্তুতির অংশ হিসেবে ARP ফায়ার স্টেশন স্থাপন করা হয় যা ফায়ার সার্ভিসের ভিত্তি।"
        1 -> "পূর্ব পাকিস্তানে ২৬টি ফায়ার ও ৪টি নৌ স্টেশন নিয়ে ৫ নং সিমসন রোডে আনুষ্ঠানিকভাবে যাত্রা শুরু করে ইস্ট পাকিস্তান ফায়ার সার্ভিস।"
        2 -> "১৯৫০ সালে সিভিল ডিফেন্স শুরু হয়। ১৯৫১ এবং ১৯৫২ সালে আইন প্রণয়নের মাধ্যমে এটি দেশের সিভিল নিরাপত্তার মূল স্তম্ভে রূপ নেয়।"
        3 -> "২৫শে মার্চ কালরাতে পলাশী ফায়ার স্টেশনের অগ্নিসেনারা রাস্তায় গাছ ফেলে পাকিস্তানি বাহিনীকে বাধা দেন। এতে ক্ষিপ্ত হয়ে শত্রু আক্রমণ চালালে ৬ জন বীর অগ্নিসেনা শহীদ হন।"
        else -> "৯ই এপ্রিল ফায়ার সার্ভিস, সিভিল ডিফেন্স ও সড়ক ও জনপথের রেসকিউ বিভাগ একীভূত হয়ে আজকের সুশৃঙ্খল স্বয়ংসম্পূর্ণ বাহিনী আত্মপ্রকাশ করে।"
    }
    val descEn = when (selectedIndex) {
        0 -> "As part of wartime precautions during WWII, civilian defense posts were formed to combat damage from heavy bombings."
        1 -> "Officially started with 26 fire stations and 4 riverine units in Simson Road, Dhaka under retiring pioneer P.J. Hossain."
        2 -> "Enacted the 1951 and 1952 Acts to legally establish Civil Defence programs across high-risk urban communities."
        3 -> "On the night of March 25th, firefighters built road blockades against invading tanks. 6 brave firemen were killed at Palashi Station."
        else -> "Consolidated three separate rescue divisions into a state-of-the-art department under the Ministry of Home Affairs."
    }
    
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF131111)),
        border = BorderStroke(1.dp, Color(0xFF27272A)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = if (language == "bn") "ফায়ার সার্ভিসের ইতিহাস টাইমলাইন" else "FSCD History Timeline",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            // Timeline Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF0F0E0E), RoundedCornerShape(12.dp))
                    .padding(vertical = 12.dp, horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                years.forEachIndexed { index, year ->
                    val isSelected = index == selectedIndex
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clickable { selectedIndex = index }
                            .padding(4.dp)
                    ) {
                        Text(
                            text = year,
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Gray,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                        Box(
                            modifier = Modifier
                                .size(if (isSelected) 14.dp else 8.dp)
                                .clip(CircleShape)
                                .background(if (isSelected) MaterialTheme.colorScheme.primary else Color.DarkGray)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF1E1B1B), RoundedCornerShape(12.dp))
                    .padding(14.dp)
            ) {
                Column {
                    Text(
                        text = if (language == "bn") titleBn else titleEn,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (language == "bn") descBn else descEn,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.LightGray,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
fun StationClassVisuals(language: String) {
    var selectedClass by remember { mutableStateOf("A") } // A, B, C
    
    val info = when (selectedClass) {
        "A" -> Triple(
            if (language == "bn") "এ গ্রেড (Class A) - অত্যন্ত গুরুত্বপূর্ণ" else "Class A - High Importance",
            if (language == "bn") "কমপক্ষে ৩৫-৪৫ জন কর্মী" else "Minimum 35-45 personnel",
            if (language == "bn") "৪-৫টি বড় পাম্প গাড়ি ও ওয়াটার ক্যানন সহ অত্যাধুনিক হাইড্রোলিক ইমপ্যাক্ট ল্যাডার ট্রাক।" else "4-5 heavy engines, water sprays, and state-of-the-art hydraulic platform ladder trucks."
        )
        "B" -> Triple(
            if (language == "bn") "বি গ্রেড (Class B) - গুরুত্বপূর্ণ জেলা/উপজেলা" else "Class B - District/Major Upazila",
            if (language == "bn") "কমপক্ষে ২৫-৩০ জন কর্মী" else "Minimum 25-30 personnel",
            if (language == "bn") "২-৩টি পাম্প গাড়ি, পানি সরবরাহকারী গাড়ি এবং প্রয়োজনীয় রেসকিউ কিট।" else "2-3 dynamic pumps, standard water tenders, and essential rescue gear kits."
        )
        else -> Triple(
            if (language == "bn") "সি গ্রেড (Class C) - দূরবর্তী/স্বল্প গুরুত্বের উপজেলা" else "Class C - Remote/Small Upazila",
            if (language == "bn") "কমপক্ষে ১৫-২০ জন কর্মী" else "Minimum 15-20 personnel",
            if (language == "bn") "১-২টি পাম্প গাড়ি ও প্রাথমিক উদ্ধার ইকুইপমেন্ট।" else "1-2 pumps and standard first-intervention equipment blocks."
        )
    }
    
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF131111)),
        border = BorderStroke(1.dp, Color(0xFF27272A)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = if (language == "bn") "ফায়ার স্টেশনের শ্রেণি ভিত্তিক তুলনা" else "Fire Station Grade Comparison",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                listOf("A", "B", "C").forEach { cls ->
                    val isSelected = selectedClass == cls
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (isSelected) MaterialTheme.colorScheme.primary else Color(0xFF1E1B1B))
                            .clickable { selectedClass = cls }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (language == "bn") "গ্রেড $cls" else "Grade $cls",
                            color = if (isSelected) Color.White else Color.Gray,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF0F0E0E), RoundedCornerShape(12.dp))
                    .padding(14.dp)
            ) {
                Text(text = info.first, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = Color.White)
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "🧑‍🚒", fontSize = 20.sp, modifier = Modifier.padding(end = 8.dp))
                    Column {
                        Text(text = if (language == "bn") "অনুমোদিত জনবল" else "Personnel Strength", fontSize = 10.sp, color = Color.Gray)
                        Text(text = info.second, fontSize = 12.sp, color = Color.LightGray, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "🚒", fontSize = 20.sp, modifier = Modifier.padding(end = 8.dp))
                    Column {
                        Text(text = if (language == "bn") "গুরুত্বপূর্ণ সরঞ্জামাদি" else "Primary Rescue Fleet", fontSize = 10.sp, color = Color.Gray)
                        Text(text = info.third, fontSize = 12.sp, color = Color.LightGray, lineHeight = 16.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun FlameSmokeColorVisuals(language: String) {
    var isFlameTab by remember { mutableStateOf(false) } // true = Flame, false = Smoke
    var selectedItem by remember { mutableStateOf(0) } // 0, 1, 2
    
    val items = if (isFlameTab) {
        listOf(
            Triple(if (language == "bn") "হলুদ / লাল শিখা 🔥" else "Yellow / Red Flame 🔥", Color(0xFFEAB308), if (language == "bn") "কাঠ, কয়লা বা সাধারণ দাহ্যবস্তুর পুড়ানো প্রকাশ করে। তাপ উৎপাদন তুলনামূলক স্বাভাবিক।" else "Demonstrates typical carbonitious combustion such as wood, dry paper, and grass."),
            Triple(if (language == "bn") "নীল শিখা 🔹" else "Blue Flame 🔹", Color(0xFF3B82F6), if (language == "bn") "গ্যাসীয় দহন নির্দেশ করে। এটি অত্যন্ত দক্ষ দহন ও চরম উচ্চ তাপমাত্রা প্রকাশ করে।" else "Indicates highly efficient gas/hydrocarbon combustion with extreme temperatures."),
            Triple(if (language == "bn") "সবুজ বা চমৎকার লাল শিখা 🟢" else "Greenish / Metallic Flame 🟢", Color(0xFF22C55E), if (language == "bn") "কপার, সোডিয়াম বা কোনো জটিল কেমিক্যাল দহন নির্দেশ করে। মারাত্মক বিষাক্ত গ্যাস উৎপন্ন হতে পারে।" else "Warns of specialized mineral/metal combustion. Releases dense noxious particles.")
        )
    } else {
        listOf(
            Triple(if (language == "bn") "সাদা / হালকা ধূসর ধোঁয়া 💨" else "White / Grey Smoke 💨", Color(0xFFE4E4E7), if (language == "bn") "কাঠ, কাগজ বা ঘাসের প্রথম স্তরের দহন। জলীয় বাষ্পের পরিমাণ প্রচুর থাকে।" else "Indicates low-intensity combustion of vegetation, wood, and water vapor particles."),
            Triple(if (language == "bn") "ঘন কুচকুচে কালো ধোঁয়া 🛢️" else "Dense Black Smoke 🛢️", Color(0xFF27272A), if (language == "bn") "পেট্রোলিয়াম, প্লাস্টিক, টায়ার বা আঠালো আলকাতরার জ্বলন। তীব্র দমবন্ধকারী গ্যাস ছড়ায়।" else "Indicates high-polymer petrochemical burn. Extremely toxic with asphyxiation risks."),
            Triple(if (language == "bn") "হলুদ বা বাদামী ধোঁয়া ⚠️" else "Yellowish / Mustard Smoke ⚠️", Color(0xFFCA8A04), if (language == "bn") "মারাত্মক বিষাক্ত এসিড বা কেমিক্যালের উপস্থিতি ও বিপজ্জনক ধোঁয়াশা প্রকাশ করে।" else "Alerts to active chemical/acid evaporation. Do not inhale without SCBA respirators!")
        )
    }
    
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF131111)),
        border = BorderStroke(1.dp, Color(0xFF27272A)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = if (language == "bn") "শিখা ও ধোঁয়ার রং বিশ্লেষণ" else "Flame & Smoke Color Diagnostics",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            // Selector row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF221F1F), RoundedCornerShape(16.dp))
                    .padding(3.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (!isFlameTab) MaterialTheme.colorScheme.primary else Color.Transparent)
                        .clickable { isFlameTab = false; selectedItem = 0 }
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = if (language == "bn") "ধোঁয়ার রং (Smoke)" else "Smoke Colors", color = if (!isFlameTab) Color.White else Color.Gray, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (isFlameTab) MaterialTheme.colorScheme.primary else Color.Transparent)
                        .clickable { isFlameTab = true; selectedItem = 0 }
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = if (language == "bn") "শেখা বা ফায়ার কালার" else "Flame Colors", color = if (isFlameTab) Color.White else Color.Gray, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Interactive Display Canvas showing gradient
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF0F0E0E))
                    .border(1.dp, Color(0xFF27272A), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val brush = Brush.radialGradient(
                        colors = listOf(items[selectedItem].second.copy(alpha = 0.8f), Color.Transparent),
                        center = center,
                        radius = size.width * 0.35f
                    )
                    drawCircle(brush = brush, radius = size.width * 0.35f)
                }
                
                Text(
                    text = if (isFlameTab) "🔥" else "💨",
                    fontSize = 44.sp,
                    color = Color.White
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                items.forEachIndexed { idx, item ->
                    val isSelected = selectedItem == idx
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .border(1.dp, if (isSelected) MaterialTheme.colorScheme.primary else Color(0xFF27272A), RoundedCornerShape(8.dp))
                            .background(if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.12f) else Color(0xFF131111))
                            .clickable { selectedItem = idx }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = item.first.split(" ")[0],
                            color = if (isSelected) MaterialTheme.colorScheme.primary else Color.LightGray,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF1E1B1B), RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Column {
                    Text(text = items[selectedItem].first, fontWeight = FontWeight.Bold, color = Color.White, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = items[selectedItem].third, fontSize = 11.sp, color = Color.LightGray, lineHeight = 16.sp)
                }
            }
        }
    }
}

@Composable
fun NFPADiamondVisuals(language: String) {
    var healthLevel by remember { mutableStateOf(3) }
    var fireLevel by remember { mutableStateOf(4) }
    var reactLevel by remember { mutableStateOf(2) }
    
    val healthDesc = when (healthLevel) {
        0 -> if (language == "bn") "স্তর ০: স্বাভাবিক ক্ষতিহীন পদার্থ (যেমন পানি)।" else "Level 0: Standard non-hazardous substance."
        1 -> if (language == "bn") "স্তর ১: সামান্য অস্বস্তিকর ক্ষত সৃষ্টি করতে পারে।" else "Level 1: Captures minor temporary irritation."
        2 -> if (language == "bn") "স্তর ২: তাৎক্ষণিক চিকিৎসা আবশ্যক। চোখ/ত্বকে এলার্জি।" else "Level 2: Intense or continuous exposure can cause temporary incapacitation."
        3 -> if (language == "bn") "স্তর ৩: অত্যন্ত মারাত্মক। ত্বকে ক্ষত ও স্থায়ী অঙ্গহানি।" else "Level 3: Extremely dangerous. Corrosive, can damage organs."
        else -> if (language == "bn") "স্তর ৪: সামান্য স্পর্শেই নিশ্চিত মৃত্যু বা স্থায়ী দীর্ঘকালীন পঙ্গুত্ব।" else "Level 4: Deadly. Prevents cellular oxygen absorption or burns skin instantly."
    }
    
    val fireDesc = when (fireLevel) {
        0 -> if (language == "bn") "স্তর ০: কোনোভাবেই জ্বলবে না (যেমন তরল সোনা/বালি)।" else "Level 0: Will not burn under normal ambient temperatures."
        1 -> if (language == "bn") "স্তর ১: ২০০°F এর ওপরে গরম করা হলে জ্বলে।" else "Level 1: Flashpoint above 200°F (93.3°C)."
        2 -> if (language == "bn") "স্তর ২: ১০০°F থেকে ২০০°F এর মাঝে জ্বলে ওঠে।" else "Level 2: Flashpoint between 100°F and 200°F."
        3 -> if (language == "bn") "স্তর ৩: ১০০°F এর নিচে যেকোনো তাপমাত্রায় জ্বলে।" else "Level 3: Liquids and solids capable of ignition under almost all normal temperatures."
        else -> if (language == "bn") "স্তর ৪: স্বাভাবিক বাতাসে বা সামান্য তাপে তীব্র বিস্ফোরণ নিয়ে জ্বলে।" else "Level 4: Rapidly vaporizes or behaves as a explosive gas at ambient environments."
    }
    
    val reactDesc = when (reactLevel) {
        0 -> if (language == "bn") "স্তর ০: সম্পূর্ণ নিষ্ক্রিয় ও স্থিতিশীল।" else "Level 0: Stable, even under fire exposure."
        1 -> if (language == "bn") "স্তর ১: তাপে ও চাপে সামান্য অস্থিতিশীল হতে পারে।" else "Level 1: Becomes unstable at elevated heat or pressure."
        2 -> if (language == "bn") "স্তর ২: পানির সাথে তীব্র বিক্রিয়া বা ধাক্কায় বিস্ফোরিত হতে পারে।" else "Level 2: Direct water contact triggers high violent chemical reactions."
        3 -> if (language == "bn") "স্তর ৩: সামান্য ঝাঁকুনি বা ধাক্কায় স্বতঃস্ফূর্ত বিস্ফোরণ।" else "Level 3: Capable of detonation or explosive decomposition from shock."
        else -> if (language == "bn") "স্তর ৪: যেকোনো অবস্থাতেই সাধারণ ইম্প্যাক্ট বা স্বতঃস্ফূর্ত বিক্রিয়ায় বিধ্বংসী বিস্ফোরণ।" else "Level 4: Readily capable of detonation or explosive reaction at standard temperatures."
    }
    
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF131111)),
        border = BorderStroke(1.dp, Color(0xFF27272A)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = if (language == "bn") "NFPA 704 ডায়মন্ড কোড সিমুলেটর" else "NFPA 704 Fire Diamond Simulator",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            // Draw Diamond
            Box(
                modifier = Modifier
                    .size(160.dp)
                    .background(Color(0xFF0F0E0E), RoundedCornerShape(8.dp))
                    .border(1.dp, Color(0xFF27272A), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                // Background visual quadrants rotation
                Canvas(modifier = Modifier.size(110.dp)) {
                    val w = size.width
                    val h = size.height
                    
                    // Top (Red)
                    val pathRed = Path().apply {
                        moveTo(w / 2, 0f)
                        lineTo(w, h / 2)
                        lineTo(w / 2, h / 2)
                        close()
                    }
                    val pathRedLeft = Path().apply {
                        moveTo(w / 2, 0f)
                        lineTo(0f, h / 2)
                        lineTo(w / 2, h / 2)
                        close()
                    }
                    drawPath(pathRed, Color(0xFFEF4444).copy(alpha = 0.4f))
                    drawPath(pathRedLeft, Color(0xFFEF4444).copy(alpha = 0.4f))
                    
                    // Left (Blue)
                    val pathBlue = Path().apply {
                        moveTo(0f, h / 2)
                        lineTo(w / 2, h)
                        lineTo(w / 2, h / 2)
                        close()
                    }
                    drawPath(pathBlue, Color(0xFF3B82F6).copy(alpha = 0.4f))
                    
                    // Right (Yellow)
                    val pathYellow = Path().apply {
                        moveTo(w, h / 2)
                        lineTo(w / 2, h)
                        lineTo(w / 2, h / 2)
                        close()
                    }
                    drawPath(pathYellow, Color(0xFFEAB308).copy(alpha = 0.4f))
                }
                
                // Overlay text levels inside the quadrants using relative paddings
                // Blue (Health)
                Text(
                    text = healthLevel.toString(),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    modifier = Modifier.align(Alignment.CenterStart).padding(start = 32.dp)
                )
                
                // Red (Fire)
                Text(
                    text = fireLevel.toString(),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    modifier = Modifier.align(Alignment.TopCenter).padding(top = 28.dp)
                )
                
                // Yellow (Reactivity)
                Text(
                    text = reactLevel.toString(),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    modifier = Modifier.align(Alignment.CenterEnd).padding(end = 32.dp)
                )
                
                // White (Special Alert)
                Text(
                    text = "W",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 28.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Interaction sliders
            Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                // Health (Blue)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = if (language == "bn") "🟦 স্বাস্থ্য ঝুঁকি ($healthLevel)" else "🟦 Health ($healthLevel)", fontSize = 11.sp, color = Color.White, modifier = Modifier.weight(1.3f))
                    Slider(
                        value = healthLevel.toFloat(),
                        onValueChange = { healthLevel = it.toInt() },
                        valueRange = 0f..4f,
                        steps = 3,
                        modifier = Modifier.weight(2f)
                    )
                }
                // Flammability (Red)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = if (language == "bn") "🟥 জ্বলনশীলতা ($fireLevel)" else "🟥 Fire ($fireLevel)", fontSize = 11.sp, color = Color.White, modifier = Modifier.weight(1.3f))
                    Slider(
                        value = fireLevel.toFloat(),
                        onValueChange = { fireLevel = it.toInt() },
                        valueRange = 0f..4f,
                        steps = 3,
                        modifier = Modifier.weight(2f)
                    )
                }
                // Reactivity (Yellow)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = if (language == "bn") "🟨 ক্ষিপ্রতা ($reactLevel)" else "🟨 Reactive ($reactLevel)", fontSize = 11.sp, color = Color.White, modifier = Modifier.weight(1.3f))
                    Slider(
                        value = reactLevel.toFloat(),
                        onValueChange = { reactLevel = it.toInt() },
                        valueRange = 0f..4f,
                        steps = 3,
                        modifier = Modifier.weight(2f)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Description card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF1E1B1B), RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(text = healthDesc, fontSize = 11.sp, color = Color(0xFF60A5FA), lineHeight = 16.sp)
                    Text(text = fireDesc, fontSize = 11.sp, color = Color(0xFFF87171), lineHeight = 16.sp)
                    Text(text = reactDesc, fontSize = 11.sp, color = Color(0xFFFBBF24), lineHeight = 16.sp)
                }
            }
        }
    }
}

@Composable
fun ScubaSignalsVisuals(language: String) {
    var tugCount by remember { mutableStateOf(0) }
    var signalTranslation by remember { mutableStateOf("") }
    
    LaunchedEffect(tugCount) {
        if (tugCount > 0) {
            signalTranslation = when (tugCount) {
                1 -> if (language == "bn") "১ বার আলতো টান: 'আমি ঠিক আছি / কোনো সমস্যা নেই' (All OK is confirmed) 🟢" else "1 Tug: 'I am doing well / All OK' is confirmed 🟢"
                2 -> if (language == "bn") "২ বার টান: 'আস্তে আস্তে উপরে টানুন / গতি বাড়ান' (Pull up / Speed Up) 🟡" else "2 Tugs: 'Begin hoisting / Speed up extraction' 🟡"
                else -> if (language == "bn") "৩+ বার দ্রুত টান: 'আটকে গেছি! বিপদের সংকেত, তাত্ক্ষণিক সাহায্য চাই!' (SOS Emergency Distress) 🚨" else "3+ Speed Tugs: 'Critically trapped underwater! Dispatch standby rescue divers immediately!' 🚨"
            }
        }
    }
    
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF131111)),
        border = BorderStroke(1.dp, Color(0xFF27272A)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = if (language == "bn") "ডুবুরি লাইফলাইন রোপ সিগন্যাল সিমুলেটর" else "Diver Rope Tug Signals Simulator",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF0F0E0E))
                    .border(1.dp, Color(0xFF27272A), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = if (tugCount == 0) "⛓️ Rope Slack / রোপ শান্ত" else "💥 Wave Impulse Sent! / সংকেত প্রেরণ",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (tugCount == 0) Color.Gray else Color(0xFFEAB308)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Draw vibrating line matching tug states
                    Canvas(modifier = Modifier.fillMaxWidth().height(20.dp)) {
                        val w = size.width
                        val h = size.height / 2
                        val path = Path()
                        path.moveTo(0f, h)
                        
                        // Vibration sine wave amplitude based on tugCount
                        val amp = if (tugCount > 0) 15f else 0f
                        val cycles = if (tugCount > 0) 6 else 0
                        val step = w / 100
                        for (i in 0..100) {
                            val x = i * step
                            val y = h + (amp * kotlin.math.sin(i * cycles * 0.1f)).toFloat()
                            path.lineTo(x, y)
                        }
                        drawPath(path, Color(0xFF3B82F6), style = Stroke(width = 4f))
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = { tugCount = 1 },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.weight(1f).height(44.dp),
                    contentPadding = PaddingValues(2.dp)
                ) {
                    Text(text = if (language == "bn") "১ বার আলতো টান" else "1 Tug (All OK)", fontSize = 10.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                }
                
                Button(
                    onClick = { tugCount = 2 },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF59E0B)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.weight(1f).height(44.dp),
                    contentPadding = PaddingValues(2.dp)
                ) {
                    Text(text = if (language == "bn") "২ বার টান" else "2 Tugs (Pull Up)", fontSize = 10.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                }
                
                Button(
                    onClick = { tugCount = 3 },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.weight(1f).height(44.dp),
                    contentPadding = PaddingValues(2.dp)
                ) {
                    Text(text = if (language == "bn") "৩+ বার দ্রুত টান" else "3+ Tugs (Danger)", fontSize = 10.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = { tugCount = 0; signalTranslation = "" },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF221F1F)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth().height(36.dp)
                ) {
                    Text(text = if (language == "bn") "রিসেট করুন ⚙️" else "Reset Signal ⚙️", fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                }
            }
            
            if (signalTranslation.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF1E1B1B), RoundedCornerShape(12.dp))
                        .padding(14.dp)
                ) {
                    Text(
                        text = signalTranslation,
                        fontSize = 12.sp,
                        color = Color.LightGray,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
fun CprCoachVisuals(language: String) {
    var compressionCount by remember { mutableStateOf(0) }
    var breathCount by remember { mutableStateOf(0) }
    var stepState by remember { mutableStateOf(1) } // 1: Compressions, 2: Breaths, 3: Completed Cycle
    
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF131111)),
        border = BorderStroke(1.dp, Color(0xFF27272A)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = if (language == "bn") "সিপিআর স্পিড ও রিদম কোচ (৩০:২)" else "CPR Speed & Rhythm Coach (30:2)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            // Visual feedback area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF0F0E0E))
                    .border(1.dp, Color(0xFF27272A), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    if (stepState == 1) {
                        Text(
                            text = "🫁",
                            fontSize = 42.sp,
                            modifier = Modifier.animateContentSize()
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (language == "bn") "চেস্ট কম্প্রেশন দিন: $compressionCount / ৩০" else "Chest Compressions: $compressionCount / 30",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (language == "bn") "মিনিটে ১০০-১২০ বার দ্রুত ও বুক ২ ইঞ্চি ডাবাতে হবে!" else "Keep 100-120 per minute rhythm, press 2 inches deep!",
                            fontSize = 10.sp,
                            color = Color.Gray
                        )
                    } else if (stepState == 2) {
                        Text(
                            text = "😮‍💨",
                            fontSize = 42.sp,
                            modifier = Modifier.animateContentSize()
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (language == "bn") "মুখ দিয়ে কৃত্তিম শ্বাস দিন: $breathCount / ২" else "Rescue Breaths: $breathCount / 2",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF60A5FA)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (language == "bn") "৩০ বার কম্প্রেশনের পর ২ বার বুক ফুলিয়ে বাতাস দিন।" else "Blow 2 full rescue breaths into casualty airway.",
                            fontSize = 10.sp,
                            color = Color.Gray
                        )
                    } else {
                        Text(
                            text = "✅💖",
                            fontSize = 42.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (language == "bn") "১টি সম্পূর্ণ সাইকেল সফল! (৩০:২)" else "1 Complete CPR Cycle Successful!",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF10B981)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Interaction button
            if (stepState == 1) {
                Button(
                    onClick = {
                        if (compressionCount < 30) {
                            compressionCount++
                        }
                        if (compressionCount == 30) {
                            stepState = 2
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Text(text = if (language == "bn") "বুক প্রেস দিন (PRESS/PUMP)" else "PRESS / PUMP CHEST", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            } else if (stepState == 2) {
                Button(
                    onClick = {
                        if (breathCount < 2) {
                            breathCount++
                        }
                        if (breathCount == 2) {
                            stepState = 3
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3B82F6)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Text(text = if (language == "bn") "কৃত্তিম শ্বাস দিন (BLOW BREATH)" else "BLOW RESCUE BREATH", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            } else {
                Button(
                    onClick = {
                        compressionCount = 0
                        breathCount = 0
                        stepState = 1
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Text(text = if (language == "bn") "পরবর্তী সাইকেল শুরু করুন 🔄" else "Start Next CPR Cycle 🔄", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun VitalSignsMonitor(language: String) {
    var isDangerMode by remember { mutableStateOf(false) }
    
    val pulseRate = if (isDangerMode) 146 else 76
    val temperature = if (isDangerMode) "104.8°F 🌡️" else "98.6°F ✅"
    val bloodPressure = if (isDangerMode) "164 / 102" else "120 / 80"
    val spo2 = if (isDangerMode) "84% (Smoke Inhale)" else "99% (Normal)"
    
    val clinicalGuideline = if (isDangerMode) {
        if (language == "bn") "অ্যালার্ট: তীব্র অবস্ট্রাকশন বা তীব্র হিটস্ট্রেস! রোগীকে ঠাণ্ডা ছায়ায় আনুন, দ্রুত ইউনিফর্ম খুলে মাথায় জল ঢালুন এবং অক্সিজেন দিন।"
        else "CRITICAL ALERT: High temperature confirms Heat Stroke or Severe asphyxiation. Apply rapid cooling, strip turnout suit, administer high-flow oxygen."
    } else {
        if (language == "bn") "স্বাভাবিক পরিস্থিতি: ভিকটিমের ভাইটাল লক্ষণসমূহ স্থিতিশীল আছে। স্বাভাবিক তদারকি চালু রাখুন।"
        else "Vitals Stable: Sufferer is in baseline homeostasis condition. Continue monitoring."
    }
    
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF131111)),
        border = BorderStroke(1.dp, Color(0xFF27272A)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = if (language == "bn") "জরুরি রোগী ভাইটাল সাইন মনিটর" else "Emergency Vital Signs Monitor",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            // Patient display Screen - Tech Style
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Black, RoundedCornerShape(12.dp))
                    .border(2.dp, if (isDangerMode) Color(0xFFEF4444) else Color(0xFF10B981), RoundedCornerShape(12.dp))
                    .padding(14.dp)
            ) {
                // Header of monitor
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isDangerMode) "🚨 PATIENT DANGER ALERT" else "🟢 MONITOR ACTIVE: OK",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isDangerMode) Color(0xFFF87171) else Color(0xFF34D399)
                    )
                    Text(text = "ECG: REAL-TIME", fontSize = 9.sp, color = Color.DarkGray)
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                // Real-time grid of vitals
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    // Heart Rate (BPM)
                    Card(
                        modifier = Modifier.weight(1f),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF111111))
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(text = "HR (BPM)", fontSize = 9.sp, color = Color.Gray)
                            Text(
                                text = pulseRate.toString(),
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isDangerMode) Color(0xFFEF4444) else Color(0xFF10B981)
                            )
                        }
                    }
                    
                    // Temp
                    Card(
                        modifier = Modifier.weight(1f),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF111111))
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(text = "TEMP", fontSize = 9.sp, color = Color.Gray)
                            Text(
                                text = temperature,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isDangerMode) Color(0xFFEF4444) else Color.White
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(6.dp))
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    // BP
                    Card(
                        modifier = Modifier.weight(1f),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF111111))
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(text = "BP (Sys/Dia)", fontSize = 9.sp, color = Color.Gray)
                            Text(
                                text = bloodPressure,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isDangerMode) Color(0xFFEF4444) else Color.White
                            )
                        }
                    }
                    
                    // Oxygen Saturation SpO2
                    Card(
                        modifier = Modifier.weight(1f),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF111111))
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(text = "SpO2", fontSize = 9.sp, color = Color.Gray)
                            Text(
                                text = spo2,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isDangerMode) Color(0xFFEF4444) else Color(0xFF34D399)
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(14.dp))
            
            // Alarm activation button
            Button(
                onClick = { isDangerMode = !isDangerMode },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isDangerMode) Color(0xFF10B981) else Color(0xFFEF4444)
                ),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth().height(40.dp)
            ) {
                Text(
                    text = if (isDangerMode) {
                        if (language == "bn") "রিসেট করুন (স্বাভাবিক ভাইটাল)" else "Reset to Normal Vitals"
                    } else {
                        if (language == "bn") "বিপদ পরিস্থিতি ট্রিগার করুন (হিটস্ট্রোক/হাইপক্সিয়া)" else "Trigger Danger Simulation (Heatstroke/Hypoxia)"
                    },
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF1E1B1B), RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Text(
                    text = clinicalGuideline,
                    fontSize = 11.sp,
                    color = Color.LightGray,
                    lineHeight = 16.sp
                )
            }
        }
    }
}


