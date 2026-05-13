package com.example.hallisante.data

import android.net.Uri
import androidx.annotation.DrawableRes

data class Product(

    val id: String = java.util.UUID.randomUUID().toString(),

    val name: String,

    val price: Double,

    val category: String,

    @DrawableRes
    val imageRes: Int? = null,

    val imageUri: Uri? = null,

    val artisanName: String = "Local Artisan",

    val description: String =
        "Handcrafted with love by local artisans.",

    val isFavorite: Boolean = false
)