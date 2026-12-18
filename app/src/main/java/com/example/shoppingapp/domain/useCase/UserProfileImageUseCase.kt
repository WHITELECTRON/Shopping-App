// domain/useCases/UserProfileImageUseCase.kt
class UserProfileImageUseCase @Inject constructor(private val repo: Repo) {
    fun userProfileImage(uri: Uri): Flow<ResultState<String>> {
        return repo.userProfileImage(uri)
    }
}