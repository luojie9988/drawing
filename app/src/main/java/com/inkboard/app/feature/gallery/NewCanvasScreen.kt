package com.inkboard.app.feature.gallery

import android.app.Application
import android.graphics.Bitmap
import android.graphics.Color as AndroidColor
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.inkboard.app.feature.theme.InkGreen
import com.inkboard.app.feature.theme.InkMuted
import com.inkboard.app.feature.theme.Paper
import com.inkboard.app.feature.theme.PanelBg
import com.inkboard.app.inkBoard
import com.inkboard.app.util.ImageLoader
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private data class CanvasPreset(val name: String, val width: Int, val height: Int)

@Composable
fun NewCanvasScreen(
    onBack: () -> Unit,
    onCreated: (String) -> Unit
) {
    val app = LocalContext.current.applicationContext as Application
    val scope = rememberCoroutineScope()
    val presets = listOf(
        CanvasPreset("方形 1:1", 1600, 1600),
        CanvasPreset("横向 16:9", 1920, 1080),
        CanvasPreset("竖向 A4", 1240, 1754),
        CanvasPreset("平板常用", 2048, 1536)
    )
    var selected by remember { mutableIntStateOf(0) }
    var name by remember { mutableStateOf("我的画板") }
    var bgIndex by remember { mutableIntStateOf(0) }
    val backgrounds = listOf(
        AndroidColor.WHITE to "白色",
        AndroidColor.rgb(245, 245, 245) to "浅灰",
        AndroidColor.rgb(255, 248, 230) to "米黄",
        AndroidColor.rgb(230, 242, 255) to "淡蓝"
    )
    var bgImage by remember { mutableStateOf<Bitmap?>(null) }
    var creating by remember { mutableStateOf(false) }

    val pickImage = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            val preset = presets[selected]
            val decoded = withContext(Dispatchers.IO) {
                ImageLoader.decodeUri(app, uri, preset.width, preset.height)
            }
            bgImage?.recycle()
            bgImage = decoded
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper)
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "返回")
            }
            Text("新建画板", style = MaterialTheme.typography.headlineMedium)
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(vertical = 12.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("名称") },
                singleLine = true,
                modifier = Modifier
                    .widthIn(max = 420.dp)
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("画布尺寸", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                presets.forEachIndexed { index, preset ->
                    val selectedBg = if (selected == index) InkGreen.copy(0.15f) else PanelBg
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(selectedBg)
                            .border(
                                width = if (selected == index) 2.dp else 1.dp,
                                color = if (selected == index) InkGreen else Color(0xFFE8C4B8),
                                shape = RoundedCornerShape(16.dp)
                            )
                            .clickable { selected = index }
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        Text(preset.name, style = MaterialTheme.typography.titleMedium)
                        Text("${preset.width} × ${preset.height}", color = Color(0xFF6B6258))
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("背景颜色", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                backgrounds.forEachIndexed { index, (color, label) ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(Color(color))
                                .border(
                                    width = if (bgIndex == index && bgImage == null) 3.dp else 1.dp,
                                    color = if (bgIndex == index && bgImage == null) {
                                        InkGreen
                                    } else {
                                        Color(0xFFD4A090)
                                    },
                                    shape = CircleShape
                                )
                                .clickable {
                                    bgImage?.recycle()
                                    bgImage = null
                                    bgIndex = index
                                }
                        )
                        Text(label, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("背景图片", style = MaterialTheme.typography.titleLarge)
            Text("可选：从相册选一张图铺满画布", color = InkMuted)
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        pickImage.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    }
                ) {
                    Icon(Icons.Default.Image, contentDescription = null)
                    Spacer(modifier = Modifier.size(8.dp))
                    Text(if (bgImage == null) "从本地选图" else "更换图片")
                }
                if (bgImage != null) {
                    OutlinedButton(
                        onClick = {
                            bgImage?.recycle()
                            bgImage = null
                        }
                    ) {
                        Icon(Icons.Default.Close, contentDescription = null)
                        Spacer(modifier = Modifier.size(8.dp))
                        Text("清除图片")
                    }
                }
            }
            bgImage?.let { bmp ->
                Spacer(modifier = Modifier.height(12.dp))
                Image(
                    bitmap = bmp.asImageBitmap(),
                    contentDescription = "背景预览",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .border(1.dp, Color(0xFFE8C4B8), RoundedCornerShape(14.dp))
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        Button(
            enabled = !creating,
            onClick = {
                creating = true
                val preset = presets[selected]
                val imageCopy = bgImage?.let {
                    if (!it.isRecycled) it.copy(it.config ?: Bitmap.Config.ARGB_8888, false) else null
                }
                scope.launch {
                    val id = app.inkBoard.projectRepository.createBlank(
                        name = name.ifBlank { "我的画板" },
                        width = preset.width,
                        height = preset.height,
                        backgroundColor = backgrounds[bgIndex].first,
                        backgroundImage = imageCopy
                    )
                    imageCopy?.recycle()
                    onCreated(id)
                }
            },
            modifier = Modifier
                .height(52.dp)
                .widthIn(min = 180.dp)
        ) {
            Text(
                if (creating) "创建中…" else "开始画画",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
