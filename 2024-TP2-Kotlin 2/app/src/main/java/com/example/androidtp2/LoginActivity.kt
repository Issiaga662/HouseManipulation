package com.example.projet

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.EditText
import com.angegabriel.projet.Api
import com.example.androidtp2.LoginData
import com.example.androidtp2.TokenData

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        findViewById<EditText>(R.id.txtMail).setText("monsieur@gmail.com")
        findViewById<EditText>(R.id.txtPassword).setText("123456789")
    }

    public fun registerNewAccount(view: View)
    {
        val intent = Intent(this, RegisterActivity::class.java);
        startActivity(intent);
    }

    fun login(view: View) {

        val mail = findViewById<EditText>(R.id.txtMail).text.toString()
        val password = findViewById<EditText>(R.id.txtPassword).text.toString()


        val loginData = LoginData(
            login = mail,
            password = password
        )
        Api().post<LoginData, TokenData>(
            "https://polyhome.lesmoulinsdudev.com/api/users/auth",
            loginData,
            ::loginSuccess
        )
    }

    public fun loginSuccess(responseCode:Int,tokenData: TokenData?)
    {

        if (responseCode == 200 ) {
            val token = tokenData?.token
            //stockage du token localement
            val sharedPref = getSharedPreferences("APP_PREF", MODE_PRIVATE)
            sharedPref.edit().putString("TOKEN", token).apply()

            val intent = Intent(this, OrdersActivity::class.java)

            startActivity(intent)


        }
    }

}