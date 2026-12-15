// domain/models/CategoryDataModels.kt
data class CategoryDataModels(
    val name: String = "",
    val date: Long = System.currentTimeMillis(),
    val createdBy: String = "",
    val categoryImage: String = ""
)