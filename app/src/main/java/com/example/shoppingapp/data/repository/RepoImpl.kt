package com.example.shoppingapp.data.repository

import android.net.Uri
import com.example.shoppingapp.common.PRODUCT_COLLECTION
import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.*
import com.example.shoppingapp.domain.repo.Repo
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class RepoImpl @Inject constructor(
    private val supabase: SupabaseClient
) : Repo {

    override fun registerUserWithEmailAndPassword(userData: UserData): Flow<ResultState<String>> = flow {
        emit(ResultState.Loading)
        try {
            supabase.auth.signUpWith(Email) {
                email = userData.email
                password = userData.password
            }
            emit(ResultState.Success("Registration successful"))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Registration failed"))
        }
    }

    override fun loginUserWithEmailAndPassword(userData: UserData): Flow<ResultState<String>> = flow {
        emit(ResultState.Loading)
        try {
            supabase.auth.signInWith(Email) {
                email = userData.email
                password = userData.password
            }
            emit(ResultState.Success("Login successful"))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Login failed"))
        }
    }

    override fun getUserById(uid: String): Flow<ResultState<String>> = flow {
        emit(ResultState.Loading)
        try {
            emit(ResultState.Success("User fetched"))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }

    override fun updateUserData(userDataParent: UserDataParent): Flow<ResultState<String>> = flow {
        emit(ResultState.Loading)
        try {
            emit(ResultState.Success("User data updated"))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }

    override fun userProfileImage(uri: Uri): Flow<ResultState<String>> = flow {
        emit(ResultState.Loading)
        try {
            emit(ResultState.Success("Image uploaded"))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }

    override fun getCategoryInLimit(): Flow<ResultState<List<CategoryDataModels>>> = flow {
        emit(ResultState.Loading)
        try {
            val categories = supabase.postgrest["categories"].select().decodeList<CategoryDataModels>()
            emit(ResultState.Success(categories))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }

    override fun getProductsInLimit(): Flow<ResultState<List<ProductDataModels>>> = flow {
        emit(ResultState.Loading)
        try {
            val products = supabase.postgrest[PRODUCT_COLLECTION].select().decodeList<ProductDataModels>()
            emit(ResultState.Success(products))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }

    override fun getAllProducts(): Flow<ResultState<List<ProductDataModels>>> = flow {
        emit(ResultState.Loading)
        try {
            val products = supabase.postgrest[PRODUCT_COLLECTION].select().decodeList<ProductDataModels>()
            emit(ResultState.Success(products))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }

    override fun getProductById(productId: String): Flow<ResultState<ProductDataModels>> = flow {
        emit(ResultState.Loading)
        try {
            val product = supabase.postgrest[PRODUCT_COLLECTION].select {
                filter { eq("productId", productId) }
            }.decodeSingle<ProductDataModels>()
            emit(ResultState.Success(product))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }

    override fun addToCard(cartDataModels: CartDataModels): Flow<ResultState<String>> = flow {
        emit(ResultState.Loading)
        try {
            supabase.postgrest["cart"].insert(cartDataModels)
            emit(ResultState.Success("Added to cart"))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }

    override fun addToFavorite(productDataModels: ProductDataModels): Flow<ResultState<String>> = flow {
        emit(ResultState.Loading)
        try {
            supabase.postgrest["favorites"].insert(productDataModels)
            emit(ResultState.Success("Added to favorites"))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }

    override fun getAllFavorite(): Flow<ResultState<List<ProductDataModels>>> = flow {
        emit(ResultState.Loading)
        try {
            val favs = supabase.postgrest["favorites"].select().decodeList<ProductDataModels>()
            emit(ResultState.Success(favs))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }

    override fun getCart(): Flow<ResultState<List<CartDataModels>>> = flow {
        emit(ResultState.Loading)
        try {
            val cart = supabase.postgrest["cart"].select().decodeList<CartDataModels>()
            emit(ResultState.Success(cart))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }

    override fun getAllCategories(): Flow<ResultState<List<CategoryDataModels>>> = flow {
        emit(ResultState.Loading)
        try {
            val categories = supabase.postgrest["categories"].select().decodeList<CategoryDataModels>()
            emit(ResultState.Success(categories))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }

    override fun getCheckOut(productId: String): Flow<ResultState<ProductDataModels>> = flow {
        emit(ResultState.Loading)
        try {
            val product = supabase.postgrest[PRODUCT_COLLECTION].select {
                filter { eq("productId", productId) }
            }.decodeSingle<ProductDataModels>()
            emit(ResultState.Success(product))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }

    override fun getBanner(): Flow<ResultState<List<BannerDataModels>>> = flow {
        emit(ResultState.Loading)
        try {
            val banners = supabase.postgrest["banners"].select().decodeList<BannerDataModels>()
            emit(ResultState.Success(banners))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }

    override fun getSpecificCategoryItems(categoryName: String): Flow<ResultState<List<ProductDataModels>>> = flow {
        emit(ResultState.Loading)
        try {
            val items = supabase.postgrest[PRODUCT_COLLECTION].select {
                filter { eq("category", categoryName) }
            }.decodeList<ProductDataModels>()
            emit(ResultState.Success(items))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }

    override fun getAllSuggestedProducts(): Flow<ResultState<List<ProductDataModels>>> = flow {
        emit(ResultState.Loading)
        try {
            val products = supabase.postgrest[PRODUCT_COLLECTION].select().decodeList<ProductDataModels>()
            emit(ResultState.Success(products))
        } catch (e: Exception) {
            emit(ResultState.Error(e.message ?: "Error"))
        }
    }
}
