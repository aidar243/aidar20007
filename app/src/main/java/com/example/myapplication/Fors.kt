package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Button // Импортируйте кнопку
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class Fors : Fragment(R.layout.first) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Найдите кнопку в вашем layout (файл first.xml)
        // Замените R.id.your_button_id на реальный ID кнопки из first.xml
        val button = view.findViewById<Button>(R.id.button)

        button.setOnClickListener {
            // 2. Выполняем переход по ID действия из navigation.xml
            findNavController().navigate(R.id.action_mainFragment_to_secondFragment)
        }
    }
}