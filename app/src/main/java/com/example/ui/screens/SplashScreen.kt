package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Hub
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BrightGold
import com.example.ui.theme.DeepGold
import com.example.ui.theme.NearBlackText
import com.example.ui.theme.RichGold
import com.example.ui.theme.SecondaryText
import com.example.ui.theme.SoftGold
import com.example.ui.viewmodels.SplashOnboardingViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun SplashScreen(
    viewModel: SplashOnboardingViewModel,
    onNavigateToRoleSelection: () -> Unit,
    onNavigateToHome: () -> Unit
) {
    var showSplash by remember { mutableStateOf(true) }
    val onboardingCompleted by viewModel.onboardingCompleted.collectAsState()
    val selectedRole by viewModel.selectedRole.collectAsState()

    // Splash Screen Timer (2.8 seconds)
    LaunchedEffect(Unit) {
        delay(2800)
        showSplash = false
        if (onboardingCompleted) {
            if (selectedRole != null) {
                onNavigateToHome()
            } else {
                onNavigateToRoleSelection()
            }
        }
    }

    if (showSplash) {
        BrandSplash()
    } else {
        OnboardingCarousel(
            onGetStarted = {
                viewModel.completeOnboarding()
                onNavigateToRoleSelection()
            }
        )
    }
}

@Composable
fun BrandSplash() {
    var animStarted by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        animStarted = true
    }

    // Circular pulse transitions
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.3f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing)
        ),
        label = "scale"
    )
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing)
        ),
        label = "alpha"
    )

    // Gold Progress line animation
    val progressWidth by animateFloatAsState(
        targetValue = if (animStarted) 1f else 0f,
        animationSpec = tween(2500, easing = FastOutSlowInEasing),
        label = "progress"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        // Subtle radial gold glow behind logo
        Canvas(modifier = Modifier
            .size(300.dp)
            .blur(60.dp)) {
            drawCircle(
                color = RichGold.copy(alpha = 0.15f),
                radius = size.width / 2,
                center = Offset(size.width / 2, size.height / 2)
            )
        }

        // Pulse Ring
        Canvas(modifier = Modifier.size(240.dp)) {
            drawCircle(
                color = RichGold.copy(alpha = pulseAlpha),
                radius = (size.width / 2.2f) * pulseScale,
                style = Stroke(width = 1.5.dp.toPx())
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Gold shimmer wordmark center
            Text(
                text = "MedHealthZone",
                style = androidx.compose.ui.text.TextStyle(
                    brush = Brush.linearGradient(
                        colors = listOf(BrightGold, RichGold, SoftGold, DeepGold)
                    ),
                    fontSize = 38.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-0.03).sp
                )
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "LIQUID GLASS CLINICAL NETWORK",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.LightGray,
                letterSpacing = 2.5.sp
            )
        }

        // Bottom thin gold progress line
        Box(
            modifier = Modifier
                .fillMaxWidth(0.6f)
                .align(Alignment.BottomCenter)
                .padding(bottom = 60.dp)
                .height(2.dp)
                .background(Color(0xFFF0F0F0), RoundedCornerShape(1.dp))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progressWidth)
                    .height(2.dp)
                    .background(
                        Brush.horizontalGradient(listOf(BrightGold, RichGold)),
                        RoundedCornerShape(1.dp)
                    )
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingCarousel(onGetStarted: () -> Unit) {
    val pagerState = rememberPagerState(pageCount = { 3 })
    val scope = rememberCoroutineScope()

    val goldGradient = Brush.linearGradient(
        colors = listOf(BrightGold, RichGold, DeepGold)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Background shimmering soft radial colors
        Canvas(modifier = Modifier
            .fillMaxSize()
            .blur(90.dp)) {
            drawCircle(
                color = RichGold.copy(alpha = 0.08f),
                radius = size.width / 2f,
                center = Offset(size.width * 0.1f, size.height * 0.2f)
            )
            drawCircle(
                color = BrightGold.copy(alpha = 0.1f),
                radius = size.width / 1.5f,
                center = Offset(size.width * 0.9f, size.height * 0.8f)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Skip button top-right in soft gold
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                if (pagerState.currentPage < 2) {
                    Text(
                        text = "Skip",
                        color = DeepGold,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        modifier = Modifier
                            .testTag("skip_button")
                            .clip(RoundedCornerShape(8.dp))
                            .clickable {
                                scope.launch {
                                    pagerState.animateScrollToPage(2)
                                }
                            }
                            .padding(8.dp)
                    )
                } else {
                    Spacer(modifier = Modifier.height(36.dp))
                }
            }

            // Glassmorphic Carousel pager
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) { pageIndex ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // Large frosted glass card center
                    Card(
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0x59FFFFFF) // Luminous glass (35% opacity)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.5.dp, Color(0x4DFFD700), RoundedCornerShape(28.dp))
                            .padding(horizontal = 8.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 36.dp, horizontal = 24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Outline Vector illustrations inside glass card per slide
                            Box(
                                modifier = Modifier
                                    .size(130.dp)
                                    .clip(CircleShape)
                                    .background(Color(0x1AD4AF37))
                                    .border(1.dp, RichGold.copy(alpha = 0.3f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                when (pageIndex) {
                                    0 -> {
                                        // Slide 1: Person finding trials — gold outlined icon
                                        Icon(
                                            imageVector = Icons.Default.Search,
                                            contentDescription = null,
                                            tint = DeepGold,
                                            modifier = Modifier.size(56.dp)
                                        )
                                    }
                                    1 -> {
                                        // Slide 2: Network/connection — gold nodes illustration
                                        Icon(
                                            imageVector = Icons.Default.Hub,
                                            contentDescription = null,
                                            tint = DeepGold,
                                            modifier = Modifier.size(56.dp)
                                        )
                                    }
                                    2 -> {
                                        // Slide 3: Chart/growth — gold data visual
                                        Icon(
                                            imageVector = Icons.Default.TrendingUp,
                                            contentDescription = null,
                                            tint = DeepGold,
                                            modifier = Modifier.size(56.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(32.dp))

                            Text(
                                text = when (pageIndex) {
                                    0 -> "Discover Active Trials"
                                    1 -> "Unified Medical Hub"
                                    else -> "Pioneering Outcomes"
                                },
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = NearBlackText,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = when (pageIndex) {
                                    0 -> "Access real-time protocol definitions and locate recruiting sites instantly across all clinical phases."
                                    1 -> "Bridge communication gaps between study participants, principal investigators, and sponsor CROs seamlessly."
                                    else -> "Contribute medical datasets to accelerate global breakthroughs utilizing verified, secure on-device analytics."
                                },
                                fontSize = 14.sp,
                                color = SecondaryText,
                                textAlign = TextAlign.Center,
                                lineHeight = 21.sp
                            )
                        }
                    }
                }
            }

            // Bottom bar: Dots and Gradient pill next button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp, horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Gold dot progress indicators
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(3) { idx ->
                        val isSelected = pagerState.currentPage == idx
                        val dotWidth by animateFloatAsState(
                            targetValue = if (isSelected) 24f else 8f,
                            animationSpec = tween(2500, easing = FastOutSlowInEasing)
                        )
                        Box(
                            modifier = Modifier
                                .height(8.dp)
                                .width(dotWidth.dp)
                                .clip(CircleShape)
                                .background(if (isSelected) RichGold else Color(0xFFE5E5E5))
                        )
                    }
                }

                // Next Button in Gold gradient pill
                if (pagerState.currentPage < 2) {
                    Button(
                        onClick = {
                            scope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                        contentPadding = PaddingValues(0.dp),
                        shape = RoundedCornerShape(50.dp),
                        modifier = Modifier
                            .testTag("next_slide_button")
                            .height(48.dp)
                            .width(110.dp)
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
                                Text(
                                    text = "Next",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                } else {
                    Button(
                        onClick = onGetStarted,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                        contentPadding = PaddingValues(0.dp),
                        shape = RoundedCornerShape(50.dp),
                        modifier = Modifier
                            .testTag("get_started_button")
                            .height(48.dp)
                            .width(140.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(goldGradient)
                                .clip(RoundedCornerShape(50.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Get Started",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
