package com.example.task_6_1_60951m_snv

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextInput: EditText
    private lateinit var buttonCopy: Button
    private lateinit var buttonClose: Button
    private lateinit var textViewOutput: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextInput = findViewById(R.id.editTextInput)
        buttonCopy = findViewById(R.id.buttonCopy)
        buttonClose = findViewById(R.id.buttonClose)
        textViewOutput = findViewById(R.id.textViewOutput)

        // Кнопка "Копировать"
        buttonCopy.setOnClickListener {
            val text = editTextInput.text.toString()
            if (text.isEmpty()) {
                Toast.makeText(this, "Введите текст", Toast.LENGTH_SHORT).show()
            } else {
                textViewOutput.text = text
            }
        }

        // Кнопка "Закрыть"
        buttonClose.setOnClickListener {
            finish()
        }
    }
}