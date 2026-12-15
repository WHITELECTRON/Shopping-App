// domain/models/BannerDataModels.kt
data class BannerDataModels(
    val name: String = "",
    val image: String = "",
    val date: Long = System.currentTimeMillis()
)

// domain/models/CartDataModels.kt
data class CartDataModels(
    val productId: String = "",
    val name: String = "",
    val image: String = "",
    val price: String = "",
    val quantity: String = "",
    val cartId: String = "",
    val size: String = "",
    val description: String = "",
    val category: String = ""
)

// domain/models/CategoryDataModels.kt
data class CategoryDataModels(
    val name: String = "",
    val date: Long = System.currentTimeMillis(),
    val createdBy: String = "",
    val categoryImage: String = ""
)

// domain/models/ProductDataModels.kt
@Serializable
data class ProductDataModels(
    val name: String = "",
    val description: String = "",
    val price: String = "",
    val finalPrice: String = "",
    val category: String = "",
    val image: String = "",
    val date: Long = System.currentTimeMillis(),
    val createdBy: String = "",
    val availableUnits: Int = 0,
    val productId: String = ""
)

// domain/models/UserAddress.kt
data class UserAddress(
    val firstName: String = "",
    val lastName: String = "",
    val address: String = "",
    val city: String = "",
    val state: String = "",
    val pinCode: String = "",
    val country: String = "",
    val phoneNumber: String = ""
)

// domain/models/UserData.kt
data class UserData(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val password: String = "",
    val phoneNumber: String = "",
    val address: String = "",
    val profileImage: String = ""
) {
    fun toMap(): Map<String, Any> {
        val map = mutableStateMapOf<String, Any>()
        map["firstName"] = firstName
        map["lastName"] = lastName
        map["email"] = email
        map["password"] = password
        map["phoneNumber"] = phoneNumber
        map["address"] = address
        map["profileImage"] = profileImage
        return map
    }
}

data class UserDataParent(
    val nodeId: String = "",
    val userData: UserData = UserData()
)