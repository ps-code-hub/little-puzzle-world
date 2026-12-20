package com.littlepuzzleworld.data.repository

import com.littlepuzzleworld.domain.model.CompletedActivity
import com.littlepuzzleworld.domain.model.Picture
import com.littlepuzzleworld.domain.model.Progress
import com.littlepuzzleworld.domain.repository.PictureRepository

class InMemoryPictureRepository : PictureRepository {

    private val pictures = mutableListOf<Picture>()
    private val completedActivities = mutableListOf<CompletedActivity>()
    private val progressList = mutableListOf<Progress>()

    init {
        pictures.addAll(
            listOf(
                Picture("p1", "Cat", "animals", pieceCount = 4),
                Picture("p2", "Dog", "animals", pieceCount = 4),
                Picture("p3", "Apple", "food", pieceCount = 4),
                Picture("p4", "Ball", "toys", pieceCount = 4),
                Picture("p5", "House", "objects", pieceCount = 6),
                Picture("p6", "Tree", "nature", pieceCount = 6),
            )
        )
    }

    override fun getAllPictures(): List<Picture> = pictures.toList()

    override fun getPicturesByCategory(category: String): List<Picture> =
        pictures.filter { it.category == category }

    override fun getPictureById(id: String): Picture? =
        pictures.find { it.id == id }

    override fun saveCustomPicture(picture: Picture) {
        pictures.add(picture)
    }

    override fun deleteCustomPicture(id: String) {
        pictures.removeAll { it.id == id }
    }

    override fun saveCompletedActivity(activity: CompletedActivity) {
        completedActivities.add(activity)
    }

    override fun getCompletedActivities(): List<CompletedActivity> =
        completedActivities.toList()

    override fun savePuzzleResult(result: Progress) {
        progressList.removeAll { it.pictureId == result.pictureId }
        progressList.add(result)
    }

    override fun getProgress(): List<Progress> = progressList.toList()
}
