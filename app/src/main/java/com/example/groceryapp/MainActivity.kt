package com.example.groceryapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.groceryapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.btnLogin.setOnClickListener {
            if (binding.etNumber.text.length < 10){
                Toast.makeText(this, "Enter Correct Number", Toast.LENGTH_SHORT).show()
            }else{
                binding.llNumber.visibility = View.GONE
                binding.llOtp.visibility = View.VISIBLE
            }
        }

        binding.btnOtp.setOnClickListener {
            if (binding.etOtp.text.toString().equals("1234")){

                Toast.makeText(this, "login successful", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            }else{
                Toast.makeText(this, "Enter Correct Number", Toast.LENGTH_SHORT).show()
            }
        }

    }
}