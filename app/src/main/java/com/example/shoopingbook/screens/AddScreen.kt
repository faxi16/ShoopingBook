package com.example.shoopingbook.screens

import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import coil.compose.rememberAsyncImagePainter
import com.example.shoopingbook.R
import com.example.shoopingbook.model.Item
import java.io.ByteArrayOutputStream

@Composable
fun add_Item_Screen(saveFunction : (item: Item) -> Unit){

    val itemName = remember { mutableStateOf("") }
    val itemPrice = remember { mutableStateOf("") }
    val itemStore = remember { mutableStateOf("") }
    val imageUri = remember { mutableStateOf<Uri?>(null) }
    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            PickImage(selectedImage = { uri ->
                imageUri.value = uri
            })

            TextField(value = itemName.value,
                placeholder = { Text( text = "Enter Item Name") },
                onValueChange = {itemName.value = it})

            TextField(value = itemPrice.value,
                placeholder = { Text( text = "Enter Item Price") },
                onValueChange = {itemPrice.value = it})

            TextField(value = itemStore.value,
                placeholder = { Text( text = "Enter Item Name") },
                onValueChange = {itemStore.value = it})

            Button(onClick = {
                val imageByteArray = imageUri.value?.let {
                    resizeImage(context = context, uri = it,600,400)
                } ?: ByteArray(0)
                val itemToInsert = Item(name = itemName.value,
                    StoreName = itemStore.value,
                    price = itemPrice.value,
                    image = imageByteArray
                )
                saveFunction(itemToInsert)
            }, modifier = Modifier.padding(15.dp)) {
                Text(text = "Save")
            }

        }
    }
}

@Composable
fun PickImage(selectedImage : (Uri?) -> Unit){
    var selectedImageUri by remember {
        mutableStateOf<Uri?>(null)
    }
    val context = LocalContext.current

    val permission = if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){
        android.Manifest.permission.READ_MEDIA_IMAGES
    }else{
        android.Manifest.permission.READ_EXTERNAL_STORAGE
    }

    val galleryLauncher = rememberLauncherForActivityResult(contract = ActivityResultContracts.GetContent()) {
            Uri ->
        selectedImageUri = Uri
    }

    val permissionLauncher = rememberLauncherForActivityResult(contract = ActivityResultContracts.RequestPermission()){ granted ->
        if(granted){
            galleryLauncher.launch("image/*")
        }else{
            Toast.makeText(context, "Permission needed", Toast.LENGTH_SHORT).show()
        }
    }

    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {

        selectedImageUri?.let {
            Image(painter = rememberAsyncImagePainter(model = it), contentDescription = "image", modifier = Modifier.size(300.dp,200.dp).padding(16.dp))

            selectedImage(it)
        }?: Image(painter = painterResource(R.drawable.selectimage), contentDescription = "image", modifier = Modifier.size(300.dp,200.dp).padding(16.dp).clickable {
            if(ContextCompat.checkSelfPermission(context,permission) == PackageManager.PERMISSION_GRANTED){
                galleryLauncher.launch("image/*")
            }else{
                permissionLauncher.launch(permission)
            }
        })


    }

}

fun resizeImage(context: Context, uri: Uri, maxWidth: Int, maxHeight: Int) : ByteArray? {
    return try {
        val inputStream = context.contentResolver.openInputStream(uri)
        val originalBitmap = BitmapFactory.decodeStream(inputStream)

        val ratio = originalBitmap.width.toFloat() / originalBitmap.height.toFloat()

        var width = maxWidth
        var height = (width / ratio).toInt()

        if (height > maxHeight) {
            height = maxHeight
            width = (height * ratio).toInt()
        }

        val resizedBitmap = Bitmap.createScaledBitmap(originalBitmap,width,height,false)

        val byteArrayOutputStream = ByteArrayOutputStream()
        resizedBitmap.compress(Bitmap.CompressFormat.JPEG, 100,byteArrayOutputStream)
        byteArrayOutputStream.toByteArray()
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}