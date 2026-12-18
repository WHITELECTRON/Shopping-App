package com.example.shoppingapp.domain.useCase

import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.CartDataModels
import com.example.shoppingapp.domain.repo.Repo
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class GetCardUseCase @Inject constructor(
    private val repo: Repo
) {
    operator fun invoke(): Flow<ResultState<List<CartDataModels>>> {
        return repo.getCart()
    }

    fun getCart(): Flow<ResultState<List<CartDataModels>>> {
        return repo.getCart()
    }
}
