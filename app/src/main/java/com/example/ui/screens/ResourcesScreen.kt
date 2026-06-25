package com.example.ui.screens

import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.model.BlogArticle
import com.example.ui.theme.BrightGold
import com.example.ui.theme.DeepGold
import com.example.ui.theme.NearBlackText
import com.example.ui.theme.RichGold
import com.example.ui.theme.SecondaryText
import com.example.ui.theme.SoftGold
import com.example.ui.viewmodels.ResourcesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResourcesScreen(
    viewModel: ResourcesViewModel
) {
    val articles by viewModel.articles.collectAsState()
    val advisorQuery by viewModel.advisorQuery.collectAsState()
    val advisorResponse by viewModel.advisorResponse.collectAsState()
    val isLoadingAdvisor by viewModel.isLoadingAdvisor.collectAsState()

    var activeTab by remember { mutableStateOf(0) } // 0 = Articles, 1 = AI Advisor
    var selectedArticleForDetail by remember { mutableStateOf<BlogArticle?>(null) }

    val context = LocalContext.current

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
            ) {
                // Screen Title
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 20.dp)
                ) {
                    Text(
                        text = "Resources & Clinical AI",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = NearBlackText,
                        letterSpacing = (-0.02).sp
                    )
                }

                // Tabs: Articles vs AI Advisor with Gold Indicators
                TabRow(
                    selectedTabIndex = activeTab,
                    containerColor = Color.White,
                    contentColor = NearBlackText,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[activeTab]),
                            color = RichGold
                        )
                    },
                    modifier = Modifier.border(0.5.dp, Color(0x1AFFD700))
                ) {
                    Tab(
                        selected = activeTab == 0,
                        onClick = { activeTab = 0 },
                        modifier = Modifier.testTag("tab_articles")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.MenuBook,
                                contentDescription = null,
                                tint = if (activeTab == 0) DeepGold else SecondaryText,
                                modifier = Modifier.sizeModifier(activeTab == 0)
                            )
                            Text(
                                text = "Science Articles",
                                fontSize = 14.sp,
                                fontWeight = if (activeTab == 0) FontWeight.Bold else FontWeight.Medium,
                                color = if (activeTab == 0) DeepGold else SecondaryText
                            )
                        }
                    }
                    Tab(
                        selected = activeTab == 1,
                        onClick = { activeTab = 1 },
                        modifier = Modifier.testTag("tab_ai_advisor")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = if (activeTab == 1) DeepGold else SecondaryText,
                                modifier = Modifier.sizeModifier(activeTab == 1)
                            )
                            Text(
                                text = "AI Advisor",
                                fontSize = 14.sp,
                                fontWeight = if (activeTab == 1) FontWeight.Bold else FontWeight.Medium,
                                color = if (activeTab == 1) DeepGold else SecondaryText
                            )
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(innerPadding)
        ) {
            // Luminous backdrop glowing circles
            Canvas(modifier = Modifier
                .fillMaxSize()
                .blur(80.dp)) {
                drawCircle(
                    color = RichGold.copy(alpha = 0.08f),
                    radius = size.width / 2.5f,
                    center = Offset(size.width * 0.8f, size.height * 0.3f)
                )
                drawCircle(
                    color = BrightGold.copy(alpha = 0.07f),
                    radius = size.width / 2f,
                    center = Offset(size.width * 0.15f, size.height * 0.8f)
                )
            }

            if (activeTab == 0) {
                // Articles List Display
                if (articles.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = RichGold)
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item { Spacer(modifier = Modifier.height(12.dp)) }
                        items(articles, key = { it.id }) { article ->
                            ArticleListItemCard(
                                article = article,
                                onClick = { selectedArticleForDetail = article }
                            )
                        }
                        item { Spacer(modifier = Modifier.height(24.dp)) }
                    }
                }
            } else {
                // Gemini AI Clinical Advisor Panel
                AiAdvisorPanel(
                    query = advisorQuery,
                    response = advisorResponse,
                    isLoading = isLoadingAdvisor,
                    onQueryChange = { viewModel.onQueryChange(it) },
                    onSubmit = { viewModel.submitAdvisorQuery() },
                    onClear = { viewModel.clearAdvisor() }
                )
            }
        }
    }

    // Article detail dialog
    selectedArticleForDetail?.let { article ->
        ArticleDetailDialog(
            article = article,
            onShareClick = {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_SUBJECT, article.title)
                    putExtra(Intent.EXTRA_TEXT, "${article.title}\nBy ${article.author}\n\nRead on MedHealthZone app.")
                }
                context.startActivity(Intent.createChooser(shareIntent, "Share Article"))
            },
            onClose = { selectedArticleForDetail = null }
        )
    }
}

@Composable
fun ArticleListItemCard(
    article: BlogArticle,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .testTag("article_card_${article.id}")
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(20.dp),
                clip = false,
                ambientColor = Color(0x0DD4AF37),
                spotColor = Color(0x0DD4AF37)
            )
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0x59FFFFFF) // Glass frosted look
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFD700))
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Meta Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${article.date} • ${article.author}",
                    fontSize = 13.sp,
                    color = SecondaryText
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color(0x1AD4AF37))
                        .border(0.5.dp, Color(0x3DFFD700), RoundedCornerShape(6.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = article.readingTime,
                        fontSize = 11.sp,
                        color = DeepGold,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Title
            Text(
                text = article.title,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = NearBlackText,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                letterSpacing = (-0.01).sp
            )

            // Content snippet
            Text(
                text = article.content,
                fontSize = 13.sp,
                color = SecondaryText,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 18.sp
            )
        }
    }
}

