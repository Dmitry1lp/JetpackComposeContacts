package com.example.firstjetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.firstjetpackcompose.compose.Contact
import com.example.firstjetpackcompose.compose.ContactColumn

class MainActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ContactColumn(contact = Contact
                (
                name = "Евгений",
                surname = "Андреевич",
                familyName = "Лукашин",
                phone = "+7 495 495 95 95",
                address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
                imageRes = R.drawable.avatar
                ) // TODO: проверка изменений для PR
            )
        }
    }
}