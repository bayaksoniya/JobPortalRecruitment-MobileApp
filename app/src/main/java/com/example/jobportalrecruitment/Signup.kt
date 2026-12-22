package com.example.jobportalrecruitment

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


private val Navy = Color(0xFF0B1A2E)
private val Blue = Color(0xFF2563EB)
private val LinkBlue = Color(0xFF1D4ED8)
private val PageBg = Color(0xFFF3F6FC)
private val BorderGray = Color(0xFFD1D5DB)
private val TextDark = Color(0xFF0B1A2E)
private val TextMuted = Color(0xFF6B7280)
private val TabBg = Color(0xFFEEF2FA)

@Composable
fun SignUpScreen(
    onCreateAccount: (name: String, email: String, phone: String, password: String, role: String) -> Unit = { _, _, _, _, _ -> },
    onLogin: () -> Unit = {},
    onHome: () -> Unit = {},
    onFindJobs: () -> Unit = {}
) {
    var role by remember { mutableStateOf("Job seeker") }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var agreed by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().background(PageBg)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Navy)
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .background(Color(0xFF8AB4FF), RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_work_24),
                        contentDescription = null,
                        tint = Navy,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(Modifier.width(10.dp))
                Text("CareerConnect", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
            Text(
                "Guest",
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .border(BorderStroke(1.dp, Color(0xFF3B4A63)), RoundedCornerShape(8.dp))
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 14.dp, vertical = 20.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Navy, RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ) {
                Text("Create your account", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.height(4.dp))
                Text(
                    "Employers manage applicants. Job seekers apply in minutes.",
                    color = Color(0xFFD1D5DB),
                    fontSize = 13.sp,
                    lineHeight = 18.sp
                )
            }

            Spacer(Modifier.height(10.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFE5E7EB))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(TabBg, RoundedCornerShape(10.dp))
                            .padding(4.dp)
                    ) {
                        listOf("Job seeker", "Employer").forEach { item ->
                            val selected = role == item
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .background(
                                        if (selected) Color.White else Color.Transparent,
                                        RoundedCornerShape(8.dp)
                                    )
                                    .clickableNoRipple { role = item }
                                    .padding(vertical = 10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    item,
                                    color = if (selected) TextDark else TextMuted,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(16.dp))
                    Label("Full name or company name")
                    InputField(name, { name = it }, "e.g. Soniya Bayak")

                    Spacer(Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Column(Modifier.weight(1f)) {
                            Label("Email")
                            InputField(email, { email = it }, "you@example.com", keyboardType = KeyboardType.Email)
                        }
                        Column(Modifier.weight(1f)) {
                            Label("Phone")
                            InputField(phone, { phone = it }, "98XXXXXXXX", keyboardType = KeyboardType.Phone)
                        }
                    }

                    Spacer(Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Column(Modifier.weight(1f)) {
                            Label("Password")
                            InputField(
                                password, { password = it }, "Min 8 chars",
                                keyboardType = KeyboardType.Password,
                                transformation = PasswordVisualTransformation()
                            )
                        }
                        Column(Modifier.weight(1f)) {
                            Label("Confirm")
                            InputField(
                                confirm, { confirm = it }, "Repeat",
                                keyboardType = KeyboardType.Password,
                                transformation = PasswordVisualTransformation()
                            )
                        }
                    }

                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = agreed,
                            onCheckedChange = { agreed = it },
                            colors = CheckboxDefaults.colors(checkedColor = Blue)
                        )
                        Text("I agree to the terms and privacy policy", color = TextDark, fontSize = 12.sp)
                    }

                    Spacer(Modifier.height(6.dp))
                    Button(
                        onClick = { onCreateAccount(name, email, phone, password, role) },
                        enabled = agreed,
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Blue)
                    ) {
                        Text("Create account", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    }

                    Spacer(Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text("Already registered? ", color = TextMuted, fontSize = 13.sp)
                        Text(
                            "Log in",
                            color = LinkBlue,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickableNoRipple { onLogin() }
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .navigationBarsPadding()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            BottomItem("Home", R.drawable.baseline_home_24, false, onHome)
            BottomItem("Find jobs", R.drawable.baseline_work_24, false, onFindJobs)
            BottomItem("Log in", R.drawable.baseline_login_24, false, onLogin)
            BottomItem("Sign up", R.drawable.baseline_person_add_24, true) {}
        }
    }
}

@Composable
private fun BottomItem(label: String, icon: Int, selected: Boolean, onClick: () -> Unit) {
    val color = if (selected) Blue else TextMuted
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickableNoRipple(onClick).padding(horizontal = 8.dp)
    ) {
        Icon(
            painter = painterResource(id = icon),
            contentDescription = label,
            tint = color,
            modifier = Modifier.size(22.dp)
        )
        Spacer(Modifier.height(2.dp))
        Text(
            label,
            color = color,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun Label(text: String) {
    Text(
        text,
        color = TextDark,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 6.dp)
    )
}

@Composable
private fun InputField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    transformation: VisualTransformation = VisualTransformation.None
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = TextMuted, fontSize = 13.sp) },
        singleLine = true,
        visualTransformation = transformation,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        shape = RoundedCornerShape(10.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Blue,
            unfocusedBorderColor = BorderGray,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedTextColor = TextDark,
            unfocusedTextColor = TextDark
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun Modifier.clickableNoRipple(onClick: () -> Unit): Modifier =
    this.then(
        Modifier.clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null,
            onClick = onClick
        )
    )

@Preview(showBackground = true, widthDp = 360, heightDp = 780)
@Composable
private fun SignUpPreview() {
    MaterialTheme {
        SignUpScreen()
    }
}