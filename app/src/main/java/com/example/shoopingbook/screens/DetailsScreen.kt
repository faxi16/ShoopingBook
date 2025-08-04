package com.example.shoopingbook.screens

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.shoopingbook.R
import com.example.shoopingbook.model.Item

@Composable
fun detail_Screen(item: Item?,Delete_function : () -> Unit){
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            val imagebitmap = item?.image?.let {
                BitmapFactory.decodeByteArray(it,0,it.size)?.asImageBitmap()
            }

            Image(bitmap = imagebitmap ?: ImageBitmap.imageResource(id = R.drawable.selectimage) , contentDescription = "image", modifier = Modifier.padding(16.dp).size(200.dp,300.dp))

            Text(
                item?.name ?: "", modifier = Modifier.padding(5.dp),
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold
            )
            item?.price?.let {
                Text(
                    it, modifier = Modifier.padding(5.dp),
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Normal
                )
            }
            item?.StoreName?.let {
                Text(
                    it, modifier = Modifier.padding(5.dp),
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Normal
                )
            }

            Button(onClick = {Delete_function()}) {
                Text("Delete")
            }

        }


    }
}