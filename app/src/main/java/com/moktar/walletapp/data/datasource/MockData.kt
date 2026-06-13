package com.moktar.walletapp.data.datasource

import com.moktar.walletapp.R
import com.moktar.walletapp.data.model.Merchant
import com.moktar.walletapp.data.model.Promotion
import com.moktar.walletapp.data.model.ServiceItem
import com.moktar.walletapp.data.model.Transaction
import com.moktar.walletapp.data.model.User

object MockData {

    val user = User(
        name = "ARIEF WAHDAN",
        email = "arief@gmail.com",
        phone = "+8801712345678",
        balance = 385.00,
        rewardCoin = 5400
    )

    val services = listOf(
        ServiceItem(
            id = "electricity",
            title = "Electricity",
            icon = R.drawable.ic_electricity
        ),
        ServiceItem(
            id = "water_bill",
            title = "Water Bill",
            icon = R.drawable.ic_water_bill
        ),
        ServiceItem(
            id = "phone_credit",
            title = "Phone Credit",
            icon = R.drawable.ic_phone_credit
        ),
        ServiceItem(
            id = "internet",
            title = "Internet",
            icon = R.drawable.ic_internet
        ),
        ServiceItem(
            id = "e_money",
            title = "E-Money",
            icon = R.drawable.ic_e_money
        ),
        ServiceItem(
            id = "g_voucher",
            title = "G-Voucher",
            icon = R.drawable.ic_g_voucher
        ),
        ServiceItem(
            id = "netflix",
            title = "Netflix",
            icon = R.drawable.ic_netflix
        ),
        ServiceItem(
            id = "more",
            title = "More",
            icon = R.drawable.ic_more
        )
    )

    val promotions = listOf(
        Promotion(
            id = "big-sale",
            title = "BIG SALE",
            subtitle = "Limited Time Offer",
            badge = "UP TO 45% OFF",
            image = R.drawable.ic_food
        ),
        Promotion(
            id = "best-deal",
            title = "BEST DEAL",
            subtitle = "Exclusive Rewards",
            badge = "TODAY ONLY",
            image = R.drawable.ic_coffee
        )
    )

    val merchants = listOf(
        Merchant(
            id = "kfc",
            name = "KFC",
            category = "Fast Food",
            distance = "1.2 km",
            rating = 4.8,
            logo = R.drawable.ic_kfc
        ),
        Merchant(
            id = "burger-king",
            name = "Burger King",
            category = "Fast Food",
            distance = "0.9 km",
            rating = 4.6,
            logo = R.drawable.ic_burger_king
        ),
        Merchant(
            id = "pizza-hut",
            name = "Pizza Hut",
            category = "Fast Food",
            distance = "1.5 km",
            rating = 4.7,
            logo = R.drawable.ic_pizza_hut
        )
    )

    val transactions = listOf(
        Transaction(
            id = "txn-001",
            counterpartyName = "Junaedi",
            type = "QR Payment",
            date = "5 Jul 2023",
            amount = 75_000.0,
            isIncome = false,
            status = "Success",
            icon = R.drawable.ic_qr_payment
        ),
        Transaction(
            id = "txn-002",
            counterpartyName = "Ahnaf",
            type = "Bank Transfer",
            date = "5 Jul 2023",
            amount = 75_000.0,
            isIncome = false,
            status = "Success",
            icon = R.drawable.ic_bank_transfer
        ),
        Transaction(
            id = "txn-003",
            counterpartyName = "Rownaf",
            type = "Top Up",
            date = "5 Jul 2023",
            amount = 345_000.0,
            isIncome = true,
            status = "Success",
            icon = R.drawable.ic_top_up
        ),
        Transaction(
            id = "txn-004",
            counterpartyName = "Junaedi",
            type = "Sent to Friend",
            date = "5 Jul 2023",
            amount = 75_000.0,
            isIncome = false,
            status = "Success",
            icon = R.drawable.ic_sent_friend
        ),
        Transaction(
            id = "txn-005",
            counterpartyName = "Bablu",
            type = "Sent to Friend",
            date = "5 Jul 2023",
            amount = 35_000.0,
            isIncome = false,
            status = "Fail",
            icon = R.drawable.ic_bank_transfer
        ),
        Transaction(
            id = "txn-006",
            counterpartyName = "Mamun",
            type = "Sent to Friend",
            date = "5 Jul 2023",
            amount = 735_000.0,
            isIncome = false,
            status = "Success",
            icon = R.drawable.ic_top_up
        ),
        Transaction(
            id = "txn-007",
            counterpartyName = "Kawser",
            type = "Sent to Friend",
            date = "5 Jul 2023",
            amount = 25_000.0,
            isIncome = false,
            status = "Success",
            icon = R.drawable.ic_sent_friend
        ),
        Transaction(
            id = "txn-008",
            counterpartyName = "Sumon",
            type = "Sent to Friend",
            date = "5 Jul 2023",
            amount = 45_000.0,
            isIncome = false,
            status = "Success",
            icon = R.drawable.ic_top_up
        ),
        Transaction(
            id = "txn-009",
            counterpartyName = "Habib",
            type = "Sent to Friend",
            date = "5 Jul 2023",
            amount = 70_000.0,
            isIncome = false,
            status = "Success",
            icon = R.drawable.ic_bank_transfer
        ),
        Transaction(
            id = "txn-010",
            counterpartyName = "Razzak",
            type = "Sent to Friend",
            date = "5 Jul 2023",
            amount = 125_000.0,
            isIncome = false,
            status = "Success",
            icon = R.drawable.ic_sent_friend
        ),
        Transaction(
            id = "txn-011",
            counterpartyName = "Jakir khan",
            type = "Sent to Friend",
            date = "5 Jul 2023",
            amount = 75_000.0,
            isIncome = false,
            status = "Success",
            icon = R.drawable.ic_top_up
        ),
        Transaction(
            id = "txn-012",
            counterpartyName = "Mahfuz",
            type = "Sent to Friend",
            date = "5 Jul 2023",
            amount = 55_000.0,
            isIncome = false,
            status = "Fail",
            icon = R.drawable.ic_sent_friend
        ),
        Transaction(
            id = "txn-013",
            counterpartyName = "Hafiz",
            type = "Sent to Friend",
            date = "5 Jul 2023",
            amount = 5_000.0,
            isIncome = false,
            status = "Success",
            icon = R.drawable.ic_qr_payment
        ),
        Transaction(
            id = "txn-014",
            counterpartyName = "Fahim",
            type = "Sent to Friend",
            date = "5 Jul 2023",
            amount = 715_000.0,
            isIncome = false,
            status = "Success",
            icon = R.drawable.ic_sent_friend
        ),
        Transaction(
            id = "txn-015",
            counterpartyName = "Rahman",
            type = "Sent to Friend",
            date = "5 Jul 2023",
            amount = 12_000.0,
            isIncome = false,
            status = "Success",
            icon = R.drawable.ic_qr_payment
        ),
        Transaction(
            id = "txn-016",
            counterpartyName = "Lami",
            type = "Sent to Friend",
            date = "5 Jul 2023",
            amount = 5_000.0,
            isIncome = false,
            status = "Success",
            icon = R.drawable.ic_sent_friend
        )
    )
}
