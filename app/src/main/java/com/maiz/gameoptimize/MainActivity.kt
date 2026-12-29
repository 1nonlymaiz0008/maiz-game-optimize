package com.maiz.gameoptimize

import android.os.Bundle
import android.os.BatteryManager
import android.content.Context
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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

private val Ink = Color(0xFF070B12)
private val Panel = Color(0xFF111A27)
private val Cyan = Color(0xFF35E0E8)
private val Gold = Color(0xFFFFC857)
private val Muted = Color(0xFF91A2B8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        setContent { MaizApp() }
    }
}

@Composable
private fun MaizApp() {
    var boosted by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf("HOME") }
    var highRefresh by remember { mutableStateOf(false) }
    var touchHints by remember { mutableStateOf(false) }
    var gameMode by remember { mutableStateOf(true) }
    var safeMode by remember { mutableStateOf(true) }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Cyan, secondary = Gold, background = Ink, surface = Panel,
        onPrimary = Ink, onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = Ink) {
            Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF101D2B), Ink)))) {
                Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("MAIZ", color = Cyan, fontSize = 13.sp, fontWeight = FontWeight.Black, letterSpacing = 4.sp)
                        Text("GAME OPTIMIZE", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.ExtraBold)
                    }
                    Text("v1.0  •  ULTRA", color = Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("HOME", "TOOLS", "SAFETY").forEach { tab ->
                        val active = selectedTab == tab
                        Box(Modifier.weight(1f).background(if (active) Cyan.copy(alpha=.16f) else Panel, RoundedCornerShape(12.dp)).clickable { selectedTab = tab }.padding(12.dp), contentAlignment = Alignment.Center) {
                            Text(tab, color = if (active) Cyan else Muted, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                    }
                }
                when (selectedTab) {
                    "HOME" -> LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        item {
                            Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(22.dp)).padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("PERFORMANCE REACTOR", color = Muted, fontSize = 11.sp, letterSpacing = 2.sp)
                                Spacer(Modifier.height(18.dp))
                                Box(Modifier.size(164.dp).background(Brush.radialGradient(listOf(Cyan.copy(alpha=.22f), Color(0xFF142A3A), Panel)), RoundedCornerShape(100.dp)).clickable { boosted = !boosted }, contentAlignment = Alignment.Center) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(if (boosted) "ACTIVE" else "BOOST", color = Cyan, fontSize = 25.sp, fontWeight = FontWeight.Black)
                                        Text(if (boosted) "SAFE MODE" else "TAP TO START", color = Muted, fontSize = 9.sp)
                                    }
                                }
                                Spacer(Modifier.height(12.dp))
                                Text(if (boosted) "Safe gaming profile enabled" else "Ready for a safer gaming session", color = if (boosted) Cyan else Muted, fontSize = 12.sp)
                            }
                        }
                        item { TelemetryCard() }
                        item {
                            Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(16.dp)) {
                                Text("QUICK CONTROLS", color = Gold, fontWeight = FontWeight.Bold)
                                SettingRow("Game profile", "Enable app-side gaming profile", gameMode) { gameMode = it }
                                SettingRow("Refresh-rate helper", "Show supported display modes", highRefresh) { highRefresh = it }
                                SettingRow("Touch hints", "Show touch tuning guidance", touchHints) { touchHints = it }
                            }
                        }
                    }
                    "TOOLS" -> LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        item { Text("OPTIMIZATION TOOLS", color = Gold, fontWeight = FontWeight.Bold) }
                        item { ToolCard("Display & refresh rate", "Inspect supported display modes. Android/OEM policy controls the actual maximum.") }
                        item { ToolCard("Memory & processes", "Review memory status; no background apps are force-killed.") }
                        item { ToolCard("Network diagnostics", "Network state permission is present. A real ping/DNS benchmark is not yet implemented.") }
                        item { ToolCard("Thermal protection", "No thermal-throttling bypass. Device safety limits remain enabled.") }
                        item { ToolCard("Shizuku integration", "Not connected. Privileged operations stay disabled until a verified integration is added.") }
                    }
                    else -> LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        item { Text("SAFETY & COMPATIBILITY", color = Gold, fontWeight = FontWeight.Bold) }
                        item { SettingRow("Safe mode", "Keep Android thermal and process protections intact", safeMode) { safeMode = it } }
                        item { ToolCard("Compatibility", "Device-specific settings may be blocked by Android, the manufacturer, or missing privileges.") }
                        item { ToolCard("Restore", "This starter build does not change protected system settings, so there are no system tweaks to undo.") }
                    }
                }
                Spacer(Modifier.weight(1f))
                Text("MAIZ WORLD  •  SAFE DEVICE CONTROLS", Modifier.align(Alignment.CenterHorizontally).padding(12.dp), color = Muted, fontSize = 9.sp, letterSpacing = 1.sp)
            }
        }
    }
}

@Composable
private fun TelemetryCard() {
    val context = androidx.compose.ui.platform.LocalContext.current
    val battery = remember {
        val bm = context.getSystemService(Context.BATTERY_SERVICE) as BatteryManager
        bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY)
    }
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(16.dp)) {
        Text("DEVICE TELEMETRY", color = Gold, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Metric("BATTERY", "$battery%", Modifier.weight(1f))
            Metric("FPS / Hz", "—", Modifier.weight(1f))
            Metric("CPU", "—", Modifier.weight(1f))
        }
        Spacer(Modifier.height(8.dp))
        Text("Live FPS/CPU sensors require device-specific APIs; unavailable values are intentionally not fabricated.", color = Muted, fontSize = 10.sp)
    }
}

@Composable
private fun Metric(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier.background(Color(0xFF0B121C), RoundedCornerShape(12.dp)).padding(10.dp)) {
        Text(label, color = Muted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        Text(value, color = Cyan, fontSize = 19.sp, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
private fun SettingRow(title: String, subtitle: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(top = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, color = Color.White, fontWeight = FontWeight.SemiBold)
            Text(subtitle, color = Muted, fontSize = 10.sp)
        }
        Switch(checked = checked, onCheckedChange = onChange)
    }
}

@Composable
private fun ToolCard(title: String, description: String) {
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(16.dp)) {
        Text(title, color = Cyan, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(5.dp))
        Text(description, color = Muted, fontSize = 12.sp)
    }
}