@Composable
fun AiAdvisorPanel(
    query: String,
    response: String,
    isLoading: Boolean,
    onQueryChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onClear: () -> Unit
) {
    val goldGradient = Brush.linearGradient(
        colors = listOf(BrightGold, RichGold, DeepGold)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // AI Introduction banner
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0x59FFFFFF)),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x3DFFD700))
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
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
                        imageVector = Icons.Default.Psychology,
                        contentDescription = null,
                        tint = DeepGold,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Clinical AI Advisor",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = NearBlackText
                    )
                    Text(
                        text = "Powered by Gemini 1.5 Pro deep clinical inference model",
                        fontSize = 12.sp,
                        color = SecondaryText
                    )
                }
            }
        }

        // Response Display Glass Box
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0x33FFFFFF))
                .border(1.dp, Color(0x26FFD700), RoundedCornerShape(24.dp))
                .padding(20.dp)
        ) {
            if (response.isEmpty() && !isLoading) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.Psychology,
                        contentDescription = null,
                        tint = DeepGold.copy(alpha = 0.25f),
                        modifier = Modifier.size(56.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Ask the AI Advisor",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = NearBlackText
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Query scientifically accurate details on eligibility criteria, GCP trial regulations, and protocol outlines.",
                        fontSize = 13.sp,
                        color = SecondaryText,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 16.dp),
                        lineHeight = 18.sp
                    )
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    item {
                        Text(
                            text = response,
                            fontSize = 14.sp,
                            color = NearBlackText,
                            lineHeight = 22.sp
                        )
                    }
                }
            }

            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = RichGold
                )
            }
        }

        // Input Field and Send Button
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                placeholder = { Text("e.g. inclusion criteria for Phase 3 trials...") },
                modifier = Modifier
                    .weight(1f)
                    .testTag("ai_advisor_input"),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BrightGold,
                    unfocusedBorderColor = RichGold.copy(alpha = 0.25f),
                    focusedLabelColor = DeepGold,
                    unfocusedLabelColor = Color.Gray,
                    focusedTextColor = NearBlackText,
                    unfocusedTextColor = NearBlackText
                ),
                shape = RoundedCornerShape(16.dp),
                maxLines = 3,
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = onClear) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "Clear Input", tint = DeepGold)
                        }
                    }
                }
            )

            // Circular Gold gradient send icon button
            IconButton(
                onClick = onSubmit,
                enabled = query.isNotEmpty() && !isLoading,
                modifier = Modifier
                    .testTag("ai_advisor_send_button")
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(
                        if (query.isNotEmpty() && !isLoading) goldGradient
                        else Brush.linearGradient(colors = listOf(Color(0xFFE5E5E5), Color(0xFFE5E5E5)))
                    )
            ) {
                Icon(
                    imageVector = Icons.Default.Send,
                    contentDescription = "Send Query",
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun ArticleDetailDialog(
    article: BlogArticle,
    onShareClick: () -> Unit,
    onClose: () -> Unit
) {
    Dialog(onDismissRequest = onClose) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp)
                .testTag("article_detail_dialog")
                .shadow(
                    elevation = 16.dp,
                    shape = RoundedCornerShape(24.dp),
                    clip = false,
                    ambientColor = Color(0x22D4AF37),
                    spotColor = Color(0x22D4AF37)
                ),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xF2FFFFFF) // frosted glass feel
            ),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x4DFFD700))
        ) {
            LazyColumn(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header Action Bar
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${article.date} • ${article.readingTime}",
                            fontSize = 13.sp,
                            color = SecondaryText
                        )
                        Row {
                            IconButton(onClick = onShareClick, modifier = Modifier.testTag("share_article_button")) {
                                Icon(
                                    imageVector = Icons.Default.Share,
                                    contentDescription = "Share",
                                    tint = DeepGold
                                )
                            }
                            IconButton(onClick = onClose) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Close",
                                    tint = DeepGold
                                )
                            }
                        }
                    }
                }

                // Title
                item {
                    Text(
                        text = article.title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = NearBlackText,
                        letterSpacing = (-0.02).sp
                    )
                }

                // Author Row
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color(0x1AD4AF37))
                                .border(1.dp, RichGold.copy(alpha = 0.4f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = article.author.firstOrNull()?.toString() ?: "A",
                                color = DeepGold,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "By ${article.author}",
                            fontSize = 14.sp,
                            color = NearBlackText,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Divider Graphic on Canvas
                item {
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                    ) {
                        drawLine(
                            color = RichGold.copy(alpha = 0.25f),
                            start = Offset(0f, 0f),
                            end = Offset(size.width, 0f),
                            strokeWidth = 2f
                        )
                    }
                }

                // Full Content
                item {
                    Text(
                        text = article.content,
                        fontSize = 14.sp,
                        color = NearBlackText,
                        lineHeight = 22.sp
                    )
                }
            }
        }
    }
}

// Helper modifiers
private fun Modifier.sizeModifier(isActive: Boolean) = if (isActive) this.size(20.dp) else this.size(18.dp)
