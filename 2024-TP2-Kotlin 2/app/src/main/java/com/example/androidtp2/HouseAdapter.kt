package com.example.androidtp2

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.TextView
import com.example.projet.OrdersActivity
import com.example.projet.R


class HouseAdapter(
    val context: Context,
    val houses: List<HouseData>
) : BaseAdapter() {

    override fun getCount(): Int = houses.size

    override fun getItem(position: Int): Any = houses[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {

        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.activity_order, parent, false)

        val house = houses[position]

        val text = if (house.owner)
            "Maison ${house.houseId} (Propriétaire)"
        else
            "Maison ${house.houseId} (Invité)"

        view.findViewById<TextView>(R.id.textView6).text = text

        val button = view.findViewById<Button>(R.id.btnOrder)

        button.setOnClickListener {
            (context as OrdersActivity).goToDevices(house)
        }
        return view
    }
}