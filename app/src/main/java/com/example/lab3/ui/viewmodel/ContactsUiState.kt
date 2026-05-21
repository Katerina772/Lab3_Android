package com.example.lab3.ui.viewmodel
import com.example.lab3.data.Contact

data class ContactsUiState(
    val contacts: List<Contact> = emptyList()
)