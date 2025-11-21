package com.example.playstore

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions

// Adapter cho danh sách dọc (Suggested for you)
class AppVerticalAdapter(private val apps: List<App>) :
    RecyclerView.Adapter<AppVerticalAdapter.AppViewHolder>() {

    inner class AppViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val appIcon: ImageView = itemView.findViewById(R.id.appIcon)
        val appName: TextView = itemView.findViewById(R.id.appName)
        val appCategory: TextView = itemView.findViewById(R.id.appCategory)
        val appRating: TextView = itemView.findViewById(R.id.appRating)
        val appSize: TextView = itemView.findViewById(R.id.appSize)
        val starIcon: ImageView = itemView.findViewById(R.id.starIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_app_vertical, parent, false)
        return AppViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppViewHolder, position: Int) {
        val app = apps[position]

        // Load image từ URL với Glide
        Glide.with(holder.itemView.context)
            .load(app.imageUrl)
            .transition(DrawableTransitionOptions.withCrossFade())
            .centerCrop()
            .into(holder.appIcon)

        holder.appName.text = app.name
        holder.appCategory.text = app.category
        holder.appRating.text = app.rating
        holder.appSize.text = app.size
    }

    override fun getItemCount() = apps.size
}

// Adapter cho danh sách ngang (Recommended for you)
class AppHorizontalAdapter(private val apps: List<App>) :
    RecyclerView.Adapter<AppHorizontalAdapter.AppViewHolder>() {

    inner class AppViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val appIcon: ImageView = itemView.findViewById(R.id.appIconHorizontal)
        val appName: TextView = itemView.findViewById(R.id.appNameHorizontal)
        val appRating: TextView = itemView.findViewById(R.id.appRatingHorizontal)
        val starIcon: ImageView = itemView.findViewById(R.id.starIconHorizontal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_app_horizontal, parent, false)
        return AppViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppViewHolder, position: Int) {
        val app = apps[position]

        // Load image từ URL với Glide
        Glide.with(holder.itemView.context)
            .load(app.imageUrl)
            .transition(DrawableTransitionOptions.withCrossFade())
            .centerCrop()
            .into(holder.appIcon)

        holder.appName.text = app.name
        holder.appRating.text = app.rating
    }

    override fun getItemCount() = apps.size
}