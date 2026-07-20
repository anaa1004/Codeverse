package com.anaa.codeverse.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.anaa.codeverse.DetailActivity
import com.anaa.codeverse.R
import com.anaa.codeverse.data.ProgrammingLanguage

class ProgrammingLanguageAdapter(
    private val listLanguage: List<ProgrammingLanguage>
) : RecyclerView.Adapter<ProgrammingLanguageAdapter.ViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_programming_language, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val language = listLanguage[position]

        holder.imgLanguage.setImageResource(language.imageResId)
        holder.tvName.text = language.name
        holder.tvDeveloper.text = language.developer
        holder.tvCategory.text = language.category

        holder.itemView.setOnClickListener {

            val intent = Intent(
                holder.itemView.context,
                DetailActivity::class.java
            )

            intent.putExtra("NAME", language.name)
            intent.putExtra("DEVELOPER", language.developer)
            intent.putExtra("RELEASE_YEAR", language.releaseYear)
            intent.putExtra("TYPING", language.typing)
            intent.putExtra("PARADIGM", language.paradigm)
            intent.putExtra("CATEGORY", language.category)
            intent.putExtra("DESCRIPTION", language.description )
            intent.putExtra("IMAGE", language.imageResId)

            holder.itemView.context.startActivity(intent)

        }

    }

    override fun getItemCount(): Int {
        return listLanguage.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgLanguage = itemView.findViewById<ImageView>(R.id.imgLanguage)
        val tvName = itemView.findViewById<TextView>(R.id.tvName)
        val tvDeveloper = itemView.findViewById<TextView>(R.id.tvDeveloper)
        val tvCategory = itemView.findViewById<TextView>(R.id.tvCategory)
    }
}