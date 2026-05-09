package com.example.groceryapp

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.groceryapp.databinding.ActivityCartBinding
import com.example.groceryapp.model.CategoryItem

class CartActivity : AppCompatActivity() {
    var count = 1
    lateinit var binding : ActivityCartBinding
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val item = intent.getParcelableExtra("item", CategoryItem::class.java)
        Glide.with(this).load(item?.image).into(binding.ivItem)

        binding.tvTitle.setText(item?.title)
        binding.tvDesc.setText(item?.description)
        binding.tvPrice.setText(item?.price)
        binding.tvCount.text = count.toString()
        Log.d("cart", "Item = $item")
        val price = item?.price?.toDoubleOrNull() ?: 0.0
        binding.tvTotal.text = "Total Price ${count * price}"

        binding.ivAdd.setOnClickListener {
            count++
            updateValue(count, price)
        }
        binding.ivMinuys.setOnClickListener {
            if (count>1){
                count--
                updateValue(count, price)
            }else{
                Toast.makeText(this, "Sorry u can't clear this", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnBuy.setOnClickListener {
            Toast.makeText(this, "Thanks for buying Product", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }
    }

    private fun updateValue(count: Int, price: Double) {
        binding.tvCount.text = count.toString()
        binding.tvTotal.text = "Total Price ${count * price}"
    }
}