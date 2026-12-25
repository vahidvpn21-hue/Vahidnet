package com.vahidnet.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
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
    var tab by remember { mutableStateOf(0) }
    var profileInput by remember { mutableStateOf("") }
    var profiles by remember { mutableStateOf(listOf<String>()) }
    var server by remember { mutableStateOf("Auto Server") }
    var notifications by remember { mutableStateOf(true) }
    var autoStart by remember { mutableStateOf(false) }
    var dns by remember { mutableStateOf("Automatic") }
    val fa = !english
    val servers = listOf("🌐  Auto Server" to "Best available (demo)", "🇩🇪  Germany" to "Frankfurt",
        "🇳🇱  Netherlands" to "Amsterdam", "🇺🇸  United States" to "New York",
        "🇸🇬  Singapore" to "Singapore", "🇯🇵  Japan" to "Tokyo")

    MaterialTheme(colorScheme = darkColorScheme(primary = Neon, background = Navy, surface = Panel)) {
        Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF0B2340), Navy, Color(0xFF030A13))))) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("VahidNet", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                TextButton(onClick = { english = !english }) { Text(if (english) "فارسی" else "English", color = Neon) }
            }
            Column(Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp)) {
                when (tab) {
                    0 -> {
                        Text(if (fa) "اتصال امن و ساده" else "Secure connection", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(14.dp))
                        Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp)) {
                            Column(Modifier.fillMaxWidth().padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text(if (fa) "وضعیت اتصال" else "Connection status", color = Muted)
                                    Text(if (fa) "قطع است" else "Disconnected", color = Color(0xFFFF647C), fontWeight = FontWeight.Bold)
                                }
                                Spacer(Modifier.height(20.dp))
                                Box(Modifier.size(160.dp).background(Brush.radialGradient(listOf(Color(0xFF164C75), Color(0xFF0B1C31))), CircleShape), contentAlignment = Alignment.Center) {
                                    Text("V", color = Neon, fontSize = 68.sp, fontWeight = FontWeight.Black)
                                }
                                Spacer(Modifier.height(14.dp))
                                Text(if (fa) "موتور VPN هنوز متصل نشده" else "VPN engine not integrated", color = Muted, fontSize = 13.sp)
                                Spacer(Modifier.height(18.dp))
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                                    StatCard(if (fa) "دانلود" else "Download", "0 B/s", Modifier.weight(1f))
                                    StatCard(if (fa) "آپلود" else "Upload", "0 B/s", Modifier.weight(1f))
                                    StatCard(if (fa) "زمان" else "Uptime", "00:00", Modifier.weight(1f))
                                }
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        Card(Modifier.fillMaxWidth().clickable { tab = 1 }, colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(15.dp)) {
                            Row(Modifier.fillMaxWidth().padding(15.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                Column {
                                    Text(if (fa) "سرور انتخاب‌شده" else "Selected server", color = Muted, fontSize = 12.sp)
                                    Text(server, color = Color.White, fontWeight = FontWeight.Bold)
                                }
                                Text(if (fa) "انتخاب ›" else "Choose ›", color = Neon)
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        Note(if (fa) "نسخه آزمایشی: تونل VPN برقرار نمی‌کند. سرورها، پینگ و آمار هنوز واقعی نیستند؛ اتصال واقعی به موتور VPN و سرور معتبر نیاز دارد."
                            else "Alpha: no VPN tunnel yet. Server list, ping and traffic stats are placeholders until a real VPN engine and server are integrated.")
                        Spacer(Modifier.height(10.dp))
                        Text(if (fa) "پروفایل‌های ذخیره‌شده: ${profiles.size}" else "Saved profiles: ${profiles.size}", color = Muted, fontSize = 12.sp)
                    }
                    1 -> {
                        Text(if (fa) "فهرست سرورها" else "Server list", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Note(if (fa) "گزینه‌های نمونه هستند؛ سرور فعال یا پینگ واقعی نیستند." else "Illustrative entries only; not live servers or real ping measurements.")
                        servers.forEach { item ->
                            Card(Modifier.fillMaxWidth().padding(vertical = 5.dp).clickable { server = item.first.substringAfter("  "); tab = 0 },
                                colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(14.dp)) {
                                Row(Modifier.fillMaxWidth().padding(15.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Column {
                                        Text(item.first, color = Color.White, fontWeight = FontWeight.Bold)
                                        Text(item.second, color = Muted, fontSize = 12.sp)
                                    }
                                    Text(if (server == item.first.substringAfter("  ")) "✓" else "›", color = Neon, fontSize = 20.sp)
                                }
                            }
                        }
                    }
                    2 -> {
                        Text(if (fa) "مدیریت پروفایل‌ها" else "Profile manager", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(12.dp))
                        Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
                            Column(Modifier.padding(14.dp)) {
                                Text(if (fa) "افزودن لینک یا اشتراک" else "Add link or subscription", color = Color.White, fontWeight = FontWeight.Bold)
                                OutlinedTextField(value = profileInput, onValueChange = { profileInput = it }, modifier = Modifier.fillMaxWidth(),
                                    placeholder = { Text("vless://  vmess://  trojan://  ss://", color = Muted, fontSize = 12.sp) })
                                Button(onClick = {
                                    val p = profileInput.trim()
                                    if (listOf("vless://", "vmess://", "trojan://", "ss://", "hysteria2://", "tuic://", "https://").any { p.startsWith(it) }) {
                                        profiles = profiles + p
                                        profileInput = ""
                                    }
                                }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Neon, contentColor = Navy)) {
                                    Text(if (fa) "ذخیره پروفایل" else "Save profile")
                                }
                                Text(if (fa) "فعلاً لینک‌ها فقط در حافظه برنامه نگهداری می‌شوند؛ QR، فایل و دریافت اشتراک در مرحله بعد اضافه می‌شود."
                                    else "Links are currently stored in app memory; QR, file import and subscription fetching are next-stage work.", color = Muted, fontSize = 11.sp)
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        Text(if (fa) "پروفایل‌های من (${profiles.size})" else "My profiles (${profiles.size})", color = Color.White, fontWeight = FontWeight.Bold)
                        profiles.forEachIndexed { index, p ->
                            Card(Modifier.fillMaxWidth().padding(vertical = 4.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
                                Row(Modifier.fillMaxWidth().padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Text(p, Modifier.weight(1f), color = Color.White, maxLines = 2, overflow = TextOverflow.Ellipsis, fontSize = 12.sp)
                                    TextButton(onClick = { profiles = profiles.filterIndexed { i, _ -> i != index } }) { Text(if (fa) "حذف" else "Delete", color = Color(0xFFFF647C)) }
                                }
                            }
                        }
                        if (profiles.isEmpty()) Text(if (fa) "هنوز پروفایلی اضافه نشده." else "No profiles added.", color = Muted)
                    }
                    else -> {
                        Text(if (fa) "تنظیمات" else "Settings", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                        SwitchRow(if (fa) "نمایش اعلان‌ها" else "Notifications", notifications) { notifications = it }
                        SwitchRow(if (fa) "شروع خودکار برنامه" else "Auto start", autoStart) { autoStart = it }
                        Card(Modifier.fillMaxWidth().padding(vertical = 5.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
                            Column(Modifier.padding(14.dp)) {
                                Text("DNS", color = Color.White, fontWeight = FontWeight.Bold)
                                listOf("Automatic", "Cloudflare", "Google").forEach { option ->
                                    Row(Modifier.fillMaxWidth().clickable { dns = option }.padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                                        RadioButton(selected = dns == option, onClick = { dns = option })
                                        Text(option, color = if (dns == option) Neon else Muted)
                                    }
                                }
                            }
                        }
                        Note(if (fa) "تنظیمات فعلاً نمایشی‌اند و تا اتصال موتور VPN روی ترافیک اثر ندارند." else "These settings are UI-only until the VPN engine is integrated.")
                        Spacer(Modifier.height(14.dp))
                        Text("VahidNet • 0.2.0-alpha", color = Muted, fontSize = 12.sp)
                    }
                }
                Spacer(Modifier.height(18.dp))
            }
            Row(Modifier.fillMaxWidth().background(Color(0xFF08182B)).padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
                listOf(if (fa) "خانه" else "Home", if (fa) "سرورها" else "Servers", if (fa) "پروفایل‌ها" else "Profiles", if (fa) "تنظیمات" else "Settings").forEachIndexed { i, label ->
                    Column(Modifier.weight(1f).clickable { tab = i }.padding(4.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(listOf("⌂", "◎", "▣", "⚙")[i], color = if (tab == i) Neon else Muted, fontSize = 21.sp)
                        Text(label, color = if (tab == i) Neon else Muted, fontSize = 10.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun StatCard(title: String, value: String, modifier: Modifier) {
    Card(modifier, colors = CardDefaults.cardColors(containerColor = Color(0xFF142D4B)), shape = RoundedCornerShape(13.dp)) {
        Column(Modifier.padding(9.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(title, color = Muted, fontSize = 10.sp)
            Text(value, color = Neon, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }
    }
}

@Composable
private fun SwitchRow(title: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Card(Modifier.fillMaxWidth().padding(vertical = 5.dp), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(13.dp)) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(title, Modifier.weight(1f), color = Color.White)
            Switch(checked = checked, onCheckedChange = onChange)
        }
    }
}

@Composable
private fun Note(text: String) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color(0xFF102B43)), shape = RoundedCornerShape(12.dp)) {
        Text(text, color = Muted, fontSize = 12.sp, modifier = Modifier.padding(12.dp))
    }
}
