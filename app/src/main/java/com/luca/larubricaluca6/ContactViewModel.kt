package com.luca.larubricaluca6

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.luca.larubricaluca6.Data.ContactEntity
import com.luca.larubricaluca6.Data.ContactRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class ContactViewModel(private val repository: ContactRepository) : ViewModel() {

    val allContacts: Flow<List<ContactEntity>> = repository.allContacts

    suspend fun getContactById(id: Int): ContactEntity? {
        return repository.getContactById(id)
    }

    fun insertContact(contact: ContactEntity) = viewModelScope.launch {
        repository.insertContact(contact)
    }

    fun updateContact(contact: ContactEntity) = viewModelScope.launch {
        repository.updateContact(contact)
    }

    fun deleteContact(contact: ContactEntity) = viewModelScope.launch {
        repository.deleteContact(contact)
    }

    fun deleteContactById(id: Int) = viewModelScope.launch {
        repository.deleteContactById(id)
    }
}

class ContactViewModelFactory(private val repository: ContactRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ContactViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ContactViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}