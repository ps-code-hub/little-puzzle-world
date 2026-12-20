package com.littlepuzzleworld.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.littlepuzzleworld.domain.repository.PictureRepository
import com.littlepuzzleworld.domain.model.Picture
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CategoriesViewModel(private val repository: PictureRepository) : ViewModel() {

    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>> = _categories

    private val _pictures = MutableStateFlow<List<Picture>>(emptyList())
    val pictures: StateFlow<List<Picture>> = _pictures

    private val _selectedCategory = MutableStateFlow<String?>(null)
    val selectedCategory: StateFlow<String?> = _selectedCategory

    init {
        val cats = repository.getAllPictures().map { it.category }.distinct()
        _categories.value = cats
    }

    fun selectCategory(category: String) {
        _selectedCategory.value = category
        _pictures.value = repository.getPicturesByCategory(category)
    }

    fun getPictureCount(category: String): Int =
        repository.getPicturesByCategory(category).size
}
