package com.vahidnet.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF071426)
private val Panel = Color(0xFF10243D)
private val Neon = Color(0xFF19C8FF)
private val Muted = Color(0xFF9BB2C9)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { VahidNetApp() }
    }
}

@Composable
private fun VahidNetApp() {
    var english by remember { mutableStateOf(false) }
    var profile by remember { mutableStateOf("") }
    var profiles by remember { mutableStateOf(listOf<String>()) }
    MaterialTheme(colorScheme = darkColorScheme(primary = Neon, background = Navy, surface = Panel)) {
        Column(
            Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF0B2340), Navy, Color(0xFF030A13)))).padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("VahidNet", fontSize = 27.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                TextButton(onClick = { english = !english }) { Text(if (english) "فارسی" else "English", color = Neon) }
            }
            Spacer(Modifier.height(38.dp))
            Box(Modifier.size(184.dp).background(Brush.radialGradient(listOf(Color(0xFF164C75), Color(0xFF0B1C31))), CircleShape), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("V", fontSize = 64.sp, fontWeight = FontWeight.Black, color = Neon)
                    Text(if (english) "DISCONNECTED" else "قطع اتصال", color = Muted, fontSize = 12.sp)
                }
            }
            Spacer(Modifier.height(24.dp))
            Text(if (english) "Secure connection" else "اتصال امن و ساده", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text(if (english) "VPN engine is not integrated yet" else "موتور VPN هنوز متصل نشده است", color = Muted, fontSize = 13.sp)
            Spacer(Modifier.height(24.dp))
            Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(16.dp)) {
                    Text(if (english) "Add server profile" else "افزودن پروفایل سرور", color = Color.White, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(10.dp))
                    OutlinedTextField(
                        value = profile, onValueChange = { profile = it }, modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("vless://  |  vmess://  |  trojan://", color = Muted) }, singleLine = true
                    )
                    Spacer(Modifier.height(10.dp))
                    Button(onClick = { if (profile.isNotBlank()) { profiles = profiles + profile.trim(); profile = "" } },
                        modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Neon, contentColor = Navy)) {
                        Text(if (english) "Save profile" else "ذخیره پروفایل", fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(Modifier.height(14.dp))
            Text(if (english) "Saved profiles: ${profiles.size}" else "پروفایل‌های ذخیره‌شده: ${profiles.size}", color = Muted)
            profiles.forEachIndexed { index, item ->
                TextButton(onClick = { profiles = profiles.filterIndexed { i, _ -> i != index } }) {
                    Text(item.take(38) + "   ×", color = Neon)
                }
            }
            Spacer(Modifier.weight(1f))
            Text(if (english) "Alpha UI • VPN tunnel not implemented" else "نسخه آزمایشی • تونل VPN هنوز پیاده‌سازی نشده", color = Muted, fontSize = 11.sp)
        }
    }
}
