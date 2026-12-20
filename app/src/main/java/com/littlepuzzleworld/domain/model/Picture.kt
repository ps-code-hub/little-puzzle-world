package com.littlepuzzleworld.domain.model

data class Picture(
    val id: String,
    val name: String,
    val category: String,
    val imageResId: Int = 0,
    val pieceCount: Int = 4,
    val isCustom: Boolean = false
)

data class CompletedActivity(
    val id: String,
    val pictureId: String,
    val pictureName: String,
    val category: String,
    val difficulty: String,
    val completedAt: Long = System.currentTimeMillis(),
    val attempts: Int = 1
)

data class PuzzleResult(
    val pictureId: String,
    val pictureName: String,
    val category: String,
    val difficulty: String,
    val piecesPlaced: Int,
    val totalPieces: Int,
    val timeTakenSeconds: Long,
    val completed: Boolean
)
