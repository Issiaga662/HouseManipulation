package com.example.projet

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import com.angegabriel.projet.Api
import com.example.androidtp2.HouseData
import com.example.androidtp2.LoginData
import com.example.androidtp2.TokenData

class OrdersActivity : AppCompatActivity() {
    var token: String? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_orders)
        getToken()
        initHouse()
    }

    public fun newOrder(view: View)
    {
        val intent = Intent(this, OrderActivity::class.java);
        startActivity(intent);
    }

    fun getToken()
    {
        token = intent.getStringExtra("TOKEN")
    }

    fun initHouse() {


        Api().get<List<HouseData>>(
            "https://polyhome.lesmoulinsdudev.com/api/houses",
            ::initHouseSuccess,
            token
        )
    }

    fun initHouseSuccess(responseCode:Int, houseDatas: List<HouseData>?) {

        Log.d("response ", "" +responseCode)
        if(responseCode == 200) {
            Log.d("identifiant", ""+houseDatas?.joinToString(","))
        }
    }
}