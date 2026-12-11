package com.example.versin12.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.versin12.R
import com.example.versin12.models.Cafeteria

class AdapterCafeteria(
    var listCafeterias: MutableList<Cafeteria>,
    var deleteOnClick: (Int) -> Unit,
    var updateOnClick: (Int) -> Unit
) : RecyclerView.Adapter<ViewHCafeteria>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHCafeteria {
        val layoutInflater = LayoutInflater.from(parent.context)
        return ViewHCafeteria(
            layoutInflater.inflate(R.layout.item_cafeteria, parent, false),
            deleteOnClick,
            updateOnClick
        )
    }

    override fun onBindViewHolder(holder: ViewHCafeteria, position: Int) {
        holder.renderize(listCafeterias[position])
    }

    override fun getItemCount(): Int = listCafeterias.size
}