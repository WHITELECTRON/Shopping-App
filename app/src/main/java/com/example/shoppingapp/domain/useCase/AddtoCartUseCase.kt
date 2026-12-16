package com.example.shoppingapp.domain.useCase

import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.CartDataModels
import com.example.shoppingapp.domain.repo.Repo
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class AddToCardUseCase @Inject constructor(
    private val repo: Repo
) {
    operator fun invoke(cartDataModels: CartDataModels): Flow<ResultState<String>> {
        return repo.addToCard(cartDataModels)
    }

    fun addToCard(cartDataModels: CartDataModels): Flow<ResultState<String>> {
        return repo.addToCard(cartDataModels)
    }
}
