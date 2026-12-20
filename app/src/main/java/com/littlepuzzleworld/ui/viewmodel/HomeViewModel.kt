package com.littlepuzzleworld.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.littlepuzzleworld.domain.repository.PictureRepository
import com.littlepuzzleworld.domain.model.Picture
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: PictureRepository) : ViewModel() {

    private val _pictures = MutableStateFlow<List<Picture>>(emptyList())
    val pictures: StateFlow<List<Picture>> = _pictures

    fun loadPictures() {
        viewModelScope.launch {
            _pictures.value = repository.getAllPictures()
        }
    }

    fun getPictureCountByCategory(category: String): Int =
        repository.getPicturesByCategory(category).size
}
