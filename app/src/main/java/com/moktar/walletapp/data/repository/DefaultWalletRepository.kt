package com.moktar.walletapp.data.repository

import com.moktar.walletapp.data.datasource.MockData
import com.moktar.walletapp.data.model.Merchant
import com.moktar.walletapp.data.model.Promotion
import com.moktar.walletapp.data.model.ServiceItem
import com.moktar.walletapp.data.model.Transaction
import com.moktar.walletapp.data.model.User
import javax.inject.Inject

class DefaultWalletRepository @Inject constructor() : WalletRepository {

    override suspend fun getUser(): User = MockData.user

    override suspend fun getServices(): List<ServiceItem> = MockData.services

    override suspend fun getPromotions(): List<Promotion> = MockData.promotions

    override suspend fun getMerchants(): List<Merchant> = MockData.merchants

    override suspend fun getTransactions(): List<Transaction> = MockData.transactions
}
