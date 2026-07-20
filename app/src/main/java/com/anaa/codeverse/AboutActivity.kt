package com.anaa.codeverse

import android.os.Bundle
import android.view.TextureView
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AboutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        val imgProfile = findViewById<ImageView>(R.id.imgProfile)
        val tvName = findViewById<TextView>(R.id.tvAboutName)
        val tvEmail = findViewById<TextView>(R.id.tvAboutEmail)

        tvName.text = "Febriana Tri H"
        tvEmail.text = "febrianatri428@gmail.com"
    }
}