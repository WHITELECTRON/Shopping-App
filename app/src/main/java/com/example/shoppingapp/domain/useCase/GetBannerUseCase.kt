package com.example.shoppingapp.domain.useCase

import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.BannerDataModels
import com.example.shoppingapp.domain.repo.Repo
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class GetBannerUseCase @Inject constructor(
    private val repo: Repo
) {
    operator fun invoke(): Flow<ResultState<List<BannerDataModels>>> {
        return repo.getBanner()
    }

    fun getBanner(): Flow<ResultState<List<BannerDataModels>>> {
        return repo.getBanner()
    }

    fun getBannerUseCase(): Flow<ResultState<List<BannerDataModels>>> {
        return repo.getBanner()
    }
}
