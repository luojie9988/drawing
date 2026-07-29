package com.inkboard.app.feature.gallery

import android.app.Application
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.inkboard.app.data.project.ProjectSummary
import com.inkboard.app.feature.theme.InkAmber
import com.inkboard.app.feature.theme.InkGreen
import com.inkboard.app.feature.theme.InkMuted
import com.inkboard.app.feature.theme.Paper
import com.inkboard.app.feature.theme.PaperDark
import com.inkboard.app.inkBoard
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class GalleryViewModel(app: Application) : ViewModel() {
    private val repo = app.inkBoard.projectRepository
    val projects = repo.observeProjects()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun rename(id: String, name: String) {
        viewModelScope.launch { repo.rename(id, name) }
    }

    fun delete(id: String) {
        viewModelScope.launch { repo.delete(id) }
    }

    companion object {
        fun factory(app: Application) = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return GalleryViewModel(app) as T
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun GalleryScreen(
    onNewCanvas: () -> Unit,
    onOpenProject: (String) -> Unit,
    onLessons: () -> Unit,
    onSettings: () -> Unit
) {
    val app = LocalContext.current.applicationContext as Application
    val vm: GalleryViewModel = viewModel(factory = GalleryViewModel.factory(app))
    val projects by vm.projects.collectAsState()
    var actionTarget by remember { mutableStateOf<ProjectSummary?>(null) }
    var renameTarget by remember { mutableStateOf<ProjectSummary?>(null) }

    val config = LocalConfiguration.current
    val landscape = config.screenWidthDp > config.screenHeightDp
    val columns = when {
        config.screenWidthDp >= 900 -> 4
        config.screenWidthDp >= 600 -> 3
        else -> 2
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(Paper, PaperDark.copy(alpha = 0.55f), Paper))
            )
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        GalleryHeader(
            landscape = landscape,
            onNewCanvas = onNewCanvas,
            onLessons = onLessons,
            onSettings = onSettings
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (projects.isEmpty()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(PaperDark.copy(alpha = 0.35f)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("还没有作品", style = MaterialTheme.typography.headlineMedium)
                    Text("新建一块画板，或从学堂开始第一课", color = InkMuted)
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Button(onClick = onNewCanvas) { Text("新建画板") }
                        FilledTonalButton(onClick = onLessons) { Text("去学堂") }
                    }
                }
            }
        } else {
            Text(
                "我的作品",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                contentPadding = PaddingValues(bottom = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                items(projects, key = { it.id }) { project ->
                    ProjectCard(
                        project = project,
                        onClick = { onOpenProject(project.id) },
                        onLongClick = { actionTarget = project }
                    )
                }
            }
        }
    }

    actionTarget?.let { target ->
        AlertDialog(
            onDismissRequest = { actionTarget = null },
            title = { Text(target.name) },
            text = { Text("要重命名还是删除这幅作品？") },
            confirmButton = {
                TextButton(onClick = {
                    renameTarget = target
                    actionTarget = null
                }) { Text("重命名") }
            },
            dismissButton = {
                Row {
                    TextButton(onClick = {
                        vm.delete(target.id)
                        actionTarget = null
                    }) { Text("删除", color = MaterialTheme.colorScheme.error) }
                    TextButton(onClick = { actionTarget = null }) { Text("取消") }
                }
            }
        )
    }

    renameTarget?.let { target ->
        var text by remember(target.id) { mutableStateOf(target.name) }
        AlertDialog(
            onDismissRequest = { renameTarget = null },
            title = { Text("重命名") },
            text = {
                OutlinedTextField(value = text, onValueChange = { text = it }, singleLine = true)
            },
            confirmButton = {
                TextButton(onClick = {
                    vm.rename(target.id, text.trim().ifBlank { target.name })
                    renameTarget = null
                }) { Text("保存") }
            },
            dismissButton = {
                TextButton(onClick = { renameTarget = null }) { Text("取消") }
            }
        )
    }
}

@Composable
private fun GalleryHeader(
    landscape: Boolean,
    onNewCanvas: () -> Unit,
    onLessons: () -> Unit,
    onSettings: () -> Unit
) {
    val actions: @Composable () -> Unit = {
        FilledTonalButton(onClick = onLessons, modifier = Modifier.height(48.dp)) {
            Icon(Icons.Default.MenuBook, contentDescription = null)
            Spacer(modifier = Modifier.width(6.dp))
            Text("学堂")
        }
        FilledTonalButton(onClick = onSettings, modifier = Modifier.height(48.dp)) {
            Icon(Icons.Default.Settings, contentDescription = null)
            Spacer(modifier = Modifier.width(6.dp))
            Text("设置")
        }
        Button(onClick = onNewCanvas, modifier = Modifier.height(48.dp)) {
            Icon(Icons.Default.Add, contentDescription = null)
            Spacer(modifier = Modifier.width(6.dp))
            Text("新建画板")
        }
    }

    if (landscape) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "花生画板",
                    style = MaterialTheme.typography.displayLarge,
                    color = InkGreen,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    "在平板上自由画画，也能跟着学堂一步步学",
                    style = MaterialTheme.typography.bodyLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            actions()
        }
    } else {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                "花生画板",
                style = MaterialTheme.typography.headlineMedium.copy(fontSize = 32.sp),
                color = InkGreen
            )
            Text(
                "自由画画，也能跟着学堂学",
                style = MaterialTheme.typography.bodyMedium,
                color = InkMuted
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                actions()
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun ProjectCard(
    project: ProjectSummary,
    onClick: () -> Unit,
    onLongClick: () -> Unit
) {
    val fmt = remember { SimpleDateFormat("MM/dd HH:mm", Locale.getDefault()) }
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Paper),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .combinedClickable(onClick = onClick, onLongClick = onLongClick)
    ) {
        Column {
            AsyncImage(
                model = project.thumbPath,
                contentDescription = project.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.15f)
                    .background(InkAmber.copy(alpha = 0.15f))
            )
            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    project.name,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    fmt.format(Date(project.updatedAt)),
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkMuted
                )
            }
        }
    }
}
