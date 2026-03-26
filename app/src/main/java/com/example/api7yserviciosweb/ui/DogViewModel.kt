package com.example.api7yserviciosweb.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.api7yserviciosweb.network.CatApi
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface CatUiState {
    data class Success(val photos: List<String>) : CatUiState
    object Error : CatUiState
    object Loading : CatUiState
}

class CatViewModel : ViewModel() {
    var catUiState: CatUiState by mutableStateOf(CatUiState.Loading)
        private set

    init {
        getCatPhotos()
    }

    fun getCatPhotos() {
        viewModelScope.launch {
            catUiState = CatUiState.Loading
            catUiState = try {
                val result = CatApi.retrofitService.getPhotos()
                CatUiState.Success(result.map { it.url })
            } catch (e: IOException) {
                CatUiState.Error
            } catch (e: Exception) {
                CatUiState.Error
            }
        }
    }
}
