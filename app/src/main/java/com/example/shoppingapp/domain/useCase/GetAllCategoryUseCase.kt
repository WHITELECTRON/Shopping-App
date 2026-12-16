package com.example.shoppingapp.domain.useCase

import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.CategoryDataModels
import com.example.shoppingapp.domain.repo.Repo
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class GetAllCategoryUseCase @Inject constructor(
    private val repo: Repo
) {
    operator fun invoke(): Flow<ResultState<List<CategoryDataModels>>> {
        return repo.getAllCategories()
    }

    fun getAllCategory(): Flow<ResultState<List<CategoryDataModels>>> {
        return repo.getAllCategories()
    }
}
