package com.example.myapp

import android.R
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    var myButton: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        myButton = findViewById<Button?>(R.id.myButton)

        myButton!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                // Open SecondActivity when button is clicked
                val intent: Intent = Intent(this@MainActivity, SecondActivity::class.java)
                startActivity(intent)
            }
        })
    }
}