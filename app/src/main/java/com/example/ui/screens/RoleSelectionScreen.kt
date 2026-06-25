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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.UserRole
import com.example.ui.theme.BrightGold
import com.example.ui.theme.DeepGold
import com.example.ui.theme.NearBlackText
import com.example.ui.theme.RichGold
import com.example.ui.theme.SecondaryText
import com.example.ui.viewmodels.SplashOnboardingViewModel

@Composable
fun RoleSelectionScreen(
    viewModel: SplashOnboardingViewModel,
    onNavigateToHome: () -> Unit
) {
    val selectedRole by viewModel.selectedRole.collectAsState()
    val scrollState = rememberScrollState()

    val goldGradient = Brush.linearGradient(
        colors = listOf(BrightGold, RichGold, DeepGold)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Luminous background glow orbs
        Canvas(modifier = Modifier
            .fillMaxSize()
            .blur(80.dp)) {
            drawCircle(
                color = RichGold.copy(alpha = 0.08f),
                radius = size.width / 2f,
                center = Offset(size.width * 0.1f, size.height * 0.4f)
            )
            drawCircle(
                color = BrightGold.copy(alpha = 0.12f),
                radius = size.width / 1.6f,
                center = Offset(size.width * 0.9f, size.height * 0.7f)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header Info
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp, bottom = 24.dp)
            ) {
                Text(
                    text = "Who are you?",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = NearBlackText,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Tailor your specialized clinical dashboard experience",
                    fontSize = 14.sp,
                    color = SecondaryText,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // 2x2 Grid of Glassmorphic Cards
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        RoleGlassCard(
                            role = UserRole.PARTICIPANT,
                            icon = Icons.Default.Person,
                            title = "Participant",
                            subtitle = "Browse trials and bookmark studies",
                            isSelected = selectedRole == UserRole.PARTICIPANT,
                            onClick = { viewModel.selectRole(UserRole.PARTICIPANT) }
                        )
                    }
                    Box(modifier = Modifier.weight(1f)) {
                        RoleGlassCard(
                            role = UserRole.RESEARCH_SITE,
                            icon = Icons.Default.LocalHospital,
                            title = "Site Lead",
                            subtitle = "Manage patient recruitment flow",
                            isSelected = selectedRole == UserRole.RESEARCH_SITE,
                            onClick = { viewModel.selectRole(UserRole.RESEARCH_SITE) }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        RoleGlassCard(
                            role = UserRole.SPONSOR_CRO,
                            icon = Icons.Default.BusinessCenter,
                            title = "Sponsor CRO",
                            subtitle = "Oversee designs and monitor metrics",
                            isSelected = selectedRole == UserRole.SPONSOR_CRO,
                            onClick = { viewModel.selectRole(UserRole.SPONSOR_CRO) }
                        )
                    }
                    Box(modifier = Modifier.weight(1f)) {
                        RoleGlassCard(
                            role = UserRole.RESEARCH_DOCTOR,
                            icon = Icons.Default.MedicalServices,
                            title = "Doctor / PI",
                            subtitle = "Conduct protocols & refer cases",
                            isSelected = selectedRole == UserRole.RESEARCH_DOCTOR,
                            onClick = { viewModel.selectRole(UserRole.RESEARCH_DOCTOR) }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(36.dp))

            // Continue Pill Button bottom
            Button(
                onClick = {
                    viewModel.saveRoleAndProceed()
                    onNavigateToHome()
                },
                enabled = selectedRole != null,
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                contentPadding = PaddingValues(0.dp),
                shape = RoundedCornerShape(50.dp),
                modifier = Modifier
                    .testTag("role_continue_button")
                    .fillMaxWidth()
                    .height(54.dp)
            ) {
                val buttonBg = if (selectedRole != null) goldGradient else Brush.linearGradient(
                    colors = listOf(Color(0xFFE0E0E0), Color(0xFFD0D0D0))
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(buttonBg)
                        .clip(RoundedCornerShape(50.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Continue",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}

@Composable
fun RoleGlassCard(
    role: UserRole,
    icon: ImageVector,
    title: String,
    subtitle: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    // Dynamic border glow and shadow
    val borderGlow = if (isSelected) Color(0xFFFFD700) else Color(0x33FFD700)
    val borderWidth = if (isSelected) 2.dp else 1.dp
    val cardShadowColor = if (isSelected) Color(0x33D4AF37) else Color(0x0DD4AF37)

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0x66FFFFFF) // Frosted Glass 40% Opacity
        ),
        modifier = Modifier
            .testTag("role_card_${role.name.lowercase()}")
            .fillMaxWidth()
            .shadow(
                elevation = if (isSelected) 20.dp else 8.dp,
                shape = RoundedCornerShape(24.dp),
                clip = false,
                ambientColor = cardShadowColor,
                spotColor = cardShadowColor
            )
            .border(borderWidth, borderGlow, RoundedCornerShape(24.dp))
            .clickable { onClick() }
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Gold gradient icon container at top
            Box(
                modifier = Modifier
                    .size(54.dp)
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
                    imageVector = icon,
                    contentDescription = null,
                    tint = DeepGold,
                    modifier = Modifier.size(26.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = NearBlackText,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = SecondaryText,
                textAlign = TextAlign.Center,
                lineHeight = 16.sp
            )
        }
    }
}
