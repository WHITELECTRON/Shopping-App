package com.example.shoppingapp.domain.useCase

import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.ProductDataModels
import com.example.shoppingapp.domain.repo.Repo
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class AddToFavoriteUseCase @Inject constructor(
    private val repo: Repo
) {
    operator fun invoke(productDataModels: ProductDataModels): Flow<ResultState<String>> {
        return repo.addToFavorite(productDataModels)
    }

    fun addToFav(productDataModels: ProductDataModels): Flow<ResultState<String>> {
        return repo.addToFavorite(productDataModels)
    }
}
