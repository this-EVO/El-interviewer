package com.evo.elinterviewer

val allQuestions = listOf(
    Question(
        text = "What is the primary difference between Margin and Padding in Android Views?",
        imageId = null,
        level = QuestionLevel.EASY
    ),
    Question(
        text = "What is the main purpose of the AndroidManifest.xml file in an Android project?",
        imageId = null,
        level = QuestionLevel.EASY
    ),
    Question(
        text = "Which units of measurement should be used for Text Size and Layout Dimensions, and why?",
        imageId = null,
        level = QuestionLevel.EASY
    ),
    Question(
        text = "What is the difference between match_parent and wrap_content when defining View dimensions?",
        imageId = null,
        level = QuestionLevel.EASY
    ),
    Question(
        text = "When exactly is the onDestroy() method called in the Activity Lifecycle?",
        imageId = null,
        level = QuestionLevel.EASY
    ),
    Question(
        text = "What is Android Jetpack, and what are the main benefits of using its suite of libraries?",
        imageId = null,
        level = QuestionLevel.MED
    ),
    Question(
        text = "How do LinearLayout and ConstraintLayout compare in terms of performance when building complex UIs?",
        imageId = null,
        level = QuestionLevel.MED
    ),
    Question(
        text = "What happens to an Activity and its Lifecycle callbacks during a configuration change like screen rotation?",
        imageId = null,
        level = QuestionLevel.MED
    ),
    Question(
        text = "What is the difference between android:visibility=\"gone\" and android:visibility=\"invisible\"?",
        imageId = null,
        level = QuestionLevel.MED
    ),
    Question(
        text = "What are the key advantages of ViewBinding over traditional findViewById?",
        imageId = null,
        level = QuestionLevel.MED
    ),
    Question(
        text = "What is Layout Overdraw, and how can you minimize it to optimize UI performance?",
        imageId = null,
        level = QuestionLevel.HARD
    ),
    Question(
        text = "What is the difference between onPause() and onStop()? Why should heavy operations be avoided in onPause()?",
        imageId = null,
        level = QuestionLevel.HARD
    ),
    Question(
        text = "How does the Android system handle an Activity during System-initiated Process Death, and how do you preserve UI State?",
        imageId = null,
        level = QuestionLevel.HARD
    ),
    Question(
        text = "What are Barriers and Guidelines in ConstraintLayout, and when should you use them over fixed dimensions?",
        imageId = null,
        level = QuestionLevel.HARD
    ),
    Question(
        text = "What is the main purpose of the findViewById() method in Android?",
        imageId = null,
        level = QuestionLevel.EASY
    ),
    Question(
        text = "Why do we need to specify the generic type or cast the result of findViewById (e.g., <TextView>)?",
        imageId = null,
        level = QuestionLevel.EASY
    ),
    Question(
        text = "What happens if you pass an invalid or non-existent ID to findViewById()?",
        imageId = null,
        level = QuestionLevel.EASY
    ),
    Question(
        text = "Where inside the Activity Lifecycle should you typically call findViewById() for the first time?",
        imageId = null,
        level = QuestionLevel.EASY
    ),
    Question(
        text = "What happens if you call findViewById() BEFORE calling setContentView() in an Activity?",
        imageId = null,
        level = QuestionLevel.MED
    ),
    Question(
        text = "How does findViewById() search the view tree, and why can calling it frequently inside loops affect performance?",
        imageId = null,
        level = QuestionLevel.MED
    ),
    Question(
        text = "Why is findViewById() considered NOT type-safe or null-safe at compile time?",
        imageId = null,
        level = QuestionLevel.MED
    ),
    Question(
        text = "How can using 'lazy' initialization or 'lateinit var' help when declaring Views with findViewById in Kotlin?",
        imageId = null,
        level = QuestionLevel.MED
    ),
    Question(
        text = "Explain the internal mechanism of how findViewById traverses the View Hierarchy (Depth-First Search).",
        imageId = null,
        level = QuestionLevel.HARD
    ),
    Question(
        text = "How can holding a strong reference to a View found via findViewById cause a Memory Leak if the Activity is recreated?",
        imageId = null,
        level = QuestionLevel.HARD
    ),


    Question(
        text = "In the XML layout code shown above, why won't the text 'Hello' and the red text color appear when the app runs on a real device?",
        imageId = R.drawable.img_question_1,
        level = QuestionLevel.EASY
    ),

    Question(
        text = "What is the main purpose of using the 'AppCompatActivity' from 'androidx' as shown above?",
        imageId = R.drawable.img_question_2,
        level = QuestionLevel.EASY
    ),

    Question(
        text = "What is the primary role of the 'xmlns:...' namespace declaration in an XML layout file?",
        imageId = R.drawable.img_question_4,
        level = QuestionLevel.EASY
    ),

    Question(
        text = "Can you explain every line  and what is purpose of using it?",
        imageId = R.drawable.img_question_3,
        level = QuestionLevel.MED
    ),

    Question(
        text = "what is purpose of using the 'tools:context=\".MainActivity\"' attribute inside an XML layout file and what if it deleted?",
        imageId = R.drawable.img_question_6,
        level = QuestionLevel.MED
    ),

    Question(
        text = "What is the primary purpose of the Logcat tool shown in the screenshot, and how does filtering by package:mine help during debugging?",
        imageId = R.drawable.img_question_5,
        level = QuestionLevel.HARD
    )
)
