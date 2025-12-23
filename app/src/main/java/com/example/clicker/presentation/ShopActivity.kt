package com.example.clicker.presentation

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.clicker.R
import com.example.clicker.data.model.MainViewModel

class ShopActivity : AppCompatActivity() {

    private val mainVM: MainViewModel by viewModels()

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_shop)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val textCount = findViewById<TextView>(R.id.count2)
        mainVM.count.observe(this) { count ->
            textCount.text = count.toString()
        }
        val logoX2 = findViewById<TextView>(R.id.x2logo)
        val logoX5 = findViewById<TextView>(R.id.x5logo)
        val logoX25 = findViewById<TextView>(R.id.x25logo)


        logoX2.setOnClickListener {
            if(!mainVM.isUsedX2.value!!){
                mainVM.buyMultiple(2,10, mainVM.isUsedX5)
            }
        }
        logoX5.setOnClickListener {
            if(!mainVM.isUsedX5.value!!){
                mainVM.buyMultiple(5,100, mainVM.isUsedX5)
            }
        }

        val mainButton = findViewById<Button>(R.id.button2)
        val mainIntent = Intent(this, MainActivity::class.java)


        mainButton.setOnClickListener {
            startActivity(mainIntent)
        }
    }
}