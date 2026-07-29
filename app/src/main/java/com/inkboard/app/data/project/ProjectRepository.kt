package com.inkboard.app.data.project

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import com.google.gson.Gson
import com.inkboard.app.domain.canvas.DrawingDocument
import com.inkboard.app.domain.canvas.Layer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.util.UUID

class ProjectRepository(private val context: Context) {
    private val gson = Gson()
    private val dao = AppDatabase.get(context).projectDao()
    private val rootDir: File
        get() = File(context.filesDir, "projects").also { it.mkdirs() }

    fun observeProjects(): Flow<List<ProjectSummary>> {
        return dao.observeAll().map { list ->
            list.map {
                ProjectSummary(
                    id = it.id,
                    name = it.name,
                    width = it.width,
                    height = it.height,
                    updatedAt = it.updatedAt,
                    createdAt = it.createdAt,
                    thumbPath = it.thumbPath,
                    lessonId = it.lessonId
                )
            }
        }
    }

    suspend fun createBlank(
        name: String,
        width: Int,
        height: Int,
        backgroundColor: Int = Color.WHITE,
        backgroundImage: Bitmap? = null
    ): String = withContext(Dispatchers.IO) {
        val id = UUID.randomUUID().toString()
        val doc = DrawingDocument(width, height, backgroundColor)
        if (backgroundImage != null && !backgroundImage.isRecycled) {
            doc.setBackgroundImage(backgroundImage, backgroundColor)
            doc.clearUndo()
        }
        saveDocument(
            id = id,
            name = name,
            document = doc,
            lessonId = null,
            lessonStep = 0,
            showReference = true,
            createdAt = System.currentTimeMillis()
        )
        id
    }

    suspend fun createFromLesson(
        name: String,
        document: DrawingDocument,
        lessonId: String
    ): String = withContext(Dispatchers.IO) {
        val id = UUID.randomUUID().toString()
        saveDocument(
            id = id,
            name = name,
            document = document,
            lessonId = lessonId,
            lessonStep = 0,
            showReference = true,
            createdAt = System.currentTimeMillis()
        )
        id
    }

    suspend fun loadDocument(id: String): Pair<ProjectFile, DrawingDocument>? =
        withContext(Dispatchers.IO) {
            val dir = File(rootDir, id)
            val metaFile = File(dir, "project.json")
            if (!metaFile.exists()) return@withContext null
            val project = gson.fromJson(metaFile.readText(), ProjectFile::class.java)
            val layers = project.layers.map { meta ->
                val bmpFile = File(dir, "layers/${meta.fileName}")
                val bitmap = BitmapFactory.decodeFile(bmpFile.absolutePath)
                    ?.copy(Bitmap.Config.ARGB_8888, true)
                    ?: Bitmap.createBitmap(project.width, project.height, Bitmap.Config.ARGB_8888)
                Layer(
                    id = meta.id,
                    name = meta.name,
                    bitmap = bitmap,
                    isVisible = meta.isVisible,
                    isLocked = meta.isLocked,
                    opacity = meta.opacity,
                    isBackground = meta.isBackground
                )
            }
            val doc = DrawingDocument(
                width = project.width,
                height = project.height,
                initialLayers = layers
            )
            doc.setActiveLayer(project.activeLayerId)
            project to doc
        }

    suspend fun saveDocument(
        id: String,
        name: String,
        document: DrawingDocument,
        lessonId: String?,
        lessonStep: Int,
        showReference: Boolean,
        createdAt: Long? = null
    ) = withContext(Dispatchers.IO) {
        val dir = File(rootDir, id).also { it.mkdirs() }
        val layersDir = File(dir, "layers").also {
            it.mkdirs()
            it.listFiles()?.forEach { f -> f.delete() }
        }

        val layerMetas = document.layers.mapIndexed { index, layer ->
            val fileName = "layer_$index.png"
            FileOutputStream(File(layersDir, fileName)).use { out ->
                layer.bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
            }
            LayerMeta(
                id = layer.id,
                name = layer.name,
                fileName = fileName,
                isVisible = layer.isVisible,
                isLocked = layer.isLocked,
                opacity = layer.opacity,
                isBackground = layer.isBackground
            )
        }

        val now = System.currentTimeMillis()
        val existing = dao.getById(id)
        val project = ProjectFile(
            id = id,
            name = name,
            width = document.width,
            height = document.height,
            backgroundColor = Color.WHITE,
            createdAt = createdAt ?: existing?.createdAt ?: now,
            updatedAt = now,
            activeLayerId = document.activeLayerId,
            layers = layerMetas,
            lessonId = lessonId,
            lessonStep = lessonStep,
            showReference = showReference
        )
        File(dir, "project.json").writeText(gson.toJson(project))

        val thumb = createThumbnail(document)
        val thumbFile = File(dir, "thumb.jpg")
        FileOutputStream(thumbFile).use { out ->
            thumb.compress(Bitmap.CompressFormat.JPEG, 85, out)
        }
        thumb.recycle()

        dao.upsert(
            ProjectEntity(
                id = id,
                name = name,
                width = document.width,
                height = document.height,
                updatedAt = now,
                createdAt = project.createdAt,
                thumbPath = thumbFile.absolutePath,
                lessonId = lessonId
            )
        )
    }

    suspend fun rename(id: String, name: String) = withContext(Dispatchers.IO) {
        val now = System.currentTimeMillis()
        dao.rename(id, name, now)
        val dir = File(rootDir, id)
        val metaFile = File(dir, "project.json")
        if (metaFile.exists()) {
            val project = gson.fromJson(metaFile.readText(), ProjectFile::class.java)
            metaFile.writeText(gson.toJson(project.copy(name = name, updatedAt = now)))
        }
    }

    suspend fun delete(id: String) = withContext(Dispatchers.IO) {
        dao.delete(id)
        File(rootDir, id).deleteRecursively()
    }

    suspend fun exportToGallery(document: DrawingDocument, displayName: String): Boolean =
        withContext(Dispatchers.IO) {
            val bitmap = document.composite()
            try {
                val resolver = context.contentResolver
                val fileName = "${displayName}_${System.currentTimeMillis()}.png"
                val values = ContentValues().apply {
                    put(MediaStore.Images.Media.DISPLAY_NAME, fileName)
                    put(MediaStore.Images.Media.MIME_TYPE, "image/png")
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/花生画板")
                        put(MediaStore.Images.Media.IS_PENDING, 1)
                    }
                }
                val uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
                    ?: return@withContext false
                resolver.openOutputStream(uri)?.use { out ->
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
                } ?: return@withContext false
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    values.clear()
                    values.put(MediaStore.Images.Media.IS_PENDING, 0)
                    resolver.update(uri, values, null, null)
                }
                true
            } finally {
                bitmap.recycle()
            }
        }

    private fun createThumbnail(document: DrawingDocument): Bitmap {
        val src = document.composite()
        val maxSide = 512
        val scale = maxSide.toFloat() / maxOf(src.width, src.height)
        val w = (src.width * scale).toInt().coerceAtLeast(1)
        val h = (src.height * scale).toInt().coerceAtLeast(1)
        val thumb = Bitmap.createScaledBitmap(src, w, h, true)
        if (thumb !== src) src.recycle()
        return thumb
    }
}
