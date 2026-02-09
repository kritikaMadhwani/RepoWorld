package com.madhwanikritika.repoworld.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.madhwanikritika.repoworld.repository.HomeRepository
import com.madhwanikritika.repoworld.ui.uistates.HomeUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class HomeViewModel(
    private val repository: HomeRepository = HomeRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUIState())
    val uiState: StateFlow<HomeUIState> = _uiState


    fun fetchSearchResults(query: String) {
        viewModelScope.launch {
            _uiState.value = HomeUIState(isLoading = true)

            try{
                val userProfile = repository.getUserProfile(query)

                val userRepositories = repository.getUserRepositories(query)
                _uiState.value = HomeUIState(userProfile = userProfile, userRepositories = userRepositories)

            } catch (e: Exception) {
                _uiState.value = HomeUIState(error = e.message)
            }
        }
    }
}