package com.kfs.primecharts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.abs

private val Bg = Color(0xFF080D16)
private val Panel = Color(0xFF111A28)
private val Green = Color(0xFF20C997)
private val Red = Color(0xFFFF5364)
private val Muted = Color(0xFF8290A5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { KfsPrimeApp() }
    }
}

@Composable
private fun KfsPrimeApp() {
    var timeframe by remember { mutableStateOf("1M") }
    var symbol by remember { mutableStateOf("XAUUSD") }
    var showSmas by remember { mutableStateOf(true) }
    var showFvg by remember { mutableStateOf(true) }
    var showLiquidity by remember { mutableStateOf(true) }
    var showOrderBlocks by remember { mutableStateOf(true) }
    MaterialTheme(colorScheme = darkColorScheme(background = Bg, surface = Panel, primary = Green)) {
        Column(Modifier.fillMaxSize().background(Bg).padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.weight(1f)) {
                    Text("KFS PRO", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Black)
                    Text("PRIMECHARTS", color = Green, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                }
                Text("BUILD 0.1", color = Muted, fontSize = 10.sp)
            }
            Spacer(Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(symbol, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(10.dp))
                Text("Gold / US Dollar", color = Muted, fontSize = 12.sp)
                Spacer(Modifier.weight(1f))
                Text("DATA: DEMO", color = Color(0xFFFFC857), fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
            Text("Market feed not connected", color = Muted, fontSize = 11.sp)
            Spacer(Modifier.height(12.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                items(listOf("1M", "5M", "15M", "30M", "1H", "4H")) { tf ->
                    val selected = timeframe == tf
                    Box(Modifier.background(if (selected) Green else Panel, RoundedCornerShape(8.dp)).clickable { timeframe = tf }.padding(horizontal = 14.dp, vertical = 9.dp)) {
                        Text(tf, color = if (selected) Bg else Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Box(Modifier.fillMaxWidth().weight(1f).background(Panel, RoundedCornerShape(14.dp)).padding(8.dp)) {
                Column {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("PRICE CHART · $timeframe", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        Text("SAMPLE ONLY", color = Color(0xFFFFC857), fontSize = 9.sp)
                    }
                    Spacer(Modifier.height(8.dp))
                    CandleChart(Modifier.fillMaxSize())
                }
            }
            Spacer(Modifier.height(12.dp))
            Text("KFS SIGNAL ENGINE", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                MetricCard("SIGNAL", "WAIT", Muted, Modifier.weight(1f))
                MetricCard("ENTRY", "—", Color.White, Modifier.weight(1f))
                MetricCard("SL / TP", "— / —", Color.White, Modifier.weight(1f))
            }
            Spacer(Modifier.height(10.dp))
            Text("No live signal: connect a verified market feed and complete the Pine-to-Kotlin port first.", color = Muted, fontSize = 10.sp)
            Spacer(Modifier.height(8.dp))
            Text("INDICATOR CONTROLS", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                ToggleItem("SMC", showSmas) { showSmas = it }
                ToggleItem("FVG", showFvg) { showFvg = it }
                ToggleItem("LIQUIDITY", showLiquidity) { showLiquidity = it }
                ToggleItem("ORDER BLOCK", showOrderBlocks) { showOrderBlocks = it }
            }
            Spacer(Modifier.height(4.dp))
            Text("Next: verified data connection + exact KFS signal calculations.", color = Muted, fontSize = 10.sp)
        }
    }
}

@Composable
private fun MetricCard(label: String, value: String, valueColor: Color, modifier: Modifier) {
    Column(modifier.background(Panel, RoundedCornerShape(10.dp)).border(1.dp, Color(0xFF263449), RoundedCornerShape(10.dp)).padding(10.dp)) {
        Text(label, color = Muted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(5.dp))
        Text(value, color = valueColor, fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ToggleItem(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Switch(checked = checked, onCheckedChange = onChange, modifier = Modifier.height(30.dp), colors = SwitchDefaults.colors(checkedThumbColor = Bg, checkedTrackColor = Green))
        Text(label, color = Muted, fontSize = 8.sp)
    }
}

@Composable
private fun CandleChart(modifier: Modifier) {
    val values = remember { listOf(0.38f,0.43f,0.40f,0.48f,0.45f,0.52f,0.49f,0.57f,0.54f,0.50f,0.58f,0.62f,0.56f,0.60f,0.55f,0.51f,0.47f,0.53f,0.59f,0.56f,0.64f,0.61f,0.67f,0.63f,0.70f,0.66f,0.72f,0.68f,0.74f,0.71f) }
    Canvas(modifier) {
        val left = 12f; val right = size.width - 44f; val top = 22f; val bottom = size.height - 24f
        for (i in 0..4) {
            val y = top + (bottom-top)*i/4f
            drawLine(Color(0xFF253247), Offset(left,y), Offset(right,y), 1f)
        }
        val step = (right-left)/values.size
        values.forEachIndexed { i, v ->
            val prev = if (i == 0) v - 0.025f else values[i-1]
            val up = v >= prev
            val x = left + step*i + step/2
            val openY = bottom - prev*(bottom-top)
            val closeY = bottom - v*(bottom-top)
            val highY = minOf(openY,closeY) - 9f - (i%3)*2f
            val lowY = maxOf(openY,closeY) + 9f + (i%4)*2f
            val c = if (up) Green else Red
            drawLine(c, Offset(x,highY), Offset(x,lowY), 1.5f)
            drawLine(c, Offset(x,openY), Offset(x,closeY), step*0.58f)
        }
        for (i in 0..4) {
            val y = top + (bottom-top)*i/4f
            drawContext.canvas.nativeCanvas.drawText("${(2400 - i*10)}", right+5f, y+4f, android.graphics.Paint().apply { color = android.graphics.Color.LTGRAY; textSize = 10f })
        }
    }
}
