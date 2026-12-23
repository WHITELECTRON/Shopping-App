package com.example.shoppingapp.domain.di

import com.example.shoppingapp.data.repository.RepoImpl
import com.example.shoppingapp.domain.repo.Repo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DomainModule {

    @Binds
    @Singleton
    abstract fun bindRepo(repoImpl: RepoImpl): Repo
}
