package com.example.shoppingapp.domain.useCase

import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.ProductDataModels
import com.example.shoppingapp.domain.repo.Repo
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class GetProductByIdUseCase @Inject constructor(
    private val repo: Repo
) {
    operator fun invoke(productId: String): Flow<ResultState<ProductDataModels>> {
        return repo.getProductById(productId)
    }

    fun getProductById(productId: String): Flow<ResultState<ProductDataModels>> {
        return repo.getProductById(productId)
    }
}
