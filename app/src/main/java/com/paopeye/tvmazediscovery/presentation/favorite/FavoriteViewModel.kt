package com.paopeye.tvmazediscovery.presentation.favorite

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
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoriteViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(FavoriteUiState())
    val uiState = _uiState.asStateFlow()

    init {
        observeFavoriteShows()
    }

    fun onEvent(event: FavoriteUiEvent) {
        when (event) {
            FavoriteUiEvent.OnRetry -> observeFavoriteShows()
            is FavoriteUiEvent.OnShowErrorDialog -> onShowErrorDialog(event.isShow)
            is FavoriteUiEvent.OnDeleteFavoriteMovie -> onDeleteFavoriteMovie(event.movie)
        }
    }

    private fun onDeleteFavoriteMovie(movie: Movie) {
        viewModelScope.launch {
            repository.deleteFavoriteMovie(movie.identifier)
        }
    }

    private fun onShowErrorDialog(isShow: Boolean) {
        _uiState.update { it.copy(isShowErrorDialog = isShow) }
    }

    private fun observeFavoriteShows() {
        viewModelScope.launch {
            repository.getFavoriteMovies().collect { result ->
                when (result) {
                    is ResultState.Success -> {
                        if (result.data.isEmpty()) {
                            _uiState.update {
                                it.copy(
                                    content = UiState.Empty
                                )
                            }
                            return@collect
                        }
                        _uiState.update {
                            it.copy(
                                content = UiState.Success(result.data)
                            )
                        }
                    }

                    is ResultState.Error -> {
                        _uiState.update {
                            it.copy(
                                isShowErrorDialog = true,
                                content =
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
}