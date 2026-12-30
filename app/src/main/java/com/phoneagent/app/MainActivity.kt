package com.phoneagent.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

private val Background = Color(0xFF090D18)
private val CardColor = Color(0xFF151C2D)
private val Purple = Color(0xFF9270FF)
private val White = Color(0xFFFFFFFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PhoneAgentApp()
        }
    }
}

@Composable
fun PhoneAgentApp() {

    var command by remember { mutableStateOf("") }

    var status by remember {
        mutableStateOf("أنا جاهز لتنفيذ أوامرك")
    }

    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl
    ) {

        MaterialTheme(
            colorScheme = darkColorScheme(
                primary = Purple,
                background = Background,
                surface = CardColor
            )
        ) {

            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Background
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Spacer(modifier = Modifier.height(35.dp))

                    Text(
                        text = "وكيل هاتفي",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = White
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "مساعدك الذكي للتحكم بهاتفك",
                        color = Color.LightGray,
                        fontSize = 15.sp
                    )

                    Spacer(modifier = Modifier.height(35.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = CardColor
                        ),
                        shape = RoundedCornerShape(22.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(22.dp)
                        ) {

                            Text(
                                text = "حالة المساعد",
                                color = Purple,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(15.dp))

                            Text(
                                text = status,
                                color = White,
                                fontSize = 16.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(25.dp))

                    Text(
                        text = "ماذا تريد مني أن أفعل؟",
                        color = White,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    OutlinedTextField(
                        value = command,
                        onValueChange = { command = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = {
                            Text("اكتب أمرك هنا...")
                        },
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = White,
                            unfocusedTextColor = White,
                            focusedBorderColor = Purple,
                            unfocusedBorderColor = Color.Gray
                        )
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Button(
                        onClick = {
                            status = if (command.isBlank()) {
                                "اكتب أمراً أولاً"
                            } else {
                                "تم استلام أمرك: $command"
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {

                        Text(
                            text = "تنفيذ الأمر",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(25.dp))

                    Text(
                        text = "الإمكانيات المستقبلية",
                        color = Purple,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    FeatureCard("📱 إدارة الهاتف")
                    FeatureCard("🎙️ الأوامر الصوتية")
                    FeatureCard("🤖 المساعد الذكي")

                    Spacer(modifier = Modifier.weight(1f))

                    Text(
                        text = "PHONE AGENT • 2026",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@Composable
fun FeatureCard(title: String) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        ),
        shape = RoundedCornerShape(14.dp)
    ) {

        Text(
            text = title,
            color = White,
            modifier = Modifier.padding(17.dp),
            fontSize = 16.sp
        )
    }
}
