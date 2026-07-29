package com.inkboard.app.domain.canvas

import android.graphics.Bitmap
import android.graphics.Rect

data class UndoSnapshot(
    val layerId: String,
    val dirtyRect: Rect,
    val before: Bitmap
)

class UndoStack(private val maxSize: Int = 30) {
    private val undo = ArrayDeque<UndoSnapshot>()
    private val redo = ArrayDeque<UndoSnapshot>()

    val canUndo: Boolean get() = undo.isNotEmpty()
    val canRedo: Boolean get() = redo.isNotEmpty()

    fun push(snapshot: UndoSnapshot) {
        undo.addLast(snapshot)
        while (undo.size > maxSize) {
            undo.removeFirst().before.recycle()
        }
        clearRedo()
    }

    fun popUndo(): UndoSnapshot? = if (undo.isNotEmpty()) undo.removeLast() else null

    fun popRedo(): UndoSnapshot? = if (redo.isNotEmpty()) redo.removeLast() else null

    fun pushRedo(snapshot: UndoSnapshot) {
        redo.addLast(snapshot)
    }

    fun pushUndoWithoutClearingRedo(snapshot: UndoSnapshot) {
        undo.addLast(snapshot)
        while (undo.size > maxSize) {
            undo.removeFirst().before.recycle()
        }
    }

    fun clear() {
        undo.forEach { it.before.recycle() }
        redo.forEach { it.before.recycle() }
        undo.clear()
        redo.clear()
    }

    private fun clearRedo() {
        redo.forEach { it.before.recycle() }
        redo.clear()
    }
}
