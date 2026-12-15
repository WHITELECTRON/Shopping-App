package com.example.shoppingapp.domain.di

import com.example.shoppingapp.data.repository.AuthRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.jan.supabase.SupabaseClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DomainModule {

//    @Provides
//    @Singleton
//    fun provideAuthRepository(supabaseClient: SupabaseClient): AuthRepository {
//        return AuthRepository(supabaseClient)
//    }
//}
