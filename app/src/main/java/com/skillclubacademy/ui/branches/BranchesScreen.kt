package com.skillclubacademy.ui.branches

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.skillclubacademy.ui.components.BranchCard
import com.skillclubacademy.util.IntentUtils

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun BranchesScreen(
    onBranchDetails: (Int) -> Unit,
    viewModel: BranchesViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        items(uiState.branches, key = { it.id }) { branch ->
            BranchCard(
                branch = branch,
                onViewMap = { IntentUtils.openMaps(context, branch.mapQuery) },
                onDetails = { onBranchDetails(branch.id) },
            )
        }
    }
}
