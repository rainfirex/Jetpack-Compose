package com.practicum.sprint26.data

import com.practicum.sprint26.R
import com.practicum.sprint26.models.Contact

object UserRepository {
    val users = listOf(
        Contact(
            name = "Евгений",
            surname = "Андреевич",
            familyName = "Лукашин",
            phone = "+7 495 495 95 95",
            address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
            email = "test@m.com",
            imageRes = null,
            isFavorite = true
        ),
        Contact(
            name = "Василий",
            surname = null,
            familyName = "Кузякин",
            phone = "",
            address = "г. Москва, 3-я улица Строителей, д. 25, кв. 142",
            email = null,
            imageRes = R.drawable.ava,
            isFavorite = false
        )
    )

    fun getFirstContact(): Contact { return users[0] }
    fun getSecondContact(): Contact { return users[users.size -1] }
}