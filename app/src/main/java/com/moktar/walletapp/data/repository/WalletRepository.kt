package com.moktar.walletapp.data.repository

import com.moktar.walletapp.data.model.Merchant
import com.moktar.walletapp.data.model.Promotion
import com.moktar.walletapp.data.model.ServiceItem
import com.moktar.walletapp.data.model.Transaction
import com.moktar.walletapp.data.model.User

interface WalletRepository {

    suspend fun getUser(): User

    suspend fun getServices(): List<ServiceItem>

    suspend fun getPromotions(): List<Promotion>

    suspend fun getMerchants(): List<Merchant>

    suspend fun getTransactions(): List<Transaction>
}