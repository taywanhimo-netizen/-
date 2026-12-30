package com.phoneagent.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF090D18)
private val CardColor = Color(0xFF151C2D)
private val Purple = Color(0xFF9270FF)
private val Blue = Color(0xFF42BFFF)
private val White = Color(0xFFF4F5FF)
private val Gray = Color(0xFF929BB0)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AmrakApp()
        }
    }
}

@Composable
fun AmrakApp() {

    var command by remember { mutableStateOf("") }

    var status by remember {
        mutableStateOf("أنا جاهز لتنفيذ أوامرك")
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Purple,
            background = Background,
            surface = CardColor
        )
    ) {

        CompositionLocalProvider(
            LocalLayoutDirection provides LayoutDirection.Rtl
        ) {

            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Background
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Spacer(modifier = Modifier.height(25.dp))

                    Text(
                        text = "أمرك",
                        color = White,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "وكيلك الذكي",
                        color = Gray,
                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(35.dp))

                    Box(
                        modifier = Modifier
                            .size(190.dp)
                            .border(
                                2.dp,
                                Purple.copy(alpha = 0.6f),
                                CircleShape
                            )
                            .padding(12.dp)
                            .background(
                                CardColor,
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = "AI",
                            color = Blue,
                            fontSize = 46.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(22.dp))

                    Text(
                        text = status,
                        color = Blue,
                        fontSize = 16.sp
                    )

                    Spacer(modifier = Modifier.height(35.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = CardColor
                        ),
                        shape = RoundedCornerShape(20.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {

                            Text(
                                text = "ماذا تريد مني أن أفعل؟",
                                color = White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(15.dp))

                            OutlinedTextField(
                                value = command,
                                onValueChange = {
                                    command = it
                                },
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = {
                                    Text("اكتب أمرك هنا...")
                                },
                                minLines = 2,
                                shape = RoundedCornerShape(14.dp)
                            )

                            Spacer(modifier = Modifier.height(15.dp))

                            Button(
                                onClick = {
                                    if (command.isNotBlank()) {
                                        status = "تم استلام أمرك: $command"
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(55.dp),
                                shape = RoundedCornerShape(14.dp)
                            ) {

                                Text(
                                    text = "تنفيذ الأمر",
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            OutlinedButton(
                                onClick = {
                                    status = "الميزة الصوتية قيد التطوير"
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp),
                                shape = RoundedCornerShape(14.dp)
                            ) {

                                Text("🎙 التحدث مع أمرك")
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(25.dp))

                    Text(
                        text = "حالة الوكيل",
                        color = White,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = CardColor
                        )
                    ) {

                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {

                            Text(
                                text = "● متوقف عن تنفيذ المهام",
                                color = Gray,
                                fontSize = 14.sp
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "بانتظار اتصال الذكاء الاصطناعي",
                                color = Blue,
                                fontSize = 14.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(30.dp))

                    Text(
                        text = "AMRAK AI • YOUR SMART AGENT",
                        color = Gray,
                        fontSize = 11.sp
                    )
                }
            }
        }
    }
}
