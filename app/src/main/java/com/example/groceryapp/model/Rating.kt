package com.example.groceryapp.model

import android.os.Parcel
import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class Rating(
    val count: Int,
    val rate: Double
): Parcelable