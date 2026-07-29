package com.inkboard.app.feature.editor

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.inkboard.app.feature.theme.InkGreen
import kotlin.math.roundToInt

/** Expanded built-in swatches for casual / kids-friendly drawing. */
val PresetColors: List<Color> = listOf(
    // Neutrals
    Color(0xFF2A2622), Color(0xFF6B6258), Color(0xFF9E9488), Color(0xFFE8E0D4), Color(0xFFFFFFFF),
    // Reds / pinks
    Color(0xFFB33A3A), Color(0xFFE85D4C), Color(0xFFD94F70), Color(0xFFF2A0B0),
    // Oranges / yellows
    Color(0xFFC45C26), Color(0xFFE8A54B), Color(0xFFF5D76E), Color(0xFFFFF3B0),
    // Greens
    Color(0xFF1F4D41), Color(0xFF2F6F5E), Color(0xFF5FA88A), Color(0xFFA8D5A2),
    // Blues
    Color(0xFF2C4A6E), Color(0xFF3D7EA6), Color(0xFF5BA3C9), Color(0xFFA8D4E8),
    // Purples / browns
    Color(0xFF5A4A7A), Color(0xFF7B5EA7), Color(0xFF8B5E3C), Color(0xFFC4A484)
)

@Composable
fun ColorPaletteSection(
    current: Color,
    recent: List<Color>,
    custom: List<Color>,
    onSelect: (Color) -> Unit,
    onAddCustom: (Color) -> Unit
) {
    var showPicker by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("常用色", style = MaterialTheme.typography.bodyMedium)
        ColorSwatchRow(colors = PresetColors, selected = current, onSelect = onSelect)

        if (custom.isNotEmpty()) {
            Text("我的颜色", style = MaterialTheme.typography.bodyMedium)
            ColorSwatchRow(colors = custom, selected = current, onSelect = onSelect)
        }

        if (recent.isNotEmpty()) {
            Text("最近使用", style = MaterialTheme.typography.bodyMedium)
            ColorSwatchRow(colors = recent.take(10), selected = current, onSelect = onSelect)
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(current)
                    .border(2.dp, InkGreen, CircleShape)
            )
            TextButton(onClick = { showPicker = true }) {
                Icon(Icons.Default.Palette, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("自定义颜色")
            }
        }
    }

    if (showPicker) {
        CustomColorPickerDialog(
            initial = current,
            onDismiss = { showPicker = false },
            onConfirm = { color ->
                onAddCustom(color)
                onSelect(color)
                showPicker = false
            }
        )
    }
}

@Composable
private fun ColorSwatchRow(
    colors: List<Color>,
    selected: Color,
    onSelect: (Color) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        colors.forEach { c ->
            ColorDot(c, selected = colorsNearlyEqual(c, selected)) { onSelect(c) }
        }
    }
}

@Composable
fun ColorDot(color: Color, selected: Boolean, onClick: () -> Unit) {
    Box(
        Modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(color)
            .border(
                width = if (selected) 3.dp else 1.dp,
                color = if (selected) InkGreen else Color(0xFFD4A090),
                shape = CircleShape
            )
            .clickable(onClick = onClick)
    )
}

@Composable
private fun CustomColorPickerDialog(
    initial: Color,
    onDismiss: () -> Unit,
    onConfirm: (Color) -> Unit
) {
    val hsv = remember(initial) { FloatArray(3).also { android.graphics.Color.colorToHSV(initial.toArgb(), it) } }
    var hue by remember { mutableFloatStateOf(hsv[0]) }
    var sat by remember { mutableFloatStateOf(hsv[1]) }
    var value by remember { mutableFloatStateOf(hsv[2]) }

    val preview = Color(android.graphics.Color.HSVToColor(floatArrayOf(hue, sat, value)))

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("自定义颜色") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(preview)
                        .border(1.dp, Color(0xFFE8C4B8), RoundedCornerShape(12.dp))
                )
                Text(
                    "色相 ${hue.roundToInt()}°",
                    style = MaterialTheme.typography.bodyMedium
                )
                HueSlider(hue = hue, onChange = { hue = it })
                Text(
                    "饱和度 ${(sat * 100).roundToInt()}%",
                    style = MaterialTheme.typography.bodyMedium
                )
                Slider(
                    value = sat,
                    onValueChange = { sat = it },
                    valueRange = 0f..1f
                )
                Text(
                    "明度 ${(value * 100).roundToInt()}%",
                    style = MaterialTheme.typography.bodyMedium
                )
                Slider(
                    value = value,
                    onValueChange = { value = it },
                    valueRange = 0.05f..1f
                )
                Text(
                    "#%06X".format(preview.toArgb() and 0xFFFFFF),
                    style = MaterialTheme.typography.labelLarge
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(preview) }) {
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(4.dp))
                Text("使用此颜色")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("取消") }
        }
    )
}

@Composable
private fun HueSlider(hue: Float, onChange: (Float) -> Unit) {
    val spectrum = remember {
        Brush.horizontalGradient(
            listOf(
                Color(0xFFFF0000), Color(0xFFFFFF00), Color(0xFF00FF00),
                Color(0xFF00FFFF), Color(0xFF0000FF), Color(0xFFFF00FF), Color(0xFFFF0000)
            )
        )
    }
    Column {
        Box(
            Modifier
                .fillMaxWidth()
                .height(14.dp)
                .clip(RoundedCornerShape(7.dp))
                .background(spectrum)
        )
        Slider(
            value = hue,
            onValueChange = onChange,
            valueRange = 0f..360f
        )
    }
}

private fun colorsNearlyEqual(a: Color, b: Color): Boolean {
    return a.toArgb() == b.toArgb()
}
