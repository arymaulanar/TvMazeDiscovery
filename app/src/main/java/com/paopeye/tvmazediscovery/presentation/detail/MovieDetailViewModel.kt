package com.paopeye.tvmazediscovery.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.paopeye.tvmazediscovery.domain.repository.MovieRepository
import com.paopeye.tvmazediscovery.domain.resultstate.ResultState
import com.paopeye.tvmazediscovery.kit.constant.getCustomMessage
import com.paopeye.tvmazediscovery.kit.constant.messageRes
import com.paopeye.tvmazediscovery.presentation.base.UiState
import com.paopeye.tvmazediscovery.presentation.home.HomeUiEvent
import com.paopeye.tvmazediscovery.presentation.navigation.Detail
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val movieRepository: MovieRepository
) : ViewModel() {
    private val args = savedStateHandle.toRoute<Detail>()
    private val _uiState: MutableStateFlow<MovieDetailUiState> =
        MutableStateFlow(MovieDetailUiState())
    val uiState = _uiState.asStateFlow()

    init {
        _uiState.update { it.copy(movieIdentifier = args.movieId) }
        onGetMovieDetail(args.movieId)
    }

    fun onEvent(event: MovieDetailUiEvent) {
        when (event) {
            is MovieDetailUiEvent.OnClickAddFavorite -> {}
            is MovieDetailUiEvent.OnShowErrorDialog -> _uiState.update { it.copy(isShowErrorDialog = event.isShow) }
            MovieDetailUiEvent.OnRetry -> onGetMovieDetail(args.movieId)
        }
    }

    private fun onGetMovieDetail(movieId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(movie = UiState.Loading) }

            when (val result = movieRepository.getMovieDetail(movieId)) {
                is ResultState.Success -> {
                    _uiState.update { it.copy(movie = UiState.Success(result.data)) }
                }

                is ResultState.Error -> {
                    _uiState.update {
                        it.copy(
                            isShowErrorDialog = true,
                            movie =
                                UiState.Error(
                                    messageRes = result.errorMessage.messageRes(),
                                    message = getCustomMessage(result.errorMessage)
                                )
                        )
                    }
                }
            }
        }
    }
}