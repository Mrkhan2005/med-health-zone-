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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BrightGold
import com.example.ui.theme.DeepGold
import com.example.ui.theme.NearBlackText
import com.example.ui.theme.RichGold
import com.example.ui.viewmodels.AuthViewModel

@Composable
fun SignupScreen(
    viewModel: AuthViewModel,
    onNavigateBack: () -> Unit,
    onSignupSuccess: () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    val isLoading by viewModel.isLoading.collectAsState()
    val authError by viewModel.authError.collectAsState()

    val goldGradient = Brush.linearGradient(
        colors = listOf(BrightGold, RichGold, DeepGold)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Shimmering backdrop glow circles
        Canvas(modifier = Modifier
            .fillMaxSize()
            .blur(80.dp)) {
            drawCircle(
                color = RichGold.copy(alpha = 0.12f),
                radius = size.width / 2.5f,
                center = Offset(size.width * 0.8f, size.height * 0.2f)
            )
            drawCircle(
                color = BrightGold.copy(alpha = 0.15f),
                radius = size.width / 2f,
                center = Offset(size.width * 0.1f, size.height * 0.7f)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            // Header Row with back arrow
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onNavigateBack,
                    modifier = Modifier.testTag("signup_back_btn")
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Navigate Back",
                        tint = DeepGold
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Request Credentials",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = NearBlackText,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Create a secure clinical investigator or participant account",
                    fontSize = 13.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 8.dp, bottom = 32.dp, start = 16.dp, end = 16.dp)
                )

                // Glassmorphic Signup Card
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0x73FFFFFF) // Luminous White 45% Opacity
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color(0x4DFFD700), RoundedCornerShape(24.dp))
                        .testTag("signup_card")
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Full Name Input
                        OutlinedTextField(
                            value = fullName,
                            onValueChange = { fullName = it },
                            label = { Text("Full Name") },
                            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = DeepGold) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color(0x1FDDFFDD),
                                unfocusedContainerColor = Color(0x0FFFFFFF),
                                focusedBorderColor = BrightGold,
                                unfocusedBorderColor = RichGold.copy(alpha = 0.3f),
                                focusedLabelColor = DeepGold,
                                unfocusedLabelColor = Color.Gray,
                                focusedTextColor = NearBlackText,
                                unfocusedTextColor = NearBlackText
                            ),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("signup_name_input"),
                            singleLine = true
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Email Input
                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            label = { Text("Clinical Email") },
                            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = DeepGold) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color(0x1FDDFFDD),
                                unfocusedContainerColor = Color(0x0FFFFFFF),
                                focusedBorderColor = BrightGold,
                                unfocusedBorderColor = RichGold.copy(alpha = 0.3f),
                                focusedLabelColor = DeepGold,
                                unfocusedLabelColor = Color.Gray,
                                focusedTextColor = NearBlackText,
                                unfocusedTextColor = NearBlackText
                            ),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("signup_email_input"),
                            singleLine = true
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Password Input
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("Security Password (6+ chars)") },
                            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = DeepGold) },
                            trailingIcon = {
                                val image = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                    Icon(image, contentDescription = null, tint = DeepGold)
                                }
                            },
                            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color(0x1FDDFFDD),
                                unfocusedContainerColor = Color(0x0FFFFFFF),
                                focusedBorderColor = BrightGold,
                                unfocusedBorderColor = RichGold.copy(alpha = 0.3f),
                                focusedLabelColor = DeepGold,
                                unfocusedLabelColor = Color.Gray,
                                focusedTextColor = NearBlackText,
                                unfocusedTextColor = NearBlackText
                            ),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("signup_password_input"),
                            singleLine = true
                        )

                        // Error text if exists
                        authError?.let {
                            Text(
                                text = it,
                                color = Color(0xFFEF4444),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.padding(top = 16.dp),
                                textAlign = TextAlign.Center
                            )
                        }

                        Spacer(modifier = Modifier.height(28.dp))

                        // Shimmering Gold Pill Button
                        Button(
                            onClick = {
                                viewModel.signup(fullName, email, password, onSignupSuccess)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                            contentPadding = PaddingValues(0.dp),
                            shape = RoundedCornerShape(50.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("signup_submit_btn"),
                            enabled = !isLoading
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(goldGradient)
                                    .clip(RoundedCornerShape(50.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isLoading) {
                                    CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                                } else {
                                    Text(
                                        text = "Register Credentials",
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Spacer(modifier = Modifier.weight(1f).height(1.dp).background(Color.Gray.copy(alpha = 0.2f)))
                            Text(
                                text = " OR ",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Gray.copy(alpha = 0.6f),
                                modifier = Modifier.padding(horizontal = 8.dp)
                            )
                            Spacer(modifier = Modifier.weight(1f).height(1.dp).background(Color.Gray.copy(alpha = 0.2f)))
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Social register buttons
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Google
                            Button(
                                onClick = { viewModel.signInWithSocial("Google", onSignupSuccess) },
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                                contentPadding = PaddingValues(0.dp),
                                shape = RoundedCornerShape(50.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .border(1.dp, Brush.linearGradient(listOf(BrightGold, RichGold.copy(alpha = 0.4f))), RoundedCornerShape(50.dp))
                                    .testTag("social_signup_google_btn")
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(Color(0x0FFFFFFF))
                                        .clip(RoundedCornerShape(50.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        Text(
                                            text = "G",
                                            fontWeight = FontWeight.Black,
                                            color = DeepGold,
                                            fontSize = 18.sp,
                                            modifier = Modifier.padding(end = 8.dp)
                                        )
                                        Text(
                                            text = "Google",
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = NearBlackText
                                        )
                                    }
                                }
                            }

                            // Apple
                            Button(
                                onClick = { viewModel.signInWithSocial("Apple", onSignupSuccess) },
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                                contentPadding = PaddingValues(0.dp),
                                shape = RoundedCornerShape(50.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .border(1.dp, Brush.linearGradient(listOf(BrightGold, RichGold.copy(alpha = 0.4f))), RoundedCornerShape(50.dp))
                                    .testTag("social_signup_apple_btn")
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(Color(0x0FFFFFFF))
                                        .clip(RoundedCornerShape(50.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        Text(
                                            text = "",
                                            fontWeight = FontWeight.Black,
                                            color = NearBlackText,
                                            fontSize = 20.sp,
                                            modifier = Modifier.padding(end = 8.dp)
                                        )
                                        Text(
                                            text = "Apple",
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = NearBlackText
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        androidx.compose.runtime.remember {}.let {
                            val isFirebaseActive by viewModel.isFirebaseActive.collectAsState()
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        if (isFirebaseActive) Color(0x1200FF00) else Color(0x0DFF9800),
                                        RoundedCornerShape(12.dp)
                                    )
                                    .border(
                                        0.5.dp,
                                        if (isFirebaseActive) Color(0x3300FF00) else Color(0x33FF9800),
                                        RoundedCornerShape(12.dp)
                                    )
                                    .padding(vertical = 8.dp, horizontal = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (isFirebaseActive) "⚡ Firebase Authentication Active" else "🔒 Local Sandbox (Firebase Config Missing)",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isFirebaseActive) Color(0xFF2E7D32) else Color(0xFFE65100)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onNavigateBack() }
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Already registered? ",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                    Text(
                        text = "Sign In",
                        fontSize = 14.sp,
                        color = DeepGold,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
