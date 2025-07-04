package com.tech.tkh.bettersleepmini.data.di

import com.tech.tkh.bettersleepmini.data.repository.SoundRepositoryImpl
import com.tech.tkh.bettersleepmini.domain.repository.SoundRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindSoundRepository(
        impl: SoundRepositoryImpl
    ): SoundRepository
}
