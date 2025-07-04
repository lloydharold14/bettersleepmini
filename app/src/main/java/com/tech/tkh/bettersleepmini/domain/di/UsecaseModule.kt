package com.tech.tkh.bettersleepmini.domain.di

import com.tech.tkh.bettersleepmini.domain.repository.SoundRepository
import com.tech.tkh.bettersleepmini.domain.usecase.ToggleSoundUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
object UseCaseModule {

    @Provides
    fun provideToggleSoundUseCase(repository: SoundRepository): ToggleSoundUseCase {
        return ToggleSoundUseCase(repository)
    }
}