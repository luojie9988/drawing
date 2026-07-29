package com.inkboard.app.feature.settings

import android.app.Application
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.inkboard.app.feature.theme.InkGreen
import com.inkboard.app.feature.theme.InkMuted
import com.inkboard.app.feature.theme.Paper
import com.inkboard.app.inkBoard

@Composable
fun SettingsScreen(onBack: () -> Unit) {
    val app = LocalContext.current.applicationContext as Application
    val settings = app.inkBoard.settingsRepository
    var brushSize by remember { mutableFloatStateOf(settings.defaultBrushSize) }
    var autoSave by remember { mutableIntStateOf(settings.autoSaveSeconds) }
    var pressure by remember { mutableStateOf(settings.pressureEnabled) }
    var largeText by remember { mutableStateOf(settings.largeText) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper)
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "返回")
            }
            Text("设置", style = MaterialTheme.typography.headlineMedium, color = InkGreen)
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .widthIn(max = 720.dp)
                .padding(top = 12.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            SettingBlock(title = "默认笔刷粗细：${brushSize.toInt()}") {
                Slider(
                    value = brushSize,
                    onValueChange = {
                        brushSize = it
                        settings.defaultBrushSize = it
                    },
                    valueRange = 4f..40f,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            SettingBlock(title = "自动保存间隔：${autoSave} 秒") {
                Slider(
                    value = autoSave.toFloat(),
                    onValueChange = {
                        autoSave = it.toInt()
                        settings.autoSaveSeconds = autoSave
                    },
                    valueRange = 10f..120f,
                    steps = 10,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            SettingSwitchRow(
                title = "启用手写笔压感",
                subtitle = "支持压感的手写笔会根据力度改变粗细",
                checked = pressure,
                onCheckedChange = {
                    pressure = it
                    settings.pressureEnabled = it
                }
            )

            SettingSwitchRow(
                title = "大号界面文字",
                subtitle = "下次打开编辑器后生效",
                checked = largeText,
                onCheckedChange = {
                    largeText = it
                    settings.largeText = it
                }
            )
        }
    }
}

@Composable
private fun SettingBlock(
    title: String,
    content: @Composable () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(6.dp))
        content()
    }
}

@Composable
private fun SettingSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = InkMuted)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
