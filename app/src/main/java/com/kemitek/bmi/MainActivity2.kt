package com.kemitek.bmi

import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.kemitek.bmi.databinding.ActivityMainBinding
import android.view.View
import android.widget.Toast
import androidx.compose.material3.AlertDialog

class MainActivity2 : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
//        setContentView(R.layout.activity_main)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    fun calcu(view: View) {
        var message = "Calculation..."
        if (!binding.weight.text.toString().equals("")) {
            val wei = binding.weight.text.toString().toFloat()
            Log.d("MainActivity2",wei.toString())  //debug
            if (!binding.height.text.toString().equals("")) {
                val hei = binding.height.text.toString().toFloat()
                Log.d("MainActivity2",hei.toString())  //debug
                val bmi = wei / (hei * hei)
                Log.d("MainActivity2",bmi.toString())  //debug
                message = "BMI: " + bmi.toString()
            } else {
                message = "Enter height!"
                Toast.makeText(this,
                    "Please enter height", Toast.LENGTH_LONG).show()
            }
        } else {
            message = "Enter weight!"
            Toast.makeText(this,
                "Please enter weight", Toast.LENGTH_LONG).show()
        }

        AlertDialog.Builder(this)
            .setTitle("Info")
            .setMessage(message)
            .setPositiveButton("OK",null)
            .show()

    }

}