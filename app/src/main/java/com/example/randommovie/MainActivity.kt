package com.example.randommovie

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import  android.view.View
import android.widget.TextView


class MainActivity : AppCompatActivity() {

    private var movies = mutableListOf<String>()
    private var currentIndex = 0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        movies = resources.getStringArray(R.array.movies).toMutableList()
        movies.shuffle()
    }

    fun onNextClick(view: View) {
        val tvMovie = findViewById<TextView>(R.id.tvMovie)
        if (currentIndex < movies.size) {
            tvMovie.text = movies[currentIndex]
            currentIndex++
        } else {
            tvMovie.text = getString(R.string.no_more_movies)
        }
    }

    fun onClearClick(view: View) {
        movies.shuffle()
        currentIndex = 0
        findViewById<TextView>(R.id.tvMovie).text = getString(R.string.initial_hint)
    }
}
