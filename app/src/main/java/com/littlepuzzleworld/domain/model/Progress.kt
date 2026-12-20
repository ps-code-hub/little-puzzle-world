package com.littlepuzzleworld.domain.model

data class Progress(
    val pictureId: String,
    val pictureName: String,
    val category: String,
    val difficulty: String,
    var piecesPlaced: Int = 0,
    var totalPieces: Int = 0,
    var completed: Boolean = false,
    var lastAttemptedAt: Long = System.currentTimeMillis(),
    val timeTakenSeconds: Long = 0
)
