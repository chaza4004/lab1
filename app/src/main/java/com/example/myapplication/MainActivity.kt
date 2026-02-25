package com.example.myapplication


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.DividerItemDecoration

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        val restaurantList = listOf(
            Restaurant(
                "Babel",
                "Luxury Lebanese dining with seaside view.",
                R.drawable.babel
            ),
            Restaurant(
                "Em Sherif",
                "Traditional Lebanese fine dining.",
                R.drawable.emsherif
            ),
            Restaurant(
                "Kababji",
                "Famous for grilled meats and shawarma.",
                R.drawable.kababji
            ),
            Restaurant(
                "Al Falamanki",
                "Authentic Lebanese breakfast & mezze.",
                R.drawable.falamanki
            ),
            Restaurant(
                "Burj Al Hamam",
                "Classic Lebanese cuisine since 1958.",
                R.drawable.burj_al_hamam
            )
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = RestaurantAdapter(restaurantList)

        recyclerView.addItemDecoration(
            DividerItemDecoration(this, DividerItemDecoration.VERTICAL)
        )
    }
}