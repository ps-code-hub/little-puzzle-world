package com.littlepuzzleworld.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.littlepuzzleworld.domain.repository.PictureRepository
import com.littlepuzzleworld.domain.model.Picture

class PuzzleViewModel(private val repository: PictureRepository) : ViewModel() {

    fun getPictureById(id: String): Picture? =
        repository.getPictureById(id)
}
