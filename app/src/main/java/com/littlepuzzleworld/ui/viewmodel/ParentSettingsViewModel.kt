package com.littlepuzzleworld.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.littlepuzzleworld.domain.repository.PictureRepository
import com.littlepuzzleworld.domain.model.CompletedActivity

class ParentSettingsViewModel(private val repository: PictureRepository) : ViewModel() {

    val completedActivities: List<CompletedActivity>
        get() = repository.getCompletedActivities()

    fun clearHistory() {
        // Keep implementation simple for MVP
    }
}
