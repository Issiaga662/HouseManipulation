package com.example.projet

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.ListView
import com.angegabriel.projet.Api
import com.example.androidtp2.DevicesActivity
import com.example.androidtp2.HouseAdapter
import com.example.androidtp2.HouseData

class OrdersActivity : AppCompatActivity() {
    var token: String? = null
    private lateinit var adapter: HouseAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_orders)
        getToken()
        getHouses()
    }

    public fun getToken()
    {
        val sharedPref = getSharedPreferences("APP_PREF", MODE_PRIVATE)
        token = sharedPref.getString("TOKEN", null)
    }

    public fun getHouses() {


        Api().get<List<HouseData>>(
            "https://polyhome.lesmoulinsdudev.com/api/houses",
            ::getHousesSuccess,
            token
        )
    }

    fun getHousesSuccess(responseCode:Int, houseDatas: List<HouseData>?) {

        //vu qu'on modifie l'UI
        runOnUiThread {

            Log.d("response ", "" + responseCode)

            if(responseCode == 200 && houseDatas != null) {

                val lstOrder = findViewById<ListView>(R.id.lstOrders)

                adapter = HouseAdapter(this, houseDatas)
                lstOrder.adapter = adapter
            }
        }
    }

    public fun goToDevices(house: HouseData) {
        val intent = Intent(this, DevicesActivity::class.java);
        intent.putExtra("HOUSE_ID", house.houseId)
        intent.putExtra("STATUS", house.owner)
        startActivity(intent);
    }
}