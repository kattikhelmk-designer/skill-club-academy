package com.skillclubacademy.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.skillclubacademy.data.model.AcademyStats
import com.skillclubacademy.data.model.Branch
import com.skillclubacademy.data.model.Course
import com.skillclubacademy.data.model.Testimonial
import com.skillclubacademy.data.repository.HomeRepository
import com.skillclubacademy.util.NetworkMonitor
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false,
    val isOnline: Boolean = true,
    val stats: AcademyStats = AcademyStats(),
    val testimonials: List<Testimonial> = emptyList(),
    val coursesPreview: List<Course> = emptyList(),
    val branchesPreview: List<Branch> = emptyList(),
    val newsletterEmail: String = "",
    val newsletterMessage: String? = null,
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val homeRepository: HomeRepository,
    private val networkMonitor: NetworkMonitor
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        observeNetwork()
        loadHomeData()
    }

    private fun observeNetwork() {
        viewModelScope.launch {
            networkMonitor.isOnlineFlow.collect { online ->
                _uiState.update { it.copy(isOnline = online) }
            }
        }
    }

    fun loadHomeData(refreshing: Boolean = false) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = !refreshing,
                    isRefreshing = refreshing,
                    error = null
                )
            }

            if (!networkMonitor.isOnline()) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        isRefreshing = false,
                        error = "No internet connection. Please check your network and try again."
                    )
                }
                return@launch
            }

            _uiState.update {
                it.copy(
                    isLoading = false,
                    isRefreshing = false,
                    stats = homeRepository.getStats(),
                    testimonials = homeRepository.getTestimonials(),
                    coursesPreview = homeRepository.getCoursesPreview(),
                    branchesPreview = homeRepository.getBranchesPreview()
                )
            }
        }
    }

    fun onNewsletterEmailChange(email: String) {
        _uiState.update { it.copy(newsletterEmail = email, newsletterMessage = null) }
    }

    fun subscribeNewsletter() {
        val email = _uiState.value.newsletterEmail.trim()
        if (email.isBlank() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _uiState.update { it.copy(newsletterMessage = "Please enter a valid email address.") }
            return
        }
        _uiState.update {
            it.copy(newsletterMessage = "Thank you for subscribing! We'll keep you updated.")
        }
    }
}
