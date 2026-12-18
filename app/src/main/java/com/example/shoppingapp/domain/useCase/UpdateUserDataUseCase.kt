// domain/useCases/UpdateUserDataUseCase.kt
class UpdateUserDataUseCase @Inject constructor(private val repo: Repo) {
    fun updateUserData(userDataParent: UserDataParent): Flow<ResultState<String>> {
        return repo.updateUserData(userDataParent)
    }
}