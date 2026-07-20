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
        ),

        ProgrammingLanguage(
            name = "Python",
            developer = "Guido van Rossum",
            releaseYear = 1991,
            typing = "Dynamic",
            paradigm = "Object-Oriented, Procedural, Functional",
            category = "Data Science",
            description = "Python merupakan bahasa pemrograman yang terkenal karena sintaksnya yang sederhana dan mudah dipelajari. Python banyak digunakan dalam bidang data science, machine learning, artificial intelligence, web development, automation, hingga cybersecurity. Dukungan pustaka yang sangat besar membuat Python menjadi salah satu bahasa pemrograman paling populer di dunia.",
            imageResId = R.drawable.ic_phyton
        ),

        ProgrammingLanguage(
            name = "JavaScript",
            developer = "Brendan Eich",
            releaseYear = 1995,
            typing = "Dynamic",
            paradigm = "Event-Driven, Functional, Object-Oriented",
            category = "Web Development",
            description = "JavaScript adalah bahasa pemrograman utama dalam pengembangan website modern. Bersama HTML dan CSS, JavaScript memungkinkan halaman web menjadi interaktif. Saat ini JavaScript juga digunakan untuk backend melalui Node.js, aplikasi mobile, desktop, hingga pengembangan game sehingga menjadi salah satu bahasa dengan ekosistem terbesar.",
            imageResId = R.drawable.ic_javascript
        ),

        ProgrammingLanguage(
            name = "C++",
            developer = "Bjarne Stroustrup",
            releaseYear = 1985,
            typing = "Static",
            paradigm = "Procedural, Object-Oriented, Generic",
            category = "System Programming",
            description = "C++ merupakan pengembangan dari bahasa C yang menambahkan konsep Object-Oriented Programming. Bahasa ini terkenal karena performanya yang sangat tinggi sehingga banyak digunakan dalam pengembangan game engine, sistem operasi, software desktop, embedded system, hingga aplikasi yang membutuhkan efisiensi tinggi.",
            imageResId = R.drawable.ic_cpp
        ),

        ProgrammingLanguage(
            name = "C#",
            developer = "Microsoft",
            releaseYear = 2000,
            typing = "Static",
            paradigm = "Object-Oriented",
            category = "Desktop Development",
            description = "C# dikembangkan oleh Microsoft sebagai bahasa pemrograman modern yang berjalan di atas platform .NET. C# banyak digunakan dalam pengembangan aplikasi desktop Windows, web menggunakan ASP.NET, layanan cloud Azure, serta game menggunakan Unity sehingga menjadi salah satu bahasa favorit di industri software.",
            imageResId = R.drawable.ic_csharp
        ),

        ProgrammingLanguage(
            name = "Go",
            developer = "Google",
            releaseYear = 2009,
            typing = "Static",
            paradigm = "Procedural, Concurrent",
            category = "Backend Development",
            description = "Go atau Golang dikembangkan oleh Google dengan tujuan menghasilkan bahasa yang sederhana namun memiliki performa tinggi. Go terkenal karena kemampuan concurrency melalui goroutine sehingga banyak digunakan dalam pengembangan backend, cloud computing, microservices, dan infrastruktur server berskala besar.",
            imageResId = R.drawable.ic_go
        ),

        ProgrammingLanguage(
            name = "Rust",
            developer = "Mozilla",
            releaseYear = 2010,
            typing = "Static",
            paradigm = "Functional, Concurrent",
            category = "System Programming",
            description = "Rust merupakan bahasa pemrograman modern yang berfokus pada keamanan memori dan performa tinggi tanpa menggunakan garbage collector. Rust banyak digunakan untuk membangun software sistem, browser, embedded system, hingga backend karena mampu mengurangi berbagai bug yang berkaitan dengan memory management.",
            imageResId = R.drawable.ic_rust
        ),

        ProgrammingLanguage(
            name = "Swift",
            developer = "Apple",
            releaseYear = 2014,
            typing = "Static",
            paradigm = "Protocol-Oriented, Object-Oriented",
            category = "iOS Development",
            description = "Swift adalah bahasa pemrograman resmi dari Apple yang digunakan untuk mengembangkan aplikasi iOS, macOS, watchOS, dan tvOS. Swift dirancang agar lebih aman, cepat, dan mudah dipelajari dibandingkan Objective-C sehingga menjadi pilihan utama developer dalam ekosistem Apple.",
            imageResId = R.drawable.ic_swift
        ),

        ProgrammingLanguage(
            name = "Dart",
            developer = "Google",
            releaseYear = 2011,
            typing = "Static",
            paradigm = "Object-Oriented",
            category = "Cross Platform Development",
            description = "Dart dikembangkan oleh Google dan menjadi bahasa utama dalam framework Flutter. Dengan satu codebase, developer dapat membuat aplikasi Android, iOS, Web, Desktop, hingga Embedded. Hot Reload yang dimiliki Flutter membuat proses pengembangan menggunakan Dart menjadi lebih cepat dan produktif.",
            imageResId = R.drawable.ic_dart
        )

    )
}