package com.skillclubacademy.ui.gallery

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.skillclubacademy.data.repository.GalleryRepository
import com.skillclubacademy.data.repository.NoInternetException
import com.skillclubacademy.util.NetworkMonitor
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class GalleryUiState(
    val isLoading: Boolean = true,
    val isOnline: Boolean = true,
    val images: List<String> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class GalleryViewModel @Inject constructor(
    private val galleryRepository: GalleryRepository,
    private val networkMonitor: NetworkMonitor
) : ViewModel() {

    private val _uiState = MutableStateFlow(GalleryUiState())
    val uiState: StateFlow<GalleryUiState> = _uiState.asStateFlow()

    init {
        observeNetwork()
        loadGallery()
    }

    private fun observeNetwork() {
        viewModelScope.launch {
            networkMonitor.isOnlineFlow.collect { online ->
                _uiState.update { it.copy(isOnline = online) }
            }
        }
    }

    fun loadGallery() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            galleryRepository.fetchGalleryImages()
                .onSuccess { images ->
                    _uiState.update {
                        it.copy(isLoading = false, images = images, error = null)
                    }
                }
                .onFailure { error ->
                    val message = when (error) {
                        is NoInternetException -> "No internet connection. Please check your network and try again."
                        else -> error.message ?: "Failed to load gallery"
                    }
                    _uiState.update {
                        it.copy(isLoading = false, error = message)
                    }
                }
        }
    }
}
