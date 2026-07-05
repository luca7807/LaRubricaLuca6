package com.luca.larubricaluca6.Data

import androidx.room.*

@Dao
interface ContactDao {

    @Query("SELECT * FROM contacts ORDER BY surname ASC, name ASC")
    fun getAllContacts(): kotlinx.coroutines.flow.Flow<List<ContactEntity>>

    @Query("SELECT * FROM contacts WHERE id = :id")
    suspend fun getContactById(id: Int): ContactEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContact(contact: ContactEntity): Long

    @Update
    suspend fun updateContact(contact: ContactEntity)

    @Delete
    suspend fun deleteContact(contact: ContactEntity)

    @Query("DELETE FROM contacts WHERE id = :id")
    suspend fun deleteContactById(id: Int)
}