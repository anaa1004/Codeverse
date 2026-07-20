package com.anaa.codeverse

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val imgDetail = findViewById<ImageView>(R.id.imgDetail)
        val tvName = findViewById<TextView>(R.id.tvDetailName)
        val tvDeveloper = findViewById<TextView>(R.id.tvDetailDeveloper)
        val tvRelease = findViewById<TextView>(R.id.tvDetailRelease)
        val tvTyping = findViewById<TextView>(R.id.tvDetailTyping)
        val tvParadigm = findViewById<TextView>(R.id.tvDetailParadigm)
        val tvCategory = findViewById<TextView>(R.id.tvDetailCategory)
        val tvDescription = findViewById<TextView>(R.id.tvDetailDescription)
        val btnShare = findViewById<Button>(R.id.action_share)

        val name = intent.getStringExtra("NAME")
        val developer = intent.getStringExtra("DEVELOPER")
        val releaseYear = intent.getIntExtra("RELEASE_YEAR", 0)
        val typing = intent.getStringExtra("TYPING")
        val paradigm = intent.getStringExtra("PARADIGM")
        val category = intent.getStringExtra("CATEGORY")
        val description = intent.getStringExtra("DESCRIPTION")
        val image = intent.getIntExtra("IMAGE", 0)

        imgDetail.setImageResource(image)
        tvName.text = name
        tvDeveloper.text = "Developer: $developer"
        tvRelease.text = "Release Year: $releaseYear"
        tvTyping.text = "Typing: $typing"
        tvParadigm.text = "Paradigm: $paradigm"
        tvCategory.text = "Category: $category"
        tvDescription.text = description
        btnShare.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND)

            shareIntent.type = "text/plain"

            shareIntent.putExtra(
                Intent.EXTRA_TEXT,
                """
                $name
                
                Developer: $developer
                Category: $category
                
                $description
                """.trimIndent()
            )

            startActivity(
                Intent.createChooser(
                    shareIntent, "Share via"
                )
            )
        }
    }
}