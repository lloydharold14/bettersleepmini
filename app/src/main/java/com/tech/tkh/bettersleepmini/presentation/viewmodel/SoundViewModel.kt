package com.tech.tkh.bettersleepmini.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tech.tkh.bettersleepmini.domain.model.Sound
import com.tech.tkh.bettersleepmini.domain.usecase.ClearSoundUseCase
import com.tech.tkh.bettersleepmini.domain.usecase.GetSoundUseCase
import com.tech.tkh.bettersleepmini.domain.usecase.ToggleSoundUseCase
import com.tech.tkh.bettersleepmini.presentation.player.AudioPlayerManager
import com.tech.tkh.bettersleepmini.presentation.state.SoundIntent
import com.tech.tkh.bettersleepmini.presentation.state.SoundUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SoundViewModel @Inject constructor(
    private val toggleSoundUseCase: ToggleSoundUseCase,
    private val getSoundUseCase: GetSoundUseCase,
    private val clearSoundUseCase: ClearSoundUseCase,
    private val audioPlayerManager: AudioPlayerManager
) : ViewModel() {

    private val _eventFlow = MutableSharedFlow<String>()
    val eventFlow: SharedFlow<String> = _eventFlow.asSharedFlow()

    private val _uiState = MutableStateFlow(SoundUiState())
    val uiState: StateFlow<SoundUiState> = _uiState

    fun onIntent(intent: SoundIntent) {
        when (intent) {
            is SoundIntent.ToggleSound -> handleToggleSound(intent.sound)
            SoundIntent.PlayPauseAll -> handlePlayPause()
            SoundIntent.Clear -> handleClear()
        }
    }

    private fun handleToggleSound(sound: Sound) {
        viewModelScope.launch {
            val result = toggleSoundUseCase.invoke(sound, _uiState.value.sounds)

            result.fold(
                onSuccess = { updated ->
                    val isAnySelected = updated.any { it.isSelected }

                    _uiState.update {
                        it.copy(
                            sounds = updated,
                            isPlaying = isAnySelected
                        )
                    }

                    val updatedSound = updated.find { it.id == sound.id }
                    if (updatedSound != null) {
                        if (updatedSound.isSelected) {
                            audioPlayerManager.playSingleSound(updatedSound)
                        } else {
                            audioPlayerManager.stopSound(updatedSound)
                        }
                    }
                },
                onFailure = { exception ->
                    showToast(message = exception.message)

                }
            )
        }
    }

    private fun handlePlayPause() {
        val currentPlaying = _uiState.value.isPlaying
        if (currentPlaying) {
            audioPlayerManager.pauseAll()
        } else {
            audioPlayerManager.resumeAll()
        }

        _uiState.update { it.copy(isPlaying = !currentPlaying) }
    }

    private fun handleClear() {
        viewModelScope.launch {
            val cleared = _uiState.value.sounds.map { it.copy(isSelected = false) }
            audioPlayerManager.stopAll()
            clearSoundUseCase.invoke(cleared)
            _uiState.update {
                it.copy(
                    sounds = cleared,
                    isPlaying = false
                )
            }
        }
    }

     suspend fun loadSounds() {
        val result = getSoundUseCase.invoke()
        result.fold(
            onSuccess = { sounds ->
                _uiState.update { it.copy(sounds = sounds) }
            },
            onFailure = { exception ->
                showToast(exception.message)
            }
        )
    }

    fun showToast(message: String?) {
        viewModelScope.launch {
            message?.let { _eventFlow.emit(it) }
        }
    }
}