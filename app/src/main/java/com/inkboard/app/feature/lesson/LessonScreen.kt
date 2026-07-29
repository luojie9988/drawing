package com.inkboard.app.feature.lesson

import android.app.Application
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.inkboard.app.domain.lesson.Lesson
import com.inkboard.app.domain.lesson.LessonCategory
import com.inkboard.app.domain.lesson.LessonType
import com.inkboard.app.feature.theme.InkGreen
import com.inkboard.app.feature.theme.InkMuted
import com.inkboard.app.feature.theme.InkText
import com.inkboard.app.feature.theme.Paper
import com.inkboard.app.feature.theme.PaperDark
import com.inkboard.app.inkBoard
import kotlinx.coroutines.launch

@Composable
fun LessonScreen(
    onBack: () -> Unit,
    onStartLesson: (projectId: String, lessonId: String) -> Unit
) {
    val app = LocalContext.current.applicationContext as Application
    val lessons = remember { app.inkBoard.lessonRepository.all() }
    var selectedCategory by remember {
        mutableStateOf(
            LessonCategory.entries.firstOrNull { cat -> lessons.any { it.category == cat } }
                ?: LessonCategory.SKETCH
        )
    }
    var selectedType by remember { mutableStateOf<LessonType?>(null) }
    val scope = rememberCoroutineScope()
    val config = LocalConfiguration.current
    val landscape = config.screenWidthDp > config.screenHeightDp
    val columns = when {
        landscape && config.screenWidthDp >= 1000 -> 3
        landscape -> 2
        config.screenWidthDp >= 900 -> 3
        else -> 2
    }

    val filtered = remember(lessons, selectedCategory, selectedType) {
        lessons.filter { lesson ->
            val catOk = lesson.category == selectedCategory
            val typeOk = selectedType == null || lesson.type == selectedType
            catOk && typeOk
        }
    }

    val categoryCounts = remember(lessons) {
        LessonCategory.entries.associateWith { cat ->
            lessons.count { it.category == cat }
        }
    }

    val onLessonClick: (Lesson) -> Unit = { lesson ->
        scope.launch {
            val (doc, _) = app.inkBoard.lessonRepository.createDocumentForLesson(lesson)
            val id = app.inkBoard.projectRepository.createFromLesson(
                name = "课：${lesson.title}",
                document = doc,
                lessonId = lesson.id
            )
            onStartLesson(id, lesson.id)
        }
    }

    if (landscape) {
        LandscapeLessonLayout(
            onBack = onBack,
            selectedCategory = selectedCategory,
            selectedType = selectedType,
            filteredCount = filtered.size,
            categoryCounts = categoryCounts,
            lessons = lessons,
            filtered = filtered,
            columns = columns,
            onCategorySelected = {
                selectedCategory = it
                selectedType = null
            },
            onTypeSelected = { type ->
                selectedType = if (selectedType == type) null else type
            },
            onLessonClick = onLessonClick
        )
    } else {
        PortraitLessonLayout(
            onBack = onBack,
            selectedCategory = selectedCategory,
            selectedType = selectedType,
            filteredCount = filtered.size,
            categoryCounts = categoryCounts,
            lessons = lessons,
            filtered = filtered,
            columns = columns,
            onCategorySelected = {
                selectedCategory = it
                selectedType = null
            },
            onTypeSelected = { type ->
                selectedType = if (selectedType == type) null else type
            },
            onLessonClick = onLessonClick
        )
    }
}

@Composable
private fun LandscapeLessonLayout(
    onBack: () -> Unit,
    selectedCategory: LessonCategory,
    selectedType: LessonType?,
    filteredCount: Int,
    categoryCounts: Map<LessonCategory, Int>,
    lessons: List<Lesson>,
    filtered: List<Lesson>,
    columns: Int,
    onCategorySelected: (LessonCategory) -> Unit,
    onTypeSelected: (LessonType) -> Unit,
    onLessonClick: (Lesson) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(
            modifier = Modifier
                .width(200.dp)
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "返回")
                }
                Column {
                    Text("学堂", style = MaterialTheme.typography.titleLarge, color = InkGreen)
                    Text(
                        "$filteredCount 课",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkMuted
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("主题", style = MaterialTheme.typography.labelMedium, color = InkMuted)
            Spacer(modifier = Modifier.height(4.dp))
            categoryCounts.forEach { (cat, count) ->
                if (count == 0) return@forEach
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { onCategorySelected(cat) },
                    label = { Text("${cat.label} $count") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = categoryChipColors(selectedCategory == cat)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text("类型", style = MaterialTheme.typography.labelMedium, color = InkMuted)
            Spacer(modifier = Modifier.height(4.dp))
            LessonType.entries.forEach { type ->
                val typeCount = lessons.count {
                    it.category == selectedCategory && it.type == type
                }
                if (typeCount == 0) return@forEach
                FilterChip(
                    selected = selectedType == type,
                    onClick = { onTypeSelected(type) },
                    label = { Text("${typeLabel(type)} $typeCount") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = typeChipColors(selectedType == type)
                )
            }
        }
        LessonGrid(
            filtered = filtered,
            columns = columns,
            onLessonClick = onLessonClick,
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        )
    }
}

@Composable
private fun PortraitLessonLayout(
    onBack: () -> Unit,
    selectedCategory: LessonCategory,
    selectedType: LessonType?,
    filteredCount: Int,
    categoryCounts: Map<LessonCategory, Int>,
    lessons: List<Lesson>,
    filtered: List<Lesson>,
    columns: Int,
    onCategorySelected: (LessonCategory) -> Unit,
    onTypeSelected: (LessonType) -> Unit,
    onLessonClick: (Lesson) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "返回")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("学堂", style = MaterialTheme.typography.headlineMedium, color = InkGreen)
                Text(
                    "${selectedCategory.label} · $filteredCount 课" +
                        (selectedType?.let { " · ${typeLabel(it)}" } ?: ""),
                    color = InkMuted
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            categoryCounts.forEach { (cat, count) ->
                if (count == 0) return@forEach
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { onCategorySelected(cat) },
                    label = { Text("${cat.label} $count") },
                    colors = categoryChipColors(selectedCategory == cat)
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            LessonType.entries.forEach { type ->
                val typeCount = lessons.count {
                    it.category == selectedCategory && it.type == type
                }
                if (typeCount == 0) return@forEach
                FilterChip(
                    selected = selectedType == type,
                    onClick = { onTypeSelected(type) },
                    label = { Text("${typeLabel(type)} $typeCount") },
                    colors = typeChipColors(selectedType == type)
                )
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        LessonGrid(
            filtered = filtered,
            columns = columns,
            onLessonClick = onLessonClick,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        )
    }
}

@Composable
private fun LessonGrid(
    filtered: List<Lesson>,
    columns: Int,
    onLessonClick: (Lesson) -> Unit,
    modifier: Modifier = Modifier
) {
    if (filtered.isEmpty()) {
        Box(modifier = modifier, contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("这个分类暂时没有课程", color = InkMuted)
                Text("换一个分类试试吧", color = InkMuted)
            }
        }
    } else {
        LazyVerticalGrid(
            columns = GridCells.Fixed(columns),
            contentPadding = PaddingValues(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = modifier
        ) {
            items(filtered, key = { it.id }) { lesson ->
                LessonCard(lesson = lesson) { onLessonClick(lesson) }
            }
        }
    }
}

@Composable
private fun categoryChipColors(selected: Boolean) = FilterChipDefaults.filterChipColors(
    selectedContainerColor = InkGreen,
    selectedLabelColor = Color.White,
    containerColor = PaperDark,
    labelColor = InkText
)

@Composable
private fun typeChipColors(selected: Boolean) = FilterChipDefaults.filterChipColors(
    selectedContainerColor = InkGreen.copy(alpha = 0.85f),
    selectedLabelColor = Color.White,
    containerColor = PaperDark,
    labelColor = InkText
)

@Composable
private fun LessonCard(lesson: Lesson, onClick: () -> Unit) {
    val app = LocalContext.current.applicationContext as Application
    val cover = remember(lesson.id) {
        app.inkBoard.lessonRepository.coverBitmap(lesson, 640)
    }
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Paper),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Column {
            Image(
                bitmap = cover.asImageBitmap(),
                contentDescription = lesson.title,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.1f)
                    .background(ColorLessonBg(lesson.type))
                    .padding(12.dp)
            )
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    "${lesson.category.label} · ${typeLabel(lesson.type)}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkGreen
                )
                Text(lesson.title, style = MaterialTheme.typography.titleLarge)
                Text(lesson.description, style = MaterialTheme.typography.bodyMedium, maxLines = 2)
                val stars = lesson.difficulty.coerceIn(1, 5)
                Text("${levelLabel(stars)}  ${"★".repeat(stars)}${"☆".repeat(5 - stars)}")
            }
        }
    }
}

private fun levelLabel(difficulty: Int): String = when {
    difficulty <= 1 -> "初级"
    difficulty <= 3 -> "中级"
    else -> "高级"
}

private fun typeLabel(type: LessonType): String = when (type) {
    LessonType.COLORING -> "涂色本"
    LessonType.TRACING -> "描摹临摹"
    LessonType.STEP_BY_STEP -> "分步示范"
}

@Composable
private fun ColorLessonBg(type: LessonType) = when (type) {
    LessonType.COLORING -> Color(0xFFFFF1D6)
    LessonType.TRACING -> Color(0xFFE3F0EA)
    LessonType.STEP_BY_STEP -> Color(0xFFE7EEF8)
}
