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
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Launch
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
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
import com.example.ui.viewmodels.ContactViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactScreen(
    viewModel: ContactViewModel
) {
    val name by viewModel.name.collectAsState()
    val email by viewModel.email.collectAsState()
    val selectedRole by viewModel.selectedRole.collectAsState()
    val message by viewModel.message.collectAsState()
    val isSubmitting by viewModel.isSubmitting.collectAsState()
    val submissionStatus by viewModel.submissionStatus.collectAsState()

    val scrollState = rememberScrollState()
    var dropdownExpanded by remember { mutableStateOf(false) }
    val rolesList = listOf("Participant", "Research Site", "Sponsor / CRO", "Research Doctor")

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
                    text = "Contact Us",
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
                    radius = size.width / 2.5f,
                    center = Offset(size.width * 0.1f, size.height * 0.3f)
                )
                drawCircle(
                    color = BrightGold.copy(alpha = 0.08f),
                    radius = size.width / 2f,
                    center = Offset(size.width * 0.9f, size.height * 0.7f)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Intro text
                Text(
                    text = "Have questions about our clinical registries, protocol matching pipelines, or feasibility studies? Get in touch with our clinical research directors.",
                    fontSize = 14.sp,
                    color = SecondaryText,
                    lineHeight = 21.sp
                )

                // Real-time Validation / Feedback Banner
                submissionStatus?.let { status ->
                    val isSuccess = status.startsWith("SUCCESS")
                    val containerColor = if (isSuccess) Color(0x1F10B981) else Color(0x1FEF4444)
                    val strokeColor = if (isSuccess) Color(0x8010B981) else Color(0x80EF4444)
                    val icon = if (isSuccess) Icons.Default.CheckCircle else Icons.Default.Error
                    val iconColor = if (isSuccess) Color(0xFF059669) else Color(0xFFDC2626)

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(containerColor)
                            .border(1.dp, strokeColor, RoundedCornerShape(16.dp))
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            modifier = Modifier.weight(1f),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(imageVector = icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(24.dp))
                            Text(
                                text = status.replace("SUCCESS: ", "").replace("ERROR: ", ""),
                                fontSize = 13.sp,
                                color = NearBlackText,
                                fontWeight = FontWeight.Medium
                            )
                        }
                        IconButton(onClick = { viewModel.dismissStatus() }) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "Dismiss Status", tint = DeepGold, modifier = Modifier.size(16.dp))
                        }
                    }
                }

                // Contact Form Inside Glass Card
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0x59FFFFFF) // Frosted glass
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = 8.dp,
                            shape = RoundedCornerShape(24.dp),
                            clip = false,
                            ambientColor = Color(0x0DD4AF37),
                            spotColor = Color(0x0DD4AF37)
                        )
                        .border(1.dp, Color(0x3DFFD700), RoundedCornerShape(24.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Name Input
                        OutlinedTextField(
                            value = name,
                            onValueChange = { viewModel.onNameChange(it) },
                            label = { Text("Your Name") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_name_input"),
                            leadingIcon = { Icon(imageVector = Icons.Default.Person, contentDescription = null, tint = DeepGold) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = BrightGold,
                                unfocusedBorderColor = RichGold.copy(alpha = 0.25f),
                                focusedLabelColor = DeepGold,
                                unfocusedLabelColor = Color.Gray,
                                focusedTextColor = NearBlackText,
                                unfocusedTextColor = NearBlackText
                            ),
                            shape = RoundedCornerShape(16.dp),
                            singleLine = true
                        )

                        // Email Input
                        OutlinedTextField(
                            value = email,
                            onValueChange = { viewModel.onEmailChange(it) },
                            label = { Text("Email Address") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_email_input"),
                            leadingIcon = { Icon(imageVector = Icons.Default.Email, contentDescription = null, tint = DeepGold) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = BrightGold,
                                unfocusedBorderColor = RichGold.copy(alpha = 0.25f),
                                focusedLabelColor = DeepGold,
                                unfocusedLabelColor = Color.Gray,
                                focusedTextColor = NearBlackText,
                                unfocusedTextColor = NearBlackText
                            ),
                            shape = RoundedCornerShape(16.dp),
                            singleLine = true
                        )

                        // Role Dropdown Selector
                        Box(modifier = Modifier.fillMaxWidth()) {
                            OutlinedTextField(
                                value = selectedRole,
                                onValueChange = {},
                                label = { Text("Select Your Role") },
                                readOnly = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("contact_role_dropdown")
                                    .clickable { dropdownExpanded = !dropdownExpanded },
                                leadingIcon = { Icon(imageVector = Icons.Default.Business, contentDescription = null, tint = DeepGold) },
                                trailingIcon = {
                                    Icon(
                                        imageVector = if (dropdownExpanded) Icons.Default.ArrowDropUp else Icons.Default.ArrowDropDown,
                                        contentDescription = null,
                                        tint = DeepGold,
                                        modifier = Modifier.clickable { dropdownExpanded = !dropdownExpanded }
                                    )
                                },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = BrightGold,
                                    unfocusedBorderColor = RichGold.copy(alpha = 0.25f),
                                    focusedLabelColor = DeepGold,
                                    unfocusedLabelColor = Color.Gray,
                                    focusedTextColor = NearBlackText,
                                    unfocusedTextColor = NearBlackText
                                ),
                                shape = RoundedCornerShape(16.dp)
                            )

                            DropdownMenu(
                                expanded = dropdownExpanded,
                                onDismissRequest = { dropdownExpanded = false },
                                modifier = Modifier
                                    .fillMaxWidth(0.85f)
                                    .background(Color(0xFAFFFFFF))
                                    .border(1.dp, RichGold.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                            ) {
                                rolesList.forEach { role ->
                                    DropdownMenuItem(
                                        text = { Text(role, color = NearBlackText, fontSize = 14.sp) },
                                        onClick = {
                                            viewModel.onRoleChange(role)
                                            dropdownExpanded = false
                                        }
                                    )
                                }
                            }
                        }

                        // Message Text Area
                        OutlinedTextField(
                            value = message,
                            onValueChange = { viewModel.onMessageChange(it) },
                            label = { Text("How can we help you?") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(130.dp)
                                .testTag("contact_message_input"),
                            leadingIcon = { Icon(imageVector = Icons.Default.Message, contentDescription = null, tint = DeepGold) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = BrightGold,
                                unfocusedBorderColor = RichGold.copy(alpha = 0.25f),
                                focusedLabelColor = DeepGold,
                                unfocusedLabelColor = Color.Gray,
                                focusedTextColor = NearBlackText,
                                unfocusedTextColor = NearBlackText
                            ),
                            shape = RoundedCornerShape(16.dp),
                            maxLines = 6
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Submit Gradient Pill Button
                        Button(
                            onClick = { viewModel.submitForm() },
                            enabled = !isSubmitting,
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                            contentPadding = PaddingValues(0.dp),
                            shape = RoundedCornerShape(50.dp),
                            modifier = Modifier
                                .testTag("contact_submit_button")
                                .fillMaxWidth()
                                .height(50.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(goldGradient)
                                    .clip(RoundedCornerShape(50.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isSubmitting) {
                                    CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                                } else {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                                        Icon(imageVector = Icons.Default.Send, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(text = "Send Message", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 14.sp)
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Partner Associations
                Text(
                    text = "Partner Associations",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepGold,
                    letterSpacing = (-0.02).sp
                )

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    SocialLinkItem(title = "ClinicalTrials.gov (NIH Registry)", subtitle = "Official Registry of Clinical Investigations", url = "https://clinicaltrials.gov")
                    SocialLinkItem(title = "FDA Clinical Trial Advisories", subtitle = "United States Food & Drug Administration Guidelines", url = "https://www.fda.gov/science-research/clinical-trials-and-human-subject-protection")
                }
            }
        }
    }
}

@Composable
fun SocialLinkItem(title: String, subtitle: String, url: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0x40FFFFFF)) // glass look
            .border(1.dp, Color(0x26FFD700), RoundedCornerShape(20.dp))
            .clickable {
                // clicking standard web intent
            }
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(text = title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = NearBlackText)
            Text(text = subtitle, fontSize = 12.sp, color = SecondaryText)
        }
        Icon(imageVector = Icons.Default.Launch, contentDescription = "Open Link", tint = DeepGold, modifier = Modifier.size(18.dp))
    }
}
