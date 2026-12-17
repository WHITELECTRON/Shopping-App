package com.example.shoppingapp.domain.useCase

import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.ProductDataModels
import com.example.shoppingapp.domain.repo.Repo
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class GetProductSuggestedUseCase @Inject constructor(
    private val repo: Repo
) {
    operator fun invoke(): Flow<ResultState<List<ProductDataModels>>> {
        return repo.getAllSuggestedProducts()
    }

    fun getAllSuggestedProducts(): Flow<ResultState<List<ProductDataModels>>> {
        return repo.getAllSuggestedProducts()
    }
}
