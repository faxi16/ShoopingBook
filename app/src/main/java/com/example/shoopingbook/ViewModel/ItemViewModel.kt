package com.example.shoopingbook.ViewModel

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.shoopingbook.model.Item
import com.example.shoopingbook.roomdb.ItemDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ItemViewModel(application: Application) : AndroidViewModel(application) {

    private val db = Room.databaseBuilder(getApplication(),ItemDatabase::class.java,"items").build()

    private val ItemDao = db.userDao();

    val itemlist = mutableStateOf<List<Item>>(listOf())
    val selectedItem = mutableStateOf(Item("","","", ByteArray(0)))
    fun getItemList(){
        viewModelScope.launch(Dispatchers.IO) {
            itemlist.value = ItemDao.getItemWithNameAndId()
        }
    }

    fun getItem(Id:Int){
        viewModelScope.launch(Dispatchers.IO) {
            val item = ItemDao.getItem(Id)
            item?.let {
                selectedItem.value = it
            }
        }
    }

    fun saveItem(item: Item){
        viewModelScope.launch(Dispatchers.IO) {
            ItemDao.insert(item)
        }
    }

    fun deleteItem(item : Item){
        viewModelScope.launch(Dispatchers.IO) {
            ItemDao.Delete(item)
        }
    }

}