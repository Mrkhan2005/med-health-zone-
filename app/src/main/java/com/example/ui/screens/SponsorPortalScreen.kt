package com.example.ui.screens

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
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.AutoGraph
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BrightGold
import com.example.ui.theme.DeepGold
import com.example.ui.theme.NearBlackText
import com.example.ui.theme.RichGold
import com.example.ui.theme.SecondaryText
import com.example.ui.theme.SoftGold
import com.example.ui.viewmodels.PortalViewModel

@Composable
fun SponsorPortalScreen(
    viewModel: PortalViewModel
) {
    val scrollState = rememberScrollState()
    val recruitmentConsultationSent by viewModel.recruitmentConsultationSent.collectAsState()

    val goldGradient = Brush.linearGradient(
        colors = listOf(BrightGold, RichGold, DeepGold)
    )

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 24.dp, vertical = 20.dp)
            ) {
                Text(
                    text = "Sponsor Portal",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = NearBlackText,
                    letterSpacing = (-0.02).sp
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(innerPadding)
        ) {
            // Luminous backdrop
            Canvas(modifier = Modifier
                .fillMaxSize()
                .blur(80.dp)) {
                drawCircle(
                    color = RichGold.copy(alpha = 0.08f),
                    radius = size.width / 2.2f,
                    center = Offset(size.width * 0.2f, size.height * 0.3f)
                )
                drawCircle(
                    color = BrightGold.copy(alpha = 0.08f),
                    radius = size.width / 1.8f,
                    center = Offset(size.width * 0.85f, size.height * 0.8f)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // 1. Participant Recruitment Funnel Card (Frosted Glass)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = 6.dp,
                            shape = RoundedCornerShape(24.dp),
                            clip = false,
                            ambientColor = Color(0x0DD4AF37),
                            spotColor = Color(0x0DD4AF37)
                        ),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0x59FFFFFF)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFD700))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(Color(0x1AD4AF37)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Analytics,
                                        contentDescription = null,
                                        tint = DeepGold,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Text(
                                    text = "Recruitment Funnel",
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NearBlackText
                                )
                            }

                            Icon(
                                imageVector = Icons.Default.Language,
                                contentDescription = "Multi-site coverage",
                                tint = DeepGold,
                                modifier = Modifier.size(20.dp)
                             )
                        }

                        Text(
                            text = "Cross-trial cumulative metrics aggregated across all active sites, showing screening conversion and patient retention.",
                            fontSize = 13.sp,
                            color = SecondaryText,
                            lineHeight = 18.sp
                        )

                        // Funnel representation with custom progress bars
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            FunnelProgressRow(stage = "1. Identified Cohorts", count = "12,480 patients", percentage = 1.0f, color = DeepGold)
                            FunnelProgressRow(stage = "2. AI Qualified Matches", count = "3,412 patients", percentage = 0.7f, color = DeepGold)
                            FunnelProgressRow(stage = "3. Site Screened", count = "1,142 patients", percentage = 0.45f, color = DeepGold.copy(alpha = 0.6f))
                            FunnelProgressRow(stage = "4. Active Enrollment", count = "482 randomized", percentage = 0.25f, color = DeepGold.copy(alpha = 0.4f))
                        }
                    }
                }

                // 2. Clinical Trial Marketing & Outreach ROI (Frosted Glass)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = 6.dp,
                            shape = RoundedCornerShape(24.dp),
                            clip = false,
                            ambientColor = Color(0x0DD4AF37),
                            spotColor = Color(0x0DD4AF37)
                        ),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0x59FFFFFF)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFD700))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(Color(0x1AD4AF37)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoGraph,
                                    contentDescription = null,
                                    tint = DeepGold,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Text(
                                text = "Campaign Marketing ROI",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = NearBlackText
                            )
                        }

                        Text(
                            text = "Our high-precision marketing protocols target relevant therapeutic registries, decreasing patient acquisition costs by up to 34% compared to traditional site recruitment agencies.",
                            fontSize = 13.sp,
                            color = SecondaryText,
                            lineHeight = 18.sp
                        )

                        // Simple analytical metrics inside bento-style glass panels
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(Color(0x1AD4AF37))
                                    .border(0.5.dp, RichGold.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
                                    .padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text("Cost Per Patient", fontSize = 11.sp, color = SecondaryText, fontWeight = FontWeight.Bold)
                                Text("${'$'}142.00", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DeepGold)
                            }

                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(Color(0x1AD4AF37))
                                    .border(0.5.dp, RichGold.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
                                    .padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text("Retention Rate", fontSize = 11.sp, color = SecondaryText, fontWeight = FontWeight.Bold)
                                Text("94.2%", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DeepGold)
                            }
                        }
                    }
                }

                // 3. Site Match / Feasibility Mapper
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = 6.dp,
                            shape = RoundedCornerShape(24.dp),
                            clip = false,
                            ambientColor = Color(0x0DD4AF37),
                            spotColor = Color(0x0DD4AF37)
                        ),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0x59FFFFFF)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFD700))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(Color(0x1AD4AF37)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Map,
                                        contentDescription = null,
                                        tint = DeepGold,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Text(
                                    text = "Feasibility Mapper",
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NearBlackText
                                )
                            }

                            Icon(
                                imageVector = Icons.Default.FilterAlt,
                                contentDescription = "Filters Active",
                                tint = DeepGold,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Text(
                            text = "MedHealthZone automatically identifies and pre-qualifies research sites containing patient demographics matching your exact inclusion/exclusion eligibility criteria.",
                            fontSize = 13.sp,
                            color = SecondaryText,
                            lineHeight = 18.sp
                        )

                        // Graphical Simulation Map representation (Elegant dark space background with gold/violet clusters)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(140.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Brush.linearGradient(colors = listOf(Color(0xFF0F0E0B), Color(0xFF1F1A12)))),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                val center = Offset(size.width / 2, size.height / 2)
                                drawCircle(color = Color(0xDDF5C842).copy(alpha = 0.1f), radius = 100f, center = center)
                                drawCircle(color = Color(0xFFFFD700).copy(alpha = 0.08f), radius = 180f, center = center)

                                drawCircle(color = Color(0xFFFFD700), radius = 12f, center = center) // Central hub
                                drawCircle(color = Color(0xFFF5C842), radius = 8f, center = Offset(center.x - 120f, center.y - 40f))
                                drawCircle(color = Color(0xFFFFF8DC), radius = 8f, center = Offset(center.x + 140f, center.y + 30f))
                                drawCircle(color = Color(0xFFD4AF37), radius = 8f, center = Offset(center.x - 30f, center.y + 50f))

                                // Connecting golden lines
                                drawLine(color = Color(0x80FFD700), start = center, end = Offset(center.x - 120f, center.y - 40f), strokeWidth = 1.5f)
                                drawLine(color = Color(0x80FFD700), start = center, end = Offset(center.x + 140f, center.y + 30f), strokeWidth = 1.5f)
                                drawLine(color = Color(0x80FFD700), start = center, end = Offset(center.x - 30f, center.y + 50f), strokeWidth = 1.5f)
                            }
                            Text(
                                text = "Site Feasibility Matching active across 4 regional clusters.",
                                fontSize = 10.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .padding(8.dp)
                            )
                        }

                        // Matching sites summaries
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Matched Sites Identified", fontSize = 13.sp, color = SecondaryText)
                                Text("18 Qualified Sites", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DeepGold)
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Sponsor Protocol Ready", fontSize = 13.sp, color = SecondaryText)
                                Text("98% Feasibility Match", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DeepGold)
                            }
                        }
                    }
                }

                // 4. Request Feasibility Consultation CTA (Frosted Glass)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = 6.dp,
                            shape = RoundedCornerShape(24.dp),
                            clip = false,
                            ambientColor = Color(0x0DD4AF37),
                            spotColor = Color(0x0DD4AF37)
                        ),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0x59FFFFFF)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFD700))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(Color(0x1AD4AF37)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Business,
                                    contentDescription = null,
                                    tint = DeepGold,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Text(
                                text = "Feasibility Consultation",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = NearBlackText
                            )
                        }

                        Text(
                            text = "Interested in optimizing patient recruitment funnel for your clinical study protocol? Request an exhaustive feasibility consultation with our lead analytical directors.",
                            fontSize = 13.sp,
                            color = SecondaryText,
                            lineHeight = 18.sp
                        )

                        val isRequested = recruitmentConsultationSent.contains("sponsor_portal_consult")
                        Button(
                            onClick = { viewModel.requestConsultation("sponsor_portal_consult") },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                            contentPadding = PaddingValues(0.dp),
                            shape = RoundedCornerShape(50.dp),
                            modifier = Modifier
                                .testTag("request_sponsor_consult_button")
                                .fillMaxWidth()
                                .height(46.dp)
                        ) {
                            val btnBg = if (isRequested) Brush.linearGradient(
                                colors = listOf(Color(0xFF10B981), Color(0xFF059669))
                            ) else goldGradient

                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(btnBg)
                                    .clip(RoundedCornerShape(50.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(imageVector = if (isRequested) Icons.Default.DoneAll else Icons.Default.Send, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = if (isRequested) "Request Received!" else "Request Feasibility Study",
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        fontSize = 13.sp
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

@Composable
fun FunnelProgressRow(stage: String, count: String, percentage: Float, color: Color) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = stage, fontSize = 12.sp, color = NearBlackText, fontWeight = FontWeight.Medium)
            Text(text = count, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = DeepGold)
        }
        // Funnel graphic progress bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(Color(0xFFEBEBEB))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(percentage)
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(color)
            )
        }
    }
}
