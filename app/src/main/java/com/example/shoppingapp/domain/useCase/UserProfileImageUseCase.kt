package com.example.shoppingapp.domain.useCase

import android.net.Uri
import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.repo.Repo
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class UserProfileImageUseCase @Inject constructor(
    private val repo: Repo
) {
    operator fun invoke(uri: Uri): Flow<ResultState<String>> {
        return repo.userProfileImage(uri)
    }

    fun userProfileImage(uri: Uri): Flow<ResultState<String>> {
        return repo.userProfileImage(uri)
    }
}
