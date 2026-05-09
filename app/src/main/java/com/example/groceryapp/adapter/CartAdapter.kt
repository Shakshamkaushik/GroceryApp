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
import com.example.groceryapp.R
import com.example.groceryapp.model.CategoryItem

class CartAdapter(val context: Context, val products: List<CategoryItem>) : RecyclerView.Adapter<CartAdapter.MyCartViewAdapter>() {

    var onItemClick :((CategoryItem)-> Unit)? = null
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyCartViewAdapter {
        val view = LayoutInflater.from(context).inflate(R.layout.cart_item, parent,false)
        return MyCartViewAdapter(view)
    }

    override fun onBindViewHolder(
        holder: MyCartViewAdapter,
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

    inner class MyCartViewAdapter(itemView : View): RecyclerView.ViewHolder(itemView){
        val ivProduct = itemView.findViewById<ImageView>(R.id.ivProduct)
        val ivAdd = itemView.findViewById<ImageView>(R.id.ivAdd)
        val ivMinus = itemView.findViewById<ImageView>(R.id.ivMinuys)
        val tvTitle = itemView.findViewById<TextView>(R.id.tvTitle)
        val tvCount = itemView.findViewById<TextView>(R.id.tvCount)
        val tvDesc = itemView.findViewById<TextView>(R.id.tvDesc)
        val tvPrice = itemView.findViewById<TextView>(R.id.tvPrice)
        val btnAddToCart = itemView.findViewById<Button>(R.id.btnAddToCart)
    }
}