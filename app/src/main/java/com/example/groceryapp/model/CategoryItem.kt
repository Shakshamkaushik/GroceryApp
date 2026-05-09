package com.example.groceryapp.model

import android.os.Parcel
import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class CategoryItem(
    val category: String,
    val description: String,
    val id: Int,
    val image: String,
    val price: String,
    val rating: Rating,
    val title: String,
    var quanty:Int
): Parcelable
