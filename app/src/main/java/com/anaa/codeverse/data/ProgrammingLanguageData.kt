package com.anaa.codeverse.data

import com.anaa.codeverse.R

object ProgrammingLanguageData {

    val languages = listOf(
        ProgrammingLanguage(
            name = "Kotlin",
            developer = "JetBrains",
            releaseYear = 2016,
            typing = "Static",
            paradigm = "Object-Oriented, Functional",
            category = "Android Development",
            description = "Kotlin adalah bahasa pemrograman modern yang dikembangkan oleh JetBrains dan secara resmi didukung oleh Google untuk pengembangan aplikasi Android. Kotlin menawarkan sintaks yang lebih ringkas, aman dari NullPointerException, serta interoperabilitas penuh dengan Java sehingga sangat populer di kalangan Android Developer.",
            imageResId = R.drawable.ic_kotlin
        ),

        ProgrammingLanguage(
            name = "Java",
            developer = "Sun Microsystems (Oracle)",
            releaseYear = 1995,
            typing = "Static",
            paradigm = "Object-Oriented",
            category = "General Purpose",
            description = "Java merupakan salah satu bahasa pemrograman paling populer di dunia. Java banyak digunakan untuk pengembangan aplikasi Android, desktop, backend, hingga enterprise karena memiliki konsep Write Once, Run Anywhere melalui Java Virtual Machine atau JVM.",
            imageResId = R.drawable.ic_java
        )

    )
}