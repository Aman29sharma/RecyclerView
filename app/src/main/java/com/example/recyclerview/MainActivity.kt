package com.example.recyclerview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    lateinit var myRecyclerView: RecyclerView
    lateinit var newsArrayList : ArrayList<News>


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        myRecyclerView = findViewById(R.id.recyclerView)

        var newsImageArray = arrayOf(
            R.drawable.img1,
            R.drawable.img2,
            R.drawable.img3,
            R.drawable.img4,
            R.drawable.img5,
            R.drawable.img6,
            R.drawable.img7,
            R.drawable.img8,


            )

        var newsHeadingArray = arrayOf(
            "India Launches New AI Policy to Boost Tech Innovation",
            "Stock Market Hits Record High Amid Global Optimism",
            "ISRO Successfully Tests Reusable Launch Vehicle",
            "New Education Policy Brings Major Changes for Engineering Students",
            "Electric Vehicles Sales Surge Across India",
            "Cybersecurity Alert Issued After Major Data Breach",
            "Smart Cities Project Expands to 50 More Cities",
            "Weather Department Predicts Early Monsoon This Year",
            "Cricket Team Prepares for Upcoming World Cup Series",
            "Startups Raise Record Funding in Q1"
        )

        myRecyclerView.layoutManager = LinearLayoutManager(this)
        newsArrayList = arrayListOf<News>()

        for( index in newsImageArray.indices){
            val news = News(newsHeadingArray[index], newsImageArray[index])
            newsArrayList.add(news)
        }


        myRecyclerView.adapter = MyAdapter(newsArrayList, this)
    }
}

data class News(val newsHeading: String, val newsImage: Int)