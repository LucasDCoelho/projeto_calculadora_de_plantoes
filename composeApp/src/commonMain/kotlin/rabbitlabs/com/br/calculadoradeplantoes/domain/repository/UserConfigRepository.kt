package rabbitlabs.com.br.calculadoradeplantoes.domain.repository

import rabbitlabs.com.br.calculadoradeplantoes.domain.model.UserConfig
import kotlinx.coroutines.flow.Flow

interface UserConfigRepository {
    fun getUserConfig(): Flow<UserConfig>
    suspend fun updateUserConfig(config: UserConfig)
}
