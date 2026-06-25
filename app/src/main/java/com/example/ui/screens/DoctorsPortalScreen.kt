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
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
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
import com.example.ui.theme.BrightGold
import com.example.ui.theme.DeepGold
import com.example.ui.theme.NearBlackText
import com.example.ui.theme.RichGold
import com.example.ui.theme.SecondaryText
import com.example.ui.theme.SoftGold
import com.example.ui.viewmodels.PortalViewModel

@Composable
fun DoctorsPortalScreen(
    viewModel: PortalViewModel
) {
    val scrollState = rememberScrollState()
    val recruitmentConsultationSent by viewModel.recruitmentConsultationSent.collectAsState()

    // Editable Physician Profile State
    var isEditingProfile by remember { mutableStateOf(false) }
    var doctorName by remember { mutableStateOf("Dr. Sarah Jenkins") }
    var doctorSpecialty by remember { mutableStateOf("Cardiology & Electrophysiology") }
    var doctorInstitution by remember { mutableStateOf("New York Presbyterian Hospital") }
    var doctorNpi by remember { mutableStateOf("1942058194") }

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
                    text = "Doctors Portal",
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
                    radius = size.width / 2.5f,
                    center = Offset(size.width * 0.15f, size.height * 0.35f)
                )
                drawCircle(
                    color = BrightGold.copy(alpha = 0.07f),
                    radius = size.width / 2f,
                    center = Offset(size.width * 0.85f, size.height * 0.75f)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // 1. Physician Profile Card (Editable)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("doctor_profile_card")
                        .shadow(
                            elevation = 8.dp,
                            shape = RoundedCornerShape(24.dp),
                            clip = false,
                            ambientColor = Color(0x0DD4AF37),
                            spotColor = Color(0x0DD4AF37)
                        ),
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
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(CircleShape)
                                        .background(Color(0x1AD4AF37))
                                        .border(1.dp, RichGold.copy(alpha = 0.4f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.MedicalServices,
                                        contentDescription = null,
                                        tint = DeepGold,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Text(
                                    text = "Investigator Profile",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NearBlackText
                                )
                            }

                            IconButton(
                                onClick = { isEditingProfile = !isEditingProfile },
                                modifier = Modifier.testTag("edit_profile_button")
                            ) {
                                Icon(
                                    imageVector = if (isEditingProfile) Icons.Default.Save else Icons.Default.Edit,
                                    contentDescription = if (isEditingProfile) "Save Profile" else "Edit Profile",
                                    tint = DeepGold
                                )
                            }
                        }

                        if (isEditingProfile) {
                            // Editable Form Fields
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                OutlinedTextField(
                                    value = doctorName,
                                    onValueChange = { doctorName = it },
                                    label = { Text("Physician Name") },
                                    singleLine = true,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = BrightGold,
                                        unfocusedBorderColor = RichGold.copy(alpha = 0.25f),
                                        focusedLabelColor = DeepGold,
                                        unfocusedLabelColor = Color.Gray,
                                        focusedTextColor = NearBlackText,
                                        unfocusedTextColor = NearBlackText
                                    ),
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.fillMaxWidth().testTag("doctor_name_input")
                                )

                                OutlinedTextField(
                                    value = doctorSpecialty,
                                    onValueChange = { doctorSpecialty = it },
                                    label = { Text("Specialty") },
                                    singleLine = true,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = BrightGold,
                                        unfocusedBorderColor = RichGold.copy(alpha = 0.25f),
                                        focusedLabelColor = DeepGold,
                                        unfocusedLabelColor = Color.Gray,
                                        focusedTextColor = NearBlackText,
                                        unfocusedTextColor = NearBlackText
                                    ),
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.fillMaxWidth().testTag("doctor_specialty_input")
                                )

                                OutlinedTextField(
                                    value = doctorInstitution,
                                    onValueChange = { doctorInstitution = it },
                                    label = { Text("Institution") },
                                    singleLine = true,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = BrightGold,
                                        unfocusedBorderColor = RichGold.copy(alpha = 0.25f),
                                        focusedLabelColor = DeepGold,
                                        unfocusedLabelColor = Color.Gray,
                                        focusedTextColor = NearBlackText,
                                        unfocusedTextColor = NearBlackText
                                    ),
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.fillMaxWidth().testTag("doctor_institution_input")
                                )

                                OutlinedTextField(
                                    value = doctorNpi,
                                    onValueChange = { doctorNpi = it },
                                    label = { Text("NPI Number") },
                                    singleLine = true,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = BrightGold,
                                        unfocusedBorderColor = RichGold.copy(alpha = 0.25f),
                                        focusedLabelColor = DeepGold,
                                        unfocusedLabelColor = Color.Gray,
                                        focusedTextColor = NearBlackText,
                                        unfocusedTextColor = NearBlackText
                                    ),
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.fillMaxWidth().testTag("doctor_npi_input")
                                )
                            }
                        } else {
                            // Read Only Mode
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                ProfileDetailRow(label = "Full Name", value = doctorName)
                                ProfileDetailRow(label = "Specialty Registry", value = doctorSpecialty)
                                ProfileDetailRow(label = "Hospital / Institution", value = doctorInstitution)
                                ProfileDetailRow(label = "NPI Number", value = doctorNpi)
                            }
                        }
                    }
                }

                // 2. Resources & Quick Links Grid
                Text(
                    text = "Professional Resources",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepGold,
                    letterSpacing = (-0.02).sp
                )

                // Resource 1: Learn About Research
                ResourceCard(
                    icon = Icons.Default.School,
                    title = "Learn About Clinical Research",
                    description = "Access standard guidelines on Phase I-IV trials, IND application frameworks, investigator safety regulations, and GCP (Good Clinical Practice) certificates."
                )

                // Resource 2: Join Physician Network (Interactive)
                val joinRequested = recruitmentConsultationSent.contains("join_physician_network")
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
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Default.MedicalServices, contentDescription = null, tint = DeepGold, modifier = Modifier.size(24.dp))
                            Text(text = "Join Physician Network", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = NearBlackText)
                        }
                        Text(
                            text = "Add your specialties to our global patient-to-trial recommendation database to refer interested candidates effortlessly.",
                            fontSize = 13.sp,
                            color = SecondaryText,
                            lineHeight = 18.sp
                        )
                        Button(
                            onClick = { viewModel.requestConsultation("join_physician_network") },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                            contentPadding = PaddingValues(0.dp),
                            shape = RoundedCornerShape(50.dp),
                            modifier = Modifier
                                .testTag("join_network_button")
                                .fillMaxWidth()
                                .height(46.dp)
                        ) {
                            val btnBg = if (joinRequested) Brush.linearGradient(
                                colors = listOf(Color(0xFF10B981), Color(0xFF059669))
                            ) else goldGradient

                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(btnBg)
                                    .clip(RoundedCornerShape(50.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(imageVector = if (joinRequested) Icons.Default.Done else Icons.Default.Send, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(text = if (joinRequested) "Application Submitted!" else "Submit Registry Application", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 13.sp)
                                }
                            }
                        }
                    }
                }

                // Resource 3: Start a Research Site (Interactive)
                val siteRequested = recruitmentConsultationSent.contains("start_research_site")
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
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Default.LocalHospital, contentDescription = null, tint = DeepGold, modifier = Modifier.size(24.dp))
                            Text(text = "Start a Research Site", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = NearBlackText)
                        }
                        Text(
                            text = "Partner with MedHealthZone to qualify your local practice as an active clinical investigation hub, unlocking sponsor research funding.",
                            fontSize = 13.sp,
                            color = SecondaryText,
                            lineHeight = 18.sp
                        )
                        Button(
                            onClick = { viewModel.requestConsultation("start_research_site") },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                            contentPadding = PaddingValues(0.dp),
                            shape = RoundedCornerShape(50.dp),
                            modifier = Modifier
                                .testTag("start_site_button")
                                .fillMaxWidth()
                                .height(46.dp)
                        ) {
                            val btnBg = if (siteRequested) Brush.linearGradient(
                                colors = listOf(Color(0xFF10B981), Color(0xFF059669))
                            ) else goldGradient

                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(btnBg)
                                    .clip(RoundedCornerShape(50.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(imageVector = if (siteRequested) Icons.Default.Done else Icons.Default.Send, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(text = if (siteRequested) "Qualifying Requested!" else "Request Site Setup Kit", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 13.sp)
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
fun ProfileDetailRow(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = label,
            fontSize = 11.sp,
            color = SecondaryText,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = value,
            fontSize = 14.sp,
            color = NearBlackText,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun ResourceCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    description: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0x40FFFFFF) // glass look
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x26FFD700))
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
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
                    imageVector = icon,
                    contentDescription = null,
                    tint = DeepGold,
                    modifier = Modifier.size(20.dp)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = NearBlackText
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    fontSize = 13.sp,
                    color = SecondaryText,
                    lineHeight = 18.sp
                )
            }
        }
    }
}
