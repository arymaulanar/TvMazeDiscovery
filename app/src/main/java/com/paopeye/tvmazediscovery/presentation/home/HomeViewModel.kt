package com.paopeye.tvmazediscovery.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.paopeye.tvmazediscovery.domain.model.Movie
import com.paopeye.tvmazediscovery.domain.repository.MovieRepository
import com.paopeye.tvmazediscovery.domain.resultstate.ResultState
import com.paopeye.tvmazediscovery.kit.constant.getCustomMessage
import com.paopeye.tvmazediscovery.kit.constant.messageRes
import com.paopeye.tvmazediscovery.presentation.base.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val movieRepository: MovieRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState<List<Movie>>>(UiState.Loading)
    val uiState = _uiState.asStateFlow()
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()


    init {
        onGetMovies()
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }
    private fun onGetMovies() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            when (val result = movieRepository.getMovieList()) {
                is ResultState.Success -> {
                    if (result.data.isEmpty()) {
                        _uiState.value = UiState.Empty
                        return@launch
                    }
                    _uiState.value = UiState.Success(result.data)
                }

                is ResultState.Error -> {
                    _uiState.value = UiState.Error(
                        messageRes = result.errorMessage.messageRes(),
                        message = getCustomMessage(result.errorMessage)
                    )
                }
            }
        }
    }
}
