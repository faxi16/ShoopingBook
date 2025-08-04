package com.example.shoopingbook.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.shoopingbook.model.Item

@Composable
fun List_screen(itemList : List<Item>, navController: NavController){

    Scaffold(floatingActionButton = { FAB {
        navController.navigate("add_item_screen")
        //navigate
    }}, floatingActionButtonPosition = FabPosition.End) { innerpadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(innerpadding)
        ) {
            items(itemList) { item ->
                ItemRow(item, navController = navController)
            }

        }
    }
}


@Composable
fun FAB(onclick : () -> Unit){
    FloatingActionButton(onClick = onclick) {
        Icon(Icons.Filled.Add, contentDescription = "Add new item")
    }
}


@Composable
fun ItemRow(item : Item, navController: NavController){
    Column(modifier = Modifier.fillMaxWidth()
        .background(MaterialTheme.colorScheme.background)
        .clickable {
            //navigate
            navController.navigate("details_screen/${item.Id}")
        }) {

        Text(text = item.name,
            modifier = Modifier.padding(2.dp),
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.Bold)

    }

}