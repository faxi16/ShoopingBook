package com.example.shoopingbook.roomdb

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.shoopingbook.model.Item

@Dao
interface ItemDao {
    @Query("SELECT ItemName,Id FROM item")
    fun getItemWithNameAndId() : List<Item>

    @Query("SELECT * FROM item WHERE Id = :id")
    fun getItem(id : Int) : Item?

    @Insert
    suspend fun insert(item: Item)

    @Delete
    suspend fun Delete(item: Item)

}