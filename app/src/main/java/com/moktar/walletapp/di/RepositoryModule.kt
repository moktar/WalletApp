package com.moktar.walletapp.di

import com.moktar.walletapp.data.repository.DefaultWalletRepository
import com.moktar.walletapp.data.repository.WalletRepository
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
    abstract fun bindWalletRepository(
        repository: DefaultWalletRepository
    ): WalletRepository
}
