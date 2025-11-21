package com.example.playstore

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.PagerSnapHelper

class SectionAdapter(private val sections: List<Section>) :
    RecyclerView.Adapter<SectionAdapter.SectionViewHolder>() {

    inner class SectionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titleText: TextView = itemView.findViewById(R.id.sectionTitle)
        val moreIcon: View = itemView.findViewById(R.id.moreIcon)
        val appsRecyclerView: RecyclerView = itemView.findViewById(R.id.appsRecyclerView)
        val arrowButton: ImageView = itemView.findViewById(R.id.arrowButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SectionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_section, parent, false)
        return SectionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SectionViewHolder, position: Int) {
        val section = sections[position]
        holder.titleText.text = section.title

        when {
            section.title == "Sponsored • Suggested for you" -> {
                val layoutManager = LinearLayoutManager(
                    holder.itemView.context, LinearLayoutManager.HORIZONTAL, false
                )
                holder.appsRecyclerView.layoutManager = layoutManager
                holder.appsRecyclerView.isNestedScrollingEnabled = false
                holder.appsRecyclerView.adapter = GroupThreeAdapter(section.groups)
                //holder.arrowButton.visibility = View.VISIBLE

                holder.appsRecyclerView.clipToPadding = false
                holder.appsRecyclerView.setPadding(48, 0, 48, 0)
                holder.appsRecyclerView.scrollToPosition(0)

                // Thêm SnapHelper để tự động snap khi kéo qua 50%
                val snapHelper = PagerSnapHelper()
                snapHelper.attachToRecyclerView(holder.appsRecyclerView)
            }
            section.type == SectionType.VERTICAL_LIST -> {
                holder.appsRecyclerView.layoutManager = LinearLayoutManager(holder.itemView.context)
                holder.appsRecyclerView.isNestedScrollingEnabled = false
                holder.appsRecyclerView.adapter = AppVerticalAdapter(section.apps)
                holder.arrowButton.visibility = View.GONE
            }
            section.type == SectionType.HORIZONTAL_SCROLL -> {
                holder.appsRecyclerView.layoutManager = LinearLayoutManager(
                    holder.itemView.context, LinearLayoutManager.HORIZONTAL, false
                )
                holder.appsRecyclerView.adapter = AppHorizontalAdapter(section.apps)
                holder.arrowButton.visibility = View.VISIBLE
            }
        }
    }

    override fun getItemCount() = sections.size
}