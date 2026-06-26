package com.skillclubacademy.ui.branches

import androidx.lifecycle.ViewModel
import com.skillclubacademy.data.model.Branch
import com.skillclubacademy.data.repository.BranchRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

data class BranchesUiState(
    val branches: List<Branch> = emptyList()
)

@HiltViewModel
class BranchesViewModel @Inject constructor(
    branchRepository: BranchRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        BranchesUiState(branches = branchRepository.getBranches())
    )
    val uiState: StateFlow<BranchesUiState> = _uiState.asStateFlow()
}
