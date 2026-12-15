package com.paopeye.tvmazediscovery.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.paopeye.tvmazediscovery.domain.repository.MovieRepository
import com.paopeye.tvmazediscovery.domain.resultstate.ResultState
import com.paopeye.tvmazediscovery.kit.constant.getCustomMessage
import com.paopeye.tvmazediscovery.kit.constant.messageRes
import com.paopeye.tvmazediscovery.presentation.base.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val movieRepository: MovieRepository
) : ViewModel() {
    private val retryTick = MutableStateFlow(0)
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()


    fun onEvent(event: HomeUiEvent) {
        when (event) {
            is HomeUiEvent.OnClickMovie -> {}
            is HomeUiEvent.OnChangeQuery -> onChangeQuery(event.query)
            HomeUiEvent.OnRetry -> onRetry()
            is HomeUiEvent.OnShowErrorDialog -> onShowErrorDialog(event.isShow)
        }
    }

    init {
        observeSearchQuery()
    }

    private fun onRetry() {
        retryTick.update { it + 1 }
    }

    private fun onShowErrorDialog(isShow: Boolean) {
        _uiState.update { it.copy(isShowErrorDialog = isShow) }
    }

    private fun onChangeQuery(query: String) {
        _uiState.update { it.copy(query = query) }
    }

    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    private fun observeSearchQuery() {
        viewModelScope.launch {
            combine(
                _uiState
                    .map { it.query }
                    .distinctUntilChanged()
                    .debounce { query -> if (query.isBlank()) 0L else 500L }
                    .distinctUntilChanged(),
                retryTick,
            ) { query, _ -> query }
                .flatMapLatest { query ->
                    if (query.isBlank()) loadMovies() else searchMovies(query)
                }
                .collect { content ->
                    _uiState.update { it.copy(content = content) }
                }
        }
    }

    private fun loadMovies() = flow {
        val cached = uiState.value.movies
        if (cached.isNotEmpty()) {
            emit(UiState.Success(cached))
            return@flow
        }
        emit(UiState.Loading)
        when (val result = movieRepository.getMovieList()) {
            is ResultState.Success -> {
                if (result.data.isEmpty()) {
                    emit(UiState.Empty)
                } else {
                    _uiState.update { it.copy(movies = result.data) }
                    emit(UiState.Success(result.data))
                }
            }

            is ResultState.Error -> {
                _uiState.update { it.copy(isShowErrorDialog = true) }
                emit(
                    UiState.Error(
                        messageRes = result.errorMessage.messageRes(),
                        message = getCustomMessage(result.errorMessage)
                    )
                )
            }
        }
    }

    private fun searchMovies(query: String) = flow {
        emit(UiState.Loading)
        when (val result = movieRepository.searchMovie(query)) {
            is ResultState.Success -> emit(
                if (result.data.isEmpty()) UiState.Empty else UiState.Success(result.data)
            )

            is ResultState.Error -> {
                _uiState.update { it.copy(isShowErrorDialog = true) }
                emit(
                    UiState.Error(
                        messageRes = result.errorMessage.messageRes(),
                        message = getCustomMessage(result.errorMessage)
                    )
                )
            }
        }
    }
}
