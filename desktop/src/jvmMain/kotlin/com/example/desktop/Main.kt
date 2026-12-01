package com.example.desktop
import com.example.desktop.data.LocalStore

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.PointOfSale
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.unit.DpSize

private val Navy = Color(0xFF12304A)
private val Teal = Color(0xFF0E7490)
private val Background = Color(0xFFF5F7FA)

fun main() = application {
    val localStore = remember { LocalStore.open() }
    val state = rememberWindowState(
        position = WindowPosition.Aligned(Alignment.Center),
        size = DpSize(1280.dp, 800.dp)
    )
    Window(
        onCloseRequest = ::exitApplication,
        title = "حسابي ستور — نسخة Windows",
        state = state,
        resizable = true
    ) {
        MaterialTheme(colorScheme = lightColorScheme(primary = Navy, secondary = Teal)) {
            Surface(modifier = Modifier.fillMaxSize(), color = Background) {
                DesktopHome(onExit = ::exitApplication, storedItems = localStore.snapshot().openingBalances.size)
            }
        }
    }
}

@Composable
private fun DesktopHome(onExit: () -> Unit, storedItems: Int) {
    Column(
        modifier = Modifier.fillMaxSize().padding(28.dp),
        horizontalAlignment = Alignment.End
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "نسخة Windows مستقلة — البيانات محلية على هذا الكمبيوتر",
                color = Color(0xFF64748B),
                fontSize = 14.sp
            )
            Column(horizontalAlignment = Alignment.End) {
                Text("حسابي ستور", color = Navy, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                Text("إدارة المحل والمبيعات والمخزون", color = Teal, fontSize = 15.sp)
            }
        }
        Spacer(Modifier.height(28.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.End) {
                Text("لوحة المحل", color = Navy, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("قاعدة البيانات المحلية مفعّلة على هذا الكمبيوتر. الأرصدة المسجلة: $storedItems", color = Color(0xFF64748B), fontSize = 14.sp)
                Spacer(Modifier.height(20.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    DesktopCard("المبيعات", "إدارة الفواتير والمرتجعات", Icons.Default.PointOfSale)
                    DesktopCard("المخزون", "الأصناف والكميات والجرد", Icons.Default.Inventory2)
                    DesktopCard("العملاء والموردون", "الديون والكشوفات", Icons.Default.People)
                    DesktopCard("الصندوق", "الأرصدة والحركات", Icons.Default.AccountBalance)
                }
            }
        }
        Spacer(Modifier.weight(1f))
        Text(
            text = "سيتم دعم استيراد النسخة الاحتياطية من تطبيق Android بعد اكتمال طبقة البيانات.",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.End,
            color = Color(0xFF64748B),
            fontSize = 13.sp
        )
    }
}

@Composable
private fun DesktopCard(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Card(
        modifier = Modifier.weight(1f).height(150.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC))
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(18.dp),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
                androidx.compose.material3.Icon(icon, contentDescription = null, tint = Teal)
            }
            Text(title, color = Navy, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, color = Color(0xFF64748B), fontSize = 12.sp)
        }
    }
}
