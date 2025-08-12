package com.example.composewithpaging3.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.composewithpaging3.domain.model.Article
import com.example.composewithpaging3.domain.usecase.BreakingNewsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BreakingNewsViewModel @Inject constructor(
    private val breakingNewsUseCase: BreakingNewsUseCase
): ViewModel() {

    private var _breakingNewsState =
        MutableStateFlow<PagingData<Article>>(PagingData.Companion.empty())
    val breakingNewsState get() = _breakingNewsState.asStateFlow()

    init {
        getBreakingNews()
    }

    fun getBreakingNews() {
        viewModelScope.launch {
            breakingNewsUseCase()
                .cachedIn(viewModelScope)
                .collectLatest { pagingData ->
                    _breakingNewsState.value = pagingData
                }
        }
    }
}