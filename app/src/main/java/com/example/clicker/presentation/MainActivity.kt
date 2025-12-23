package com.example.clicker.presentation

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.clicker.R
import com.example.clicker.data.model.MainViewModel

class MainActivity : AppCompatActivity() {

    private val mainVM: MainViewModel by viewModels()

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val button2 = findViewById<ImageView>(R.id.imageView)
        val textCount = findViewById<TextView>(R.id.count)

        mainVM.count.observe(this) { count ->
            textCount.text = count.toString()
        }

        button2.setOnClickListener {
            mainVM.plus()
        }

        val shopButton = findViewById<Button>(R.id.shopButton)
        val intent = Intent(this, ShopActivity::class.java)
        shopButton.setOnClickListener {
            startActivity(intent)
        }
        val resetButton = findViewById<Button>(R.id.button4)
        resetButton.setOnClickListener { mainVM.reset() }
    }

    override fun onResume() {
        super.onResume()
    }

    override fun onPause() {
        Log.v("OnPause", mainVM.count.value!!.toString())
        super.onPause()
    }
}
