package com.example.groceryapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.groceryapp.adapter.HomeAdapter
import com.example.groceryapp.databinding.ActivityHomeBinding
import com.example.groceryapp.viewmodel.MainViewModel

class HomeActivity : AppCompatActivity() {
    lateinit var binding: ActivityHomeBinding
    private val viewModel: MainViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        initObservers()

        viewModel.getAllproducts()
    }

    private fun initObservers() {
        viewModel.allProducts.observe(this) { products ->
            Log.d("mtag", "Data $products")
            binding.rvProducts.layoutManager = LinearLayoutManager(this)
            val adapter = HomeAdapter(this, products)
            binding.rvProducts.adapter = adapter

            adapter.onItemClick = { item ->
                val intent = Intent(this, CartActivity::class.java)
                intent.putExtra("item", item)
                startActivity(intent)
            }
        }

    }
}