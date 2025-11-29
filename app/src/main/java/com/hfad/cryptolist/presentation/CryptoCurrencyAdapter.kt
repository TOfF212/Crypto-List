package com.hfad.cryptolist.presentation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewParent
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.hfad.cryptolist.R
import com.hfad.cryptolist.domain.CryptoCurrency

class CryptocurrencyAdapter(private var items: List<CryptoCurrency>) : RecyclerView.Adapter<CryptocurrencyAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder{
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item, parent,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int {
        return items.size
    }

    fun updateList(newList: List<CryptoCurrency>){
        items = newList
        notifyDataSetChanged()
    }

    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        fun bind(index: CryptoCurrency){
            Glide.with(itemView.context).load(index.image).dontAnimate().into(itemView.findViewById(R.id.image))
            itemView.findViewById<TextView>(R.id.cryptocurrency).text=index.name
            itemView.findViewById<TextView>(R.id.cryptocurrencyPrice).text="Price: ${index.price}$"

        }

    }
}