package io.portalhq.portalhackathon.data.apimodels

import io.portalhq.portalhackathon.core.commonconstants.BlockChainConstants

data class GetAssetsApiResponse(
    val nativeBalance: NativeBalance,
    val tokenBalances: List<TokenBalance>
)

data class NativeBalance(
    val balance: String
)

data class TokenBalance(
    val balance: String,
    val symbol: String
)
