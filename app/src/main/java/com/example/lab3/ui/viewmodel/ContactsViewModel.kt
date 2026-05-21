package com.example.lab3.ui.viewmodel


import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.lab3.data.Contact

class ContactsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        ContactsUiState(
            contacts = listOf(
                Contact(1, "Іван Петренко", "+380991112233", "ivan@gmail.com"),
                Contact(2, "Марія Коваль", "+380671234567", "maria@gmail.com")
            )
        )
    )

    val uiState: StateFlow<ContactsUiState> = _uiState.asStateFlow()

    fun addContact(name: String, phone: String, email: String) {

        val newId = (_uiState.value.contacts.maxOfOrNull { it.id } ?: 0) + 1

        val newContact = Contact(
            id = newId,
            name = name,
            phone = phone,
            email = email
        )

        _uiState.value = _uiState.value.copy(
            contacts = _uiState.value.contacts + newContact
        )
    }

    fun getContactById(id: Int): Contact? {
        return _uiState.value.contacts.find { it.id == id }
    }

    fun updateContact(id: Int, name: String, phone: String, email: String) {

        _uiState.value = _uiState.value.copy(
            contacts = _uiState.value.contacts.map {
                if (it.id == id) {
                    it.copy(
                        name = name,
                        phone = phone,
                        email = email
                    )
                } else {
                    it
                }
            }
        )
    }

    fun deleteContact(id: Int) {

        _uiState.value = _uiState.value.copy(
            contacts = _uiState.value.contacts.filter { it.id != id }
        )
    }
}