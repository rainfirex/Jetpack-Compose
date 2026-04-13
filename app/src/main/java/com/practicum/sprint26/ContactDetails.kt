package com.practicum.sprint26

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.sprint26.data.UserRepository
import com.practicum.sprint26.models.Contact

@Composable
fun ContactDetails(contact: Contact, innerPadding: PaddingValues){
    Column(
        modifier = Modifier.padding(innerPadding)
    ) {
        InfoAva(contact)
        ContactNameInfo(contact)
        Column(
            modifier = Modifier.padding(top = 55.dp)
        ){
            val phone = contact.phone.ifEmpty { "---" }
            InfoRow(stringResource(id = R.string.phone), phone)
            InfoRow(stringResource(id = R.string.address), contact.address)
            if(!contact.email.isNullOrEmpty()){
                InfoRow(stringResource(id = R.string.email), contact.email)
            }
        }
    }
}

@Composable
private fun InfoAva(contact: Contact){
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.height(100.dp).padding(vertical = 16.dp),
    ){
        if(contact.imageRes == null){
            Icon(
                painter = painterResource(id = R.drawable.circle),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                tint = Color.LightGray
            )

            val name = "${contact.name.take(1)}${contact.familyName.take(1)}"
            Text(name, fontWeight = FontWeight.Bold)
        }
        else{
            Image(
                modifier = Modifier.fillMaxSize(),
                painter = painterResource(id = contact.imageRes),
                contentDescription = "Аватар"
            )
        }
    }
}

@Composable
private fun InfoRow(type: String, data: String){
    Row(
        modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(type, modifier = Modifier.weight(0.8f), textAlign = TextAlign.Right, style = TextStyle(
            fontStyle = FontStyle.Italic
        ))
        Text(data, modifier = Modifier.padding(start = 10.dp).weight(1f))
    }
}

@Composable
private fun ContactNameInfo(contact: Contact){
    val surname = contact.surname ?: ""
    val fullName = "${contact.name} $surname"
    val isFav = contact.isFavorite

    Text(text = fullName, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, fontWeight = FontWeight.Bold, style = TextStyle(
        fontSize = 16.sp
    ))
    contact.familyName.let {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        )
        {
            Text(text = it, modifier = Modifier.wrapContentSize(), style = TextStyle(
                fontSize = 22.sp
            ) )

            if(isFav){
                Image(
                    modifier = Modifier.wrapContentSize().padding(horizontal = 5.dp),
                    painter = painterResource(id = android.R.drawable.star_big_on),
                    contentDescription = null
                )
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun ContactDetailsPreview1(){
    ContactDetails(
        contact = UserRepository.getFirstContact(),
        PaddingValues(0.dp)
    )
}

@Preview(showSystemUi = true)
@Composable
fun ContactDetailsPreview2(){
    ContactDetails(
        contact = UserRepository.getSecondContact(),
        PaddingValues(0.dp)
    )
}