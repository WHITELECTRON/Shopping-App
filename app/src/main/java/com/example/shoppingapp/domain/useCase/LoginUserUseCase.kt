// domain/useCases/LoginUserUseCase.kt
class LoginUserUseCase @Inject constructor(private val repo: Repo) {
    fun loginUser(userData: UserData): Flow<ResultState<String>> {
        return repo.loginUserWithEmailAndPassword(userData)
    }
}