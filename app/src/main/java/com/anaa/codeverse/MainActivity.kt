package com.anaa.codeverse

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.anaa.codeverse.adapter.ProgrammingLanguageAdapter
import com.anaa.codeverse.data.ProgrammingLanguageData

class MainActivity : AppCompatActivity() {

    private lateinit var rvProgrammingLanguage: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvProgrammingLanguage = findViewById(R.id.rvProgrammingLanguage)

        val adapter = ProgrammingLanguageAdapter(
            ProgrammingLanguageData.languages
        )

        rvProgrammingLanguage.layoutManager = LinearLayoutManager(this)
        rvProgrammingLanguage.adapter = adapter
    }
}