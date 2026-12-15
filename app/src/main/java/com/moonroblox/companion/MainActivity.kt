package com.moonroblox.companion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val MoonBg = Color(0xFF0B0912)
private val MoonPanel = Color(0xFF171321)
private val MoonPurple = Color(0xFF9B72FF)
private val MoonMuted = Color(0xFFAAA3BA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MoonApp() }
    }
}

@Composable
private fun MoonApp() {
    var selected by remember { mutableStateOf("Главная") }
    var activeProfile by remember { mutableStateOf("Основной") }
    var code by remember {
        mutableStateOf("-- Учебный пример Luau\nlocal message = \"Привет, Roblox!\"\nprint(message)")
    }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = MoonPurple,
        background = MoonBg,
        surface = MoonPanel
    )) {
        Scaffold(
            containerColor = MoonBg,
            bottomBar = {
                NavigationBar(containerColor = MoonPanel) {
                    val destinations = listOf("Главная", "Редактор", "Профили")
                    destinations.forEach { destination ->
                        NavigationBarItem(
                            selected = selected == destination,
                            onClick = { selected = destination },
                            icon = {
                                Icon(
                                    imageVector = when (destination) {
                                        "Редактор" -> Icons.Default.Code
                                        "Профили" -> Icons.Default.Person
                                        else -> Icons.Default.Home
                                    },
                                    contentDescription = destination
                                )
                            },
                            label = { Text(destination) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MoonPurple,
                                selectedTextColor = MoonPurple,
                                indicatorColor = Color(0xFF302348)
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).padding(18.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "MOON",
                            color = MoonPurple,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 3.sp
                        )
                        Text(
                            "Roblox Companion",
                            color = Color.White,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Surface(
                        color = Color(0xFF262039),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            "v1.0",
                            modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp),
                            color = MoonPurple,
                            fontSize = 12.sp
                        )
                    }
                }
                Spacer(Modifier.height(20.dp))
                when (selected) {
                    "Редактор" -> EditorScreen(code = code, onCodeChange = { code = it })
                    "Профили" -> ProfileScreen(activeProfile, onSelect = { activeProfile = it })
                    else -> HomeScreen()
                }
            }
        }
    }
}

@Composable
private fun HomeScreen() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MoonPanel,
        shape = RoundedCornerShape(22.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                "Добро пожаловать",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(6.dp))
            Text(
                "Компаньон для заметок, настроек и изучения Luau.",
                color = MoonMuted,
                fontSize = 13.sp
            )
            Spacer(Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Shield, contentDescription = null, tint = MoonPurple)
                Spacer(Modifier.width(8.dp))
                Text(
                    "Автономный режим · без подключения к Roblox",
                    color = MoonPurple,
                    fontSize = 12.sp
                )
            }
        }
    }

    Spacer(Modifier.height(20.dp))
    Text(
        "РАЗДЕЛЫ",
        color = MoonMuted,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 2.sp
    )
    Spacer(Modifier.height(10.dp))

    val sections = listOf(
        "Визуал" to "Заметки о внешнем виде интерфейса",
        "Движение" to "Идеи и заметки по управлению",
        "Игрок" to "Профиль и персональные заметки",
        "Мир" to "Список изучаемых игровых механик",
        "Инструменты" to "Полезные учебные инструменты"
    )

    LazyColumn(verticalArrangement = Arrangement.spacedBy(9.dp)) {
        items(sections) { section ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MoonPanel,
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(15.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.GridView, contentDescription = null, tint = MoonPurple)
                    Spacer(Modifier.width(13.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(section.first, color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text(section.second, color = MoonMuted, fontSize = 12.sp)
                    }
                    Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MoonMuted)
                }
            }
        }
    }
}

@Composable
private fun EditorScreen(code: String, onCodeChange: (String) -> Unit) {
    Text(
        "Luau — учебный блокнот",
        color = Color.White,
        fontSize = 19.sp,
        fontWeight = FontWeight.Bold
    )
    Spacer(Modifier.height(7.dp))
    Text(
        "Редактируй примеры кода. Этот блокнот не запускает и не внедряет скрипты в игры.",
        color = MoonMuted,
        fontSize = 12.sp
    )
    Spacer(Modifier.height(14.dp))
    OutlinedTextField(
        value = code,
        onValueChange = onCodeChange,
        modifier = Modifier.fillMaxWidth().height(280.dp),
        minLines = 12,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MoonPurple,
            unfocusedBorderColor = Color(0xFF514663),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            cursorColor = MoonPurple
        )
    )
    Spacer(Modifier.height(10.dp))
    Text(
        "Подсказка: local объявляет локальную переменную в Luau.",
        color = MoonMuted,
        fontSize = 12.sp
    )
}

@Composable
private fun ProfileScreen(activeProfile: String, onSelect: (String) -> Unit) {
    Text("Профили", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(8.dp))
    Text("Выбери профиль оформления приложения.", color = MoonMuted, fontSize = 13.sp)
    Spacer(Modifier.height(18.dp))

    listOf("Основной", "Минимал", "Ночной").forEach { profile ->
        Surface(
            modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp)
                .clickable { onSelect(profile) },
            color = if (activeProfile == profile) Color(0xFF302348) else MoonPanel,
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier.padding(17.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Person, contentDescription = null, tint = MoonPurple)
                Spacer(Modifier.width(12.dp))
                Text(profile, modifier = Modifier.weight(1f), color = Color.White)
                if (activeProfile == profile) {
                    Icon(Icons.Default.CheckCircle, contentDescription = "Выбран", tint = MoonPurple)
                }
            }
        }
    }
    Text("Активный профиль: $activeProfile", color = MoonPurple, fontSize = 13.sp)
}
