package com.example.shoppingapp.domain.useCase

import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.repo.Repo
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class GetUserUseCase @Inject constructor(
    private val repo: Repo
) {
    operator fun invoke(uid: String): Flow<ResultState<String>> {
        return repo.getUserById(uid)
    }

    fun getUserById(uid: String): Flow<ResultState<String>> {
        return repo.getUserById(uid)
    }
}
