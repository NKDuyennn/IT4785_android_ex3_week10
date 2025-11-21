package com.example.playstore

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions

class GroupThreeAdapter(private val groups: List<List<App>>) :
    RecyclerView.Adapter<GroupThreeAdapter.VH>() {

    inner class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // App 1
        val icon1: ImageView = itemView.findViewById(R.id.icon1)
        val name1: TextView = itemView.findViewById(R.id.name1)
        val category1: TextView = itemView.findViewById(R.id.category1)
        val rating1: TextView = itemView.findViewById(R.id.rating1)
        val size1: TextView = itemView.findViewById(R.id.size1)

        // App 2
        val icon2: ImageView = itemView.findViewById(R.id.icon2)
        val name2: TextView = itemView.findViewById(R.id.name2)
        val category2: TextView = itemView.findViewById(R.id.category2)
        val rating2: TextView = itemView.findViewById(R.id.rating2)
        val size2: TextView = itemView.findViewById(R.id.size2)
        // App 3
        val icon3: ImageView = itemView.findViewById(R.id.icon3)
        val name3: TextView = itemView.findViewById(R.id.name3)
        val category3: TextView = itemView.findViewById(R.id.category3)
        val rating3: TextView = itemView.findViewById(R.id.rating3)
        val size3: TextView = itemView.findViewById(R.id.size3)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(LayoutInflater.from(parent.context)
            .inflate(R.layout.item_group_three, parent, false))

    override fun onBindViewHolder(holder: VH, pos: Int) {
        val group = groups[pos]

        fun bind(app: App?, icon: ImageView, name: TextView, category: TextView?, size: TextView?, rating: TextView?) {
            if (app != null) {
                Glide.with(holder.itemView.context)
                    .load(app.imageUrl)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .centerCrop()
                    .into(icon)

                name.text = app.name
                category?.text = app.category
                size?.text = app.size
                rating?.text = app.rating

                icon.visibility = View.VISIBLE
                name.visibility = View.VISIBLE
                category?.visibility = View.VISIBLE
                size?.visibility = View.VISIBLE
                rating?.visibility = View.VISIBLE
            } else {
                icon.visibility = View.INVISIBLE
                name.visibility = View.INVISIBLE
                category?.visibility = View.INVISIBLE
                size?.visibility = View.INVISIBLE
                rating?.visibility = View.INVISIBLE
            }
        }

        bind(group.getOrNull(0), holder.icon1, holder.name1, holder.category1, holder.size1, holder.rating1)
        bind(group.getOrNull(1), holder.icon2, holder.name2, holder.category2, holder.size2, holder.rating2)
        bind(group.getOrNull(2), holder.icon3, holder.name3, holder.category3, holder.size3, holder.rating3)
    }

    override fun getItemCount() = groups.size
}