package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity // Должно быть это
import android.os.Bundle

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main) // Убедитесь, что макет называется main
    }
}