package com.littlepuzzleworld.domain.repository

import com.littlepuzzleworld.domain.model.CompletedActivity
import com.littlepuzzleworld.domain.model.Picture
import com.littlepuzzleworld.domain.model.Progress
import kotlinx.coroutines.flow.Flow

interface PictureRepository {
    fun getAllPictures(): List<Picture>
    fun getPicturesByCategory(category: String): List<Picture>
    fun getPictureById(id: String): Picture?
    fun saveCustomPicture(picture: Picture)
    fun deleteCustomPicture(id: String)
    fun saveCompletedActivity(activity: CompletedActivity)
    fun getCompletedActivities(): List<CompletedActivity>
    fun savePuzzleResult(result: Progress)
    fun getProgress(): List<Progress>
}
