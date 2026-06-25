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
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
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
fun SitePortalScreen(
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
                    text = "Site Portal",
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
            // Luminous backdrop glowing orbs
            Canvas(modifier = Modifier
                .fillMaxSize()
                .blur(80.dp)) {
                drawCircle(
                    color = RichGold.copy(alpha = 0.08f),
                    radius = size.width / 2f,
                    center = Offset(size.width * 0.85f, size.height * 0.35f)
                )
                drawCircle(
                    color = BrightGold.copy(alpha = 0.07f),
                    radius = size.width / 2.5f,
                    center = Offset(size.width * 0.15f, size.height * 0.75f)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // 1. KPI Stats Summary Bento Row (Glassmorphic Cards)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Active studies card
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .shadow(
                                elevation = 4.dp,
                                shape = RoundedCornerShape(20.dp),
                                clip = false,
                                ambientColor = Color(0x0DD4AF37),
                                spotColor = Color(0x0DD4AF37)
                            ),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0x59FFFFFF)),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFD700))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(Color(0x1AD4AF37)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Assignment,
                                    contentDescription = null,
                                    tint = DeepGold,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Text(
                                text = "8 Protocols",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = NearBlackText
                            )
                            Text(
                                text = "Active Phase I-IV investigations in clinical cardiology, diabetes, oncology.",
                                fontSize = 11.sp,
                                color = SecondaryText,
                                lineHeight = 15.sp
                            )
                        }
                    }

                    // Recruitment KPI Card
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .shadow(
                                elevation = 4.dp,
                                shape = RoundedCornerShape(20.dp),
                                clip = false,
                                ambientColor = Color(0x0DD4AF37),
                                spotColor = Color(0x0DD4AF37)
                            ),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0x59FFFFFF)),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFD700))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(Color(0x1AD4AF37)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Timeline,
                                    contentDescription = null,
                                    tint = DeepGold,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Text(
                                text = "Recruitment",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = NearBlackText
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text("• Screened: 142", fontSize = 11.sp, color = SecondaryText)
                                Text("• Enrolled: 72", fontSize = 11.sp, color = DeepGold, fontWeight = FontWeight.Bold)
                                Text("• Target: 100", fontSize = 11.sp, color = SecondaryText)
                            }
                        }
                    }
                }

                // 2. Active Outreach Campaigns (Glass card)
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
                                    imageVector = Icons.Default.Campaign,
                                    contentDescription = null,
                                    tint = DeepGold,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Text(
                                text = "Outreach Campaigns",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = NearBlackText
                            )
                        }

                        Text(
                            text = "MedHealthZone manages localized advertising (Google Ads, Facebook, patient advocacy channels) to feed pre-qualified participants directly to your coordinators.",
                            fontSize = 13.sp,
                            color = SecondaryText,
                            lineHeight = 18.sp
                        )

                        // Progress simulation bars
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            CampaignProgressRow(label = "Google Ads (Oncology Segment)", current = 48, target = 60, color = DeepGold)
                            CampaignProgressRow(label = "Social Outreach (Neurology Segment)", current = 24, target = 40, color = DeepGold.copy(alpha = 0.6f))
                        }
                    }
                }

                // 3. Protocol Library (quick links to study protocols)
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
                                    imageVector = Icons.Default.Assignment,
                                    contentDescription = null,
                                    tint = DeepGold,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Text(
                                text = "Protocol Documents",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = NearBlackText
                            )
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            ProtocolItemRow(title = "MHZ-204-HF: Heart Failure Phase III Protocol.pdf", size = "2.4 MB")
                            ProtocolItemRow(title = "MHZ-T1D-AUTO: Diabetes Immunotherapy Protocol.pdf", size = "1.8 MB")
                        }
                    }
                }

                // 4. Physician Network & Investigator Training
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
                                    imageVector = Icons.Default.School,
                                    contentDescription = null,
                                    tint = DeepGold,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Text(
                                text = "Staff & Network Hub",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = NearBlackText
                            )
                        }

                        Text(
                            text = "Access GCP (Good Clinical Practice) certificates, investigator curriculum training, and local specialty physician registries to increase referral channels.",
                            fontSize = 13.sp,
                            color = SecondaryText,
                            lineHeight = 18.sp
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0x1AD4AF37))
                                    .padding(12.dp)
                            ) {
                                Icon(Icons.Default.Groups, contentDescription = null, tint = DeepGold, modifier = Modifier.size(18.dp))
                                Text("18 Doctors Linked", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = DeepGold)
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0x1AD4AF37))
                                    .padding(12.dp)
                            ) {
                                Icon(Icons.Default.DoneAll, contentDescription = null, tint = DeepGold, modifier = Modifier.size(18.dp))
                                Text("GCP Certificate", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = DeepGold)
                            }
                        }

                        val isRequested = recruitmentConsultationSent.contains("site_portal_consult")
                        Button(
                            onClick = { viewModel.requestConsultation("site_portal_consult") },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                            contentPadding = PaddingValues(0.dp),
                            shape = RoundedCornerShape(50.dp),
                            modifier = Modifier
                                .testTag("request_site_consult_button")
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
                                        text = if (isRequested) "Consultation Requested!" else "Request Optimization Support",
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
fun CampaignProgressRow(label: String, current: Int, target: Int, color: Color) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = label, fontSize = 12.sp, color = NearBlackText, fontWeight = FontWeight.Medium)
            Text(text = "$current / $target Enrolled", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = DeepGold)
        }
        // Custom elegant progress track
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(Color(0xFFEBEBEB))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(current.toFloat() / target.toFloat())
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(color)
            )
        }
    }
}

@Composable
fun ProtocolItemRow(title: String, size: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0x40FFFFFF)) // glass row
            .border(1.dp, Color(0x26FFD700), RoundedCornerShape(16.dp))
            .padding(14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = Icons.Default.Assignment,
                contentDescription = null,
                tint = DeepGold,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = title,
                fontSize = 13.sp,
                color = NearBlackText,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
            )
        }
        IconButton(onClick = {}) {
            Icon(imageVector = Icons.Default.Share, contentDescription = "Download File", tint = DeepGold, modifier = Modifier.size(18.dp))
        }
    }
}
