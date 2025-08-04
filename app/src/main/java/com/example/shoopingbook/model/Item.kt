package com.example.shoopingbook.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
class Item(
    @ColumnInfo("ItemName") var name : String ,
    @ColumnInfo("StoreName") var price : String? ,
    @ColumnInfo("Price") var StoreName : String? ,
    @ColumnInfo("image") var image : ByteArray?) {

    @PrimaryKey (autoGenerate = true)
    var Id : Int = 0

}