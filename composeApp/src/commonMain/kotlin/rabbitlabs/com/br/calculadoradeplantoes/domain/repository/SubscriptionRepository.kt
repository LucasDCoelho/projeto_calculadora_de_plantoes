package rabbitlabs.com.br.calculadoradeplantoes.domain.repository

import rabbitlabs.com.br.calculadoradeplantoes.domain.model.SubscriptionStatus
import kotlinx.coroutines.flow.Flow

interface SubscriptionRepository {
    fun getSubscriptionStatus(): Flow<SubscriptionStatus>
    suspend fun purchasePremium(): Result<Unit>
    suspend fun restorePurchase(): Result<Unit>
}
