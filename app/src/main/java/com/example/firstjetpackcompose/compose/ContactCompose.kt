package com.example.firstjetpackcompose.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstjetpackcompose.R

@Composable
fun ContactColumn(contact: Contact) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Avatar(contact)

        Column(
            modifier = Modifier.padding(10.dp)
        ) {}
        Text(
            "${contact.name} ${contact.surname.orEmpty()}",
            fontSize = 20.sp
        )
        Row(
            verticalAlignment = Alignment.CenterVertically
        ){
            Text(contact.familyName,
                fontSize = 28.sp)
            if (contact.isFavorite) {
                Image(
                    painter = painterResource(id = R.drawable.outline_bookmark_star_24),
                    contentDescription = null
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.End,
            modifier = Modifier.padding(top = 24.dp)
        ) {
            InfoRow(stringResource(R.string.phone), contact.phone)
            Spacer(modifier = Modifier.height(10.dp))
            InfoRow(stringResource(R.string.address), contact.address)
            Spacer(modifier = Modifier.height(10.dp))
            if (!contact.email.isNullOrBlank()) {
                InfoRow(stringResource(R.string.email), contact.email)
            }
        }
    }
}

@Composable
fun Avatar(contact: Contact) {
    Box(
        modifier = Modifier,
        contentAlignment = Alignment.Center
    ) {
        if(contact.imageRes != null) {
            Image(
                painter = painterResource(id = contact.imageRes),
                contentDescription = null,
                modifier = Modifier.clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        } else {
            Icon(
                painter = painterResource(R.drawable.circle),
                contentDescription = null,
                tint = Color.LightGray
            )
            Text(
                "${contact.name.take(1)}${contact.familyName.take(1)}",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun InfoRow(first: String, second: String) {
    Row(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = first,
            fontSize = 15.sp,
            textAlign = TextAlign.End,
            modifier = Modifier
                .weight(1F)
                .align(Alignment.CenterVertically)
                .padding(end = 10.dp)
        )
        Text(
            text = second,
            fontSize = 15.sp,
            modifier = Modifier.weight(1F)
        )
    }
}

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun ContactColumnPreview() {
    ContactColumn(
        contact = Contact(
            name = "Евгений",
            surname = "Андреевич",
            familyName = "Лукашин",
            phone = "+7 495 495 95 95",
            email = "blabla@mail.ru",
            address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
            isFavorite = true,
        )
    )
}

@Preview(name = "second", showSystemUi = true)
@Composable
fun ContactColumnPreviewTwo() {
    ContactColumn(
        contact = Contact(
            name = "Евгений",
            surname = "Андреевич",
            familyName = "Лукашин",
            phone = "+7 495 495 95 95",
            address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
            imageRes = R.drawable.avatar
        )
    )
}