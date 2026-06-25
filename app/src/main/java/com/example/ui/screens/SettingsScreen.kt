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
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.model.UserRole
import com.example.ui.theme.BrightGold
import com.example.ui.theme.DeepGold
import com.example.ui.theme.NearBlackText
import com.example.ui.theme.RichGold
import com.example.ui.theme.SecondaryText
import com.example.ui.theme.SoftGold
import com.example.ui.viewmodels.SettingsViewModel

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    currentRole: UserRole,
    onRoleChanged: (UserRole) -> Unit,
    onLogout: () -> Unit = {}
) {
    val scrollState = rememberScrollState()
    val notificationsEnabled by viewModel.notificationsEnabled.collectAsState()

    var showAboutDialog by remember { mutableStateOf(false) }
    var showTermsDialog by remember { mutableStateOf(false) }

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
                    text = "Settings & Profile",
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
            // Ambient glowing radial spots
            Canvas(modifier = Modifier
                .fillMaxSize()
                .blur(80.dp)) {
                drawCircle(
                    color = RichGold.copy(alpha = 0.08f),
                    radius = size.width / 2f,
                    center = Offset(size.width * 0.1f, size.height * 0.4f)
                )
                drawCircle(
                    color = BrightGold.copy(alpha = 0.07f),
                    radius = size.width / 2f,
                    center = Offset(size.width * 0.9f, size.height * 0.8f)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // 1. Dynamic Role Switcher Widget
                Text(
                    text = "Active Account Role",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepGold,
                    letterSpacing = (-0.01).sp
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0x59FFFFFF) // Frosted glass
                    ),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFD700))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Change your role to instantly swap home dashboard actions and see site/sponsor/doctor customized clinical tools:",
                            fontSize = 13.sp,
                            color = SecondaryText,
                            lineHeight = 18.sp
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            RoleSelectionItem(role = UserRole.PARTICIPANT, icon = Icons.Default.Person, isSelected = currentRole == UserRole.PARTICIPANT, onSelect = {
                                viewModel.updateRole(UserRole.PARTICIPANT)
                                onRoleChanged(UserRole.PARTICIPANT)
                            })
                            RoleSelectionItem(role = UserRole.RESEARCH_SITE, icon = Icons.Default.LocalHospital, isSelected = currentRole == UserRole.RESEARCH_SITE, onSelect = {
                                viewModel.updateRole(UserRole.RESEARCH_SITE)
                                onRoleChanged(UserRole.RESEARCH_SITE)
                            })
                            RoleSelectionItem(role = UserRole.SPONSOR_CRO, icon = Icons.Default.BusinessCenter, isSelected = currentRole == UserRole.SPONSOR_CRO, onSelect = {
                                viewModel.updateRole(UserRole.SPONSOR_CRO)
                                onRoleChanged(UserRole.SPONSOR_CRO)
                            })
                            RoleSelectionItem(role = UserRole.RESEARCH_DOCTOR, icon = Icons.Default.MedicalServices, isSelected = currentRole == UserRole.RESEARCH_DOCTOR, onSelect = {
                                viewModel.updateRole(UserRole.RESEARCH_DOCTOR)
                                onRoleChanged(UserRole.RESEARCH_DOCTOR)
                            })
                        }
                    }
                }

                // 2. Notification Persistence Toggles
                Text(
                    text = "Preferences",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepGold,
                    letterSpacing = (-0.01).sp
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0x59FFFFFF) // Frosted glass
                    ),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFD700))
                ) {
                    Row(
                        modifier = Modifier
                            .testTag("notification_toggle_container")
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            modifier = Modifier.weight(1f),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0x1AD4AF37))
                                    .border(1.dp, RichGold.copy(alpha = 0.3f), RoundedCornerShape(12.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Notifications,
                                    contentDescription = null,
                                    tint = DeepGold,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(text = "Push Notifications", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = NearBlackText)
                                Text(text = "Alert me on new trials & eligibility changes.", fontSize = 12.sp, color = SecondaryText)
                            }
                        }

                        Switch(
                            checked = notificationsEnabled,
                            onCheckedChange = { viewModel.toggleNotifications(it) },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = RichGold,
                                uncheckedThumbColor = Color.Gray,
                                uncheckedTrackColor = Color(0xFFE5E5E5)
                            ),
                            modifier = Modifier.testTag("notification_toggle")
                        )
                    }
                }

                // 3. Platform Details: About and Terms Links
                Text(
                    text = "Platform Information",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepGold,
                    letterSpacing = (-0.01).sp
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0x59FFFFFF) // Frosted glass
                    ),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFD700))
                ) {
                    Column {
                        SettingsNavigationItem(
                            icon = Icons.Default.Info,
                            label = "About MedHealthZone",
                            testTag = "btn_about_mhz",
                            onClick = { showAboutDialog = true }
                        )
                        SettingsNavigationItem(
                            icon = Icons.Default.Security,
                            label = "Terms & HIPAA Compliance",
                            testTag = "btn_terms_mhz",
                            onClick = { showTermsDialog = true }
                        )
                    }
                }

                // 4. Secure Log out Section
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = onLogout,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    contentPadding = PaddingValues(0.dp),
                    shape = RoundedCornerShape(50.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("settings_logout_btn")
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xFFFEF2F2))
                            .border(1.dp, Color(0xFFFCA5A5), RoundedCornerShape(50.dp))
                            .clip(RoundedCornerShape(50.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Sign Out of Account",
                            color = Color(0xFFEF4444),
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    // About Dialog modal (Premium Glass)
    if (showAboutDialog) {
        SimpleSettingsDialog(
            title = "About MedHealthZone",
            content = "MedHealthZone is a comprehensive, production-grade clinical trials network platform. We utilize advanced semantic protocol mapping algorithms to bridge communication gaps in research.\n\nBy uniting study participants, qualified investigational sites, sponsors/CRO networks, and referring medical doctors on a single, secure ledger, we speed up clinical recruitment, minimize dropout rates, and advance the future of human medicine.",
            onClose = { showAboutDialog = false }
        )
    }

    // Terms & Regulatory compliance Dialog modal (Premium Glass)
    if (showTermsDialog) {
        SimpleSettingsDialog(
            title = "Terms & HIPAA Compliance",
            content = "MedHealthZone operates in strict compliance with the United States Department of Health and Human Services (HHS), FDA 21 CFR Part 11 electronic records protocols, HIPAA secure health data privacy mandates, and ICH-GCP (Good Clinical Practice) research regulations.\n\nAll candidate eligibility submissions, medical records, and physician referral logs are cryptographically secured on local sandboxes. No personal health information (PHI) is transmitted or cached on AI advisors without explicit participant consensus.",
            onClose = { showTermsDialog = false }
        )
    }
}

@Composable
fun RoleSelectionItem(
    role: UserRole,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .testTag("settings_role_${role.name.lowercase()}")
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(if (isSelected) Color(0x1AD4AF37) else Color.Transparent)
            .border(
                1.dp,
                if (isSelected) RichGold else Color.Transparent,
                RoundedCornerShape(16.dp)
            )
            .clickable { onSelect() }
            .padding(14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isSelected) DeepGold else SecondaryText,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = role.displayName,
                fontSize = 14.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected) NearBlackText else SecondaryText
            )
        }

        if (isSelected) {
            Icon(
                imageVector = Icons.Default.Done,
                contentDescription = "Active Role",
                tint = DeepGold,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun SettingsNavigationItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    testTag: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .testTag(testTag)
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = DeepGold,
                modifier = Modifier.size(22.dp)
            )
            Text(
                text = label,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = NearBlackText
            )
        }

        Icon(
            imageVector = Icons.Default.ArrowForward,
            contentDescription = null,
            tint = DeepGold,
            modifier = Modifier.size(16.dp)
        )
    }
}

@Composable
fun SimpleSettingsDialog(
    title: String,
    content: String,
    onClose: () -> Unit
) {
    val goldGradient = Brush.linearGradient(
        colors = listOf(BrightGold, RichGold, DeepGold)
    )

    Dialog(onDismissRequest = onClose) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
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
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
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

                Text(
                    text = content,
                    fontSize = 14.sp,
                    color = SecondaryText,
                    lineHeight = 22.sp
                )

                Button(
                    onClick = onClose,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    contentPadding = PaddingValues(0.dp),
                    shape = RoundedCornerShape(50.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                        .height(48.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(goldGradient)
                            .clip(RoundedCornerShape(50.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Close",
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
