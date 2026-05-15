package com.example.jccontactlist.repository

import com.example.jccontactlist.model.Contact

object ContactRepository {
    //provisório
    private val _contacts: MutableList<Contact> by lazy {
        mutableListOf<Contact>().apply {
            for (id in 0..50) {
                add(
                    Contact(
                        id = id,
                        name = "Name $id",
                        address = "Address $id",
                        phone = "Phone $id",
                        email = "Email $id"
                    )
                )
            }
        }
    }

    fun getContacts(): List<Contact> = _contacts

    fun getContactById(id: Int): Contact? = _contacts.find { it.id == id }

    fun addContact(contact: Contact) = _contacts.add(contact)

    fun replaceContact(contact: Contact) {
        val position = _contacts.indexOfFirst { it.id == contact.id }
        if(position != -1) {
            _contacts[position] = contact
        }
    }
}