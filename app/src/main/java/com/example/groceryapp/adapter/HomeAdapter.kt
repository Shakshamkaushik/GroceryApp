package com.example.groceryapp.adapter

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.groceryapp.HomeActivity
import com.example.groceryapp.R
import com.example.groceryapp.model.CategoryItem

class HomeAdapter(val context: Context, val products: List<CategoryItem>) : RecyclerView.Adapter<HomeAdapter.MyHomeViewAdapter>() {

    var onItemClick :((CategoryItem)-> Unit)? = null
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyHomeViewAdapter {
       val view = LayoutInflater.from(context).inflate(R.layout.home_item, parent,false)
        return MyHomeViewAdapter(view)
    }

    override fun onBindViewHolder(
        holder: MyHomeViewAdapter,
        position: Int
    ) {
        Log.d("mTag", "Inside Adapter")
        val item = products.get(position)
        Glide.with(context).load(item.image).into(holder.ivProduct)

        holder.tvTitle.setText(item.title)
        holder.tvDesc.setText(item.description)
        holder.tvPrice.setText(item.price)

        holder.btnAddToCart.setOnClickListener {
            onItemClick?.invoke(item)
        }

    }

    override fun getItemCount(): Int {
       return products.size
    }

    inner class MyHomeViewAdapter(itemView : View): RecyclerView.ViewHolder(itemView){
        val ivProduct = itemView.findViewById<ImageView>(R.id.ivProduct)
        val tvTitle = itemView.findViewById<TextView>(R.id.tvTitle)
        val tvDesc = itemView.findViewById<TextView>(R.id.tvDesc)
        val tvPrice = itemView.findViewById<TextView>(R.id.tvPrice)
        val btnAddToCart = itemView.findViewById<Button>(R.id.btnAddToCart)
    }
}