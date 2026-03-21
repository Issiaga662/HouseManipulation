package com.example.androidtp2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.projet.R

class DevicesActivity : AppCompatActivity() {
    var token: String? = null
    private lateinit var adapter: HouseAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.hello)
    }
}