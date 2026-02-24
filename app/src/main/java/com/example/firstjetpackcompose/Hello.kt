package com.example.firstjetpackcompose

import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView

@Preview
@Composable
fun TextJetpack() {
    Text(
        text = stringResource(id = R.string.jetpack),
        style = MaterialTheme.typography.body1
    )
}

@Composable
fun ContactColumn(contacts: Contacts) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(Color.LightGray)
            .padding(8.dp)
    ) {
        Column(
            modifier = Modifier.weight(1F),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("Имя: ${contacts.name}")
            Text("Отчество: ${contacts.surname.orEmpty()}")
            Text("Фамилия: ${contacts.familyName}")
            Text("Мобильный телефон: ${contacts.phone}")
            Text("Адрес: ${contacts.address}")
        }
        if (contacts.isFavorite) Image(
            modifier = Modifier.padding(start = 16.dp)
                .align(Alignment.CenterVertically),
            painter = painterResource(id = android.R.drawable.star_big_on),
            contentDescription = null
        )
    }
}

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun TextPreview() {
    Text(
        modifier = Modifier
            .size(width = 240.dp, height = 80.dp)
            .background(Color.LightGray),
        text = stringResource(R.string.jetpack),
        style = TextStyle(
            color = Color.Black,
            background = Color.Green,
            fontSize = 24.sp
        )
    )
}

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun ImagePreview() {
    Image(
        modifier = Modifier
            .size(240.dp,120.dp)
            .background(Color.Blue),
        alignment = Alignment.TopEnd,
        contentScale = ContentScale.FillBounds,
        painter = painterResource(id = R.drawable.circle),
        alpha = 0.5f,
        contentDescription = null
    )
}

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun ButtonPreview() {
    Button(
        onClick = { Log.d("ButtonPreview","Кнопка нажата") },
        content = {
            Text("Нажми меня",
                style = TextStyle(
                    color = Color.Black,
                )) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, Color.Gray),
        elevation = ButtonDefaults.elevation(2.dp),
        colors = ButtonDefaults.buttonColors(backgroundColor = Color.LightGray)

    )
}


@Composable
fun RoundInitials(initials: String) {
    Box{
        AndroidView(
            factory = { context ->
                ImageView(context).apply {
                setImageDrawable(context.getDrawable(R.drawable.circle))
                }
            },
            modifier = Modifier.align(Alignment.Center)
        )
        AndroidView(
            factory = { context ->
                TextView(context).apply {
                    setTextColor(android.graphics.Color.BLACK)
                    text = initials
                }
            },
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun RoundInitialsPreview() {
    RoundInitials(initials = "АБ")
}


@Preview(name = "portrait", showSystemUi = true)
@Composable
fun ContactColumnPreview() {
    ContactColumn(
        contacts = Contacts(
            name = "Евгений",
            surname = "Андреевич",
            familyName = "Лукашин",
            phone = "+7 495 495 95 95",
            address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12"
        )
    )
}

@Composable
fun Contacts(items: List<Contacts>) {
    Column { items.forEach { ContactColumn(it) } }
}

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun ListPreview() {
    Contacts(
        listOf(
            Contacts(
                name = "Евгений",
                surname = "Андреевич",
                familyName = "Лукашин",
                phone = "+7 495 495 95 95",
                address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12"
            ),
            Contacts(
                name = "Василий",
                surname = "Егорович",
                familyName = "Кузякин",
                phone = " --- ",
                address = "Ивановская область, дер. Крутово, д. 4"
            ),
            Contacts(
                name = "Людмила",
                surname = "Прокофьевна",
                familyName = "Калугина",
                phone = "+7 495 788 78 78",
                address = "Москва, Большая Никитская, д. 43, кв. 290"
            )
        )
    )
}
