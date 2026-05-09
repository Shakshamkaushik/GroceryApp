package com.example.groceryapp.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.groceryapp.model.CategoryItem
import com.example.groceryapp.retrofit.RetrofitInstance
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val apiService = RetrofitInstance.api


    private val _allProducts = MutableLiveData<List<CategoryItem>>()
    val allProducts: LiveData<List<CategoryItem>> = _allProducts



    fun getAllproducts() {
        viewModelScope.launch{
            try {
                val allProducts = apiService.getAllProducts()

                if (allProducts.isNotEmpty()){
                    _allProducts.value = allProducts
                }
            }
            catch (e: Exception){}
        }
    }
}