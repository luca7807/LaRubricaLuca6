package com.luca.larubricaluca6

import android.content.ContentResolver
import android.content.Context
import android.provider.ContactsContract
import com.luca.larubricaluca6.Data.ContactEntity

object ContactImporter {

    fun importContacts(context: Context): List<ContactEntity> {
        val contacts = mutableListOf<ContactEntity>()
        val contentResolver: ContentResolver = context.contentResolver

        val cursor = contentResolver.query(
            ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
            arrayOf(
                ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
                ContactsContract.CommonDataKinds.Phone.NUMBER
            ),
            null,
            null,
            ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME + " ASC"
        )

        cursor?.use {
            val nameIndex = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME)
            val numberIndex = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)

            while (it.moveToNext()) {
                val fullName = it.getString(nameIndex) ?: ""
                val phone = it.getString(numberIndex) ?: ""

                // Dividi nome e cognome (semplice)
                val nameParts = fullName.split(" ", limit = 2)
                val name = nameParts.getOrElse(0) { "" }
                val surname = nameParts.getOrElse(1) { "" }

                contacts.add(
                    ContactEntity(
                        name = name,
                        surname = surname,
                        phone = phone
                    )
                )
            }
        }

        return contacts
    }
}