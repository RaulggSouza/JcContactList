package com.example.jccontactlist.ui.composable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jccontactlist.model.Contact
import com.example.jccontactlist.ui.theme.JcContactListTheme

@Composable
fun ListScreen(contactList: List<Contact>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.fillMaxWidth()) {
        items(items = contactList) { contact ->
            Column(modifier = Modifier.padding(20.dp)) {
                Text(text = contact.name)
                Text(text = contact.phone)
            }
        }
    }
}

@Preview
@Composable
private fun ListScreenPreview() {
    JcContactListTheme {
        ListScreen(mutableListOf(Contact(123, "name", "address", "12", "email")))
    }
}