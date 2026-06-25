package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ConnectWithoutContact
import androidx.compose.material.icons.filled.FindInPage
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.GroupAdd
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.model.BlogArticle
import com.example.data.model.UserRole
import com.example.ui.theme.BrightGold
import com.example.ui.theme.DeepGold
import com.example.ui.theme.NearBlackText
import com.example.ui.theme.RichGold
import com.example.ui.theme.SecondaryText
import com.example.ui.theme.SoftGold
import com.example.ui.viewmodels.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onQuickActionClick: (String) -> Unit,
    onReadArticleClick: (BlogArticle) -> Unit
) {
    val userRole by viewModel.currentUserRole.collectAsState()
    val featuredArticle by viewModel.featuredArticle.collectAsState()
    val notifications by viewModel.notifications.collectAsState()
    val scrollState = rememberScrollState()

    var showNotificationDialog by remember { mutableStateOf(false) }

    val goldGradient = Brush.linearGradient(
        colors = listOf(BrightGold, RichGold, DeepGold)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xD9FFFFFF), // frosted glass look
                    titleContentColor = NearBlackText
                ),
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Canvas(modifier = Modifier.size(24.dp)) {
                            // Mini molecular gold logo
                            drawCircle(color = RichGold, radius = 11f)
                            drawCircle(color = BrightGold, radius = 6f, center = Offset(size.width, 0f))
                            drawCircle(color = DeepGold, radius = 6f, center = Offset(0f, size.height))
                            drawLine(color = RichGold, start = Offset(6f, size.height - 6f), end = Offset(size.width - 6f, 6f), strokeWidth = 3f)
                        }
                        Text(
                            text = "MedHealthZone",
                            style = androidx.compose.ui.text.TextStyle(
                                brush = goldGradient,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = (-0.02).sp
                            )
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { showNotificationDialog = true },
                        modifier = Modifier.testTag("notification_button")
                    ) {
                        BadgedBox(
                            badge = {
                                if (notifications.isNotEmpty()) {
                                    Badge(
                                        containerColor = RichGold,
                                        contentColor = Color.White
                                    ) {
                                        Text(text = notifications.size.toString())
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Notifications,
                                contentDescription = "Notifications",
                                tint = DeepGold
                            )
                        }
                    }
                },
                modifier = Modifier.border(0.5.dp, Color(0x33FFD700))
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
        ) {
            // Luminous backdrop gradient glows
            Canvas(modifier = Modifier
                .fillMaxSize()
                .blur(80.dp)) {
                drawCircle(
                    color = RichGold.copy(alpha = 0.08f),
                    radius = size.width / 2.5f,
                    center = Offset(size.width * 0.8f, size.height * 0.2f)
                )
                drawCircle(
                    color = BrightGold.copy(alpha = 0.07f),
                    radius = size.width / 2f,
                    center = Offset(size.width * 0.15f, size.height * 0.8f)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // 1. Shimmering Gold Hero Card
                WelcomeCard(userRole = userRole, onSearchClick = { onQuickActionClick("trials") })

                // 2. Clearable In-App Notifications Banner
                if (notifications.isNotEmpty()) {
                    NotificationBanner(
                        message = "Latest alert: ${notifications.first()}",
                        onDismiss = { viewModel.clearNotification(0) }
                    )
                }

                // 3. Quick Action Bento Grid based on user role
                QuickActionsBento(
                    role = userRole ?: UserRole.PARTICIPANT,
                    onActionClick = onQuickActionClick
                )

                // 4. Featured blog post card
                featuredArticle?.let { article ->
                    FeaturedPostSection(
                        article = article,
                        onReadMoreClick = { onReadArticleClick(article) }
                    )
                }
            }
        }
    }

    // Notifications Dialog modal (glass styled)
    if (showNotificationDialog) {
        NotificationCenterDialog(
            notifications = notifications,
            onDismissNotification = { viewModel.clearNotification(it) },
            onClose = { showNotificationDialog = false }
        )
    }
}

@Composable
fun WelcomeCard(userRole: UserRole?, onSearchClick: () -> Unit) {
    val goldGradient = Brush.linearGradient(
        colors = listOf(BrightGold, RichGold, SoftGold, DeepGold)
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("welcome_card")
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(24.dp),
                clip = false,
                ambientColor = Color(0x22D4AF37),
                spotColor = Color(0x22D4AF37)
            ),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0x66FFFFFF) // Luminous Glass 40% Opacity
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x4DFFD700))
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Good Morning,",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = NearBlackText
                    )
                }
                
                // User role badge in gold pill
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50.dp))
                        .background(goldGradient)
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = userRole?.displayName ?: "Clinical Guest",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        letterSpacing = 0.5.sp
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = when (userRole) {
                        UserRole.PARTICIPANT -> "Your journey towards advancing medical science starts here. Access clinical trials, resources, and connect with study sites."
                        UserRole.RESEARCH_SITE -> "Manage local site operations, participant recruiting goals, and sponsor study protocols securely."
                        UserRole.SPONSOR_CRO -> "Track study design flows, site metrics, patient retention quotas, and direct recruitment programs."
                        UserRole.RESEARCH_DOCTOR -> "Discover latest disease registries, join physician networks, or start a remote research site location."
                        else -> "Sign in or select a role to discover specialized portals, metrics, and resources."
                    },
                    fontSize = 14.sp,
                    color = SecondaryText,
                    lineHeight = 20.sp
                )
            }

            if (userRole == UserRole.PARTICIPANT || userRole == null) {
                Button(
                    onClick = onSearchClick,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    contentPadding = PaddingValues(0.dp),
                    shape = RoundedCornerShape(50.dp),
                    modifier = Modifier
                        .testTag("welcome_search_button")
                        .height(44.dp)
                        .width(160.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(goldGradient)
                            .clip(RoundedCornerShape(50.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = "Find a Trial", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 13.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NotificationBanner(message: String, onDismiss: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0x40FFFFFF)) // glass look
            .border(1.dp, Color(0x33FFD700), RoundedCornerShape(16.dp))
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(RichGold)
            )
            Text(
                text = message,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = NearBlackText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "Dismiss Notification",
            tint = DeepGold,
            modifier = Modifier
                .size(18.dp)
                .clickable { onDismiss() }
        )
    }
}

@Composable
fun QuickActionsBento(role: UserRole, onActionClick: (String) -> Unit) {
    val goldGradient = Brush.linearGradient(
        colors = listOf(BrightGold, RichGold, DeepGold)
    )

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = "Quick Actions",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = DeepGold,
            letterSpacing = (-0.02).sp
        )

        val actions = when (role) {
            UserRole.PARTICIPANT -> listOf(
                BentoAction("Find a Trial", "science", "trials"),
                BentoAction("Learn About Trials", "library_books", "resources"),
                BentoAction("Connect to Site", "connect_without_contact", "contact")
            )
            UserRole.RESEARCH_SITE -> listOf(
                BentoAction("Recruit Participants", "group_add", "site_portal"),
                BentoAction("Community Outreach", "campaign", "site_portal"),
                BentoAction("Get Studies", "find_in_page", "site_portal")
            )
            UserRole.SPONSOR_CRO -> listOf(
                BentoAction("Participant Recruitment", "group", "sponsor_portal"),
                BentoAction("Trial Marketing", "campaign", "sponsor_portal"),
                BentoAction("Site Match", "location_city", "sponsor_portal")
            )
            UserRole.RESEARCH_DOCTOR -> listOf(
                BentoAction("Learn About Research", "library_books", "doctors_portal"),
                BentoAction("Join Network", "stethoscope", "doctors_portal"),
                BentoAction("Start Research Site", "local_hospital", "doctors_portal")
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            actions.forEach { action ->
                Row(
                    modifier = Modifier
                        .testTag("action_${action.label.lowercase().replace(" ", "_")}")
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0x59FFFFFF)) // Glass card
                        .border(1.dp, Color(0x3DFFD700), RoundedCornerShape(20.dp))
                        .clickable { onActionClick(action.targetId) }
                        .padding(18.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Gold gradient icon
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(Color(0xFFFFFDF5), Color(0x1AD4AF37))
                                    )
                                )
                                .border(1.dp, RichGold.copy(alpha = 0.4f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = getActionIcon(action.iconName),
                                contentDescription = null,
                                tint = DeepGold,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Text(
                            text = action.label,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = NearBlackText
                        )
                    }

                    // Background faint symbol decoration inside bento item
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = getActionIcon(action.iconName),
                            contentDescription = null,
                            tint = DeepGold.copy(alpha = 0.05f),
                            modifier = Modifier.size(48.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FeaturedPostSection(article: BlogArticle, onReadMoreClick: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = "Featured Resource",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = DeepGold,
            letterSpacing = (-0.02).sp
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("featured_article_card")
                .clickable { onReadMoreClick() }
                .shadow(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(24.dp),
                    clip = false,
                    ambientColor = Color(0x11D4AF37),
                    spotColor = Color(0x11D4AF37)
                ),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0x59FFFFFF) // Glass Card
            ),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x3DFFD700))
        ) {
            Column {
                // Vector Custom laboratory illustration with Gold Frame
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(RichGold.copy(alpha = 0.85f), DeepGold.copy(alpha = 0.95f))
                            )
                        )
                        .border(1.dp, BrightGold, RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val stroke = 3.dp.toPx()
                        val labLineColor = Color.White
                        
                        // Laboratory beakers schematic drawing
                        drawLine(color = labLineColor.copy(alpha = 0.3f), start = Offset(size.width * 0.3f, size.height * 0.8f), end = Offset(size.width * 0.7f, size.height * 0.8f), strokeWidth = stroke)
                        
                        // Beaker 1
                        drawRoundRect(
                            color = labLineColor.copy(alpha = 0.6f),
                            topLeft = Offset(size.width * 0.32f, size.height * 0.45f),
                            size = androidx.compose.ui.geometry.Size(60f, 100f),
                            cornerRadius = androidx.compose.ui.geometry.CornerRadius(10f, 10f),
                            style = androidx.compose.ui.graphics.drawscope.Stroke(width = stroke)
                        )
                        // Drop falling
                        drawCircle(
                            color = BrightGold,
                            radius = 6f,
                            center = Offset(size.width * 0.37f, size.height * 0.32f)
                        )

                        // Beaker 2
                        drawRoundRect(
                            color = labLineColor.copy(alpha = 0.6f),
                            topLeft = Offset(size.width * 0.48f, size.height * 0.45f),
                            size = androidx.compose.ui.geometry.Size(60f, 100f),
                            cornerRadius = androidx.compose.ui.geometry.CornerRadius(10f, 10f),
                            style = androidx.compose.ui.graphics.drawscope.Stroke(width = stroke)
                        )
                        // Liquid level
                        drawLine(
                            color = BrightGold,
                            start = Offset(size.width * 0.49f, size.height * 0.68f),
                            end = Offset(size.width * 0.54f, size.height * 0.68f),
                            strokeWidth = stroke
                        )
                    }
                }

                // Metadata and info
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(Color(0x1AD4AF37))
                                    .border(1.dp, RichGold.copy(alpha = 0.3f), RoundedCornerShape(6.dp))
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "Blog",
                                    fontSize = 11.sp,
                                    color = DeepGold,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = article.readingTime,
                                fontSize = 13.sp,
                                color = SecondaryText,
                                modifier = Modifier.align(Alignment.CenterVertically)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = article.title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = NearBlackText,
                        letterSpacing = (-0.02).sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Discover how new technologies and participant-centric approaches are revolutionizing the way clinical trials are conducted globally.",
                        fontSize = 13.sp,
                        color = SecondaryText,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onReadMoreClick() }
                            .padding(4.dp)
                    ) {
                        Text(
                            text = "Read Article",
                            color = DeepGold,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = DeepGold,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun NotificationCenterDialog(
    notifications: List<String>,
    onDismissNotification: (Int) -> Unit,
    onClose: () -> Unit
) {
    Dialog(onDismissRequest = onClose) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xF2FFFFFF) // frosted glass feel
            ),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x4DFFD700))
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Notifications",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = NearBlackText
                    )
                    IconButton(onClick = onClose) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = DeepGold
                        )
                    }
                }

                if (notifications.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "All caught up! No new notifications.",
                            fontSize = 14.sp,
                            color = SecondaryText,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        notifications.forEachIndexed { index, notification ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0x0DD4AF37))
                                    .border(0.5.dp, Color(0x1AD4AF37), RoundedCornerShape(12.dp))
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = notification,
                                    fontSize = 13.sp,
                                    color = NearBlackText,
                                    modifier = Modifier.weight(1f)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                IconButton(
                                    onClick = { onDismissNotification(index) },
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Dismiss",
                                        tint = DeepGold,
                                        modifier = Modifier.size(16.dp)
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

data class BentoAction(
    val label: String,
    val iconName: String,
    val targetId: String
)

@Composable
fun getActionIcon(name: String): ImageVector {
    return when (name) {
        "science" -> Icons.Default.Science
        "library_books" -> Icons.Default.LibraryBooks
        "connect_without_contact" -> Icons.Default.ConnectWithoutContact
        "group_add" -> Icons.Default.GroupAdd
        "campaign" -> Icons.Default.Campaign
        "find_in_page" -> Icons.Default.FindInPage
        "group" -> Icons.Default.Group
        "location_city" -> Icons.Default.LocationCity
        "stethoscope" -> Icons.Default.MedicalServices
        "local_hospital" -> Icons.Default.LocalHospital
        else -> Icons.Default.Home
    }
}
