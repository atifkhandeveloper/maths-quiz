package com.yesboss.mathstest


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.yesboss.mathstest.databinding.ItemScoreBinding

import java.text.SimpleDateFormat
import java.util.*

class ScoreAdapter(private val data: List<Score>) : RecyclerView.Adapter<ScoreAdapter.VH>() {

    class VH(val b: ItemScoreBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemScoreBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = data[position]
        holder.b.tvScoreValue.text = "Score: ${item.value}"
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        holder.b.tvMeta.text = "${item.difficulty} • ${item.mode} • ${sdf.format(Date(item.date))}"
    }

    override fun getItemCount(): Int = data.size
}
