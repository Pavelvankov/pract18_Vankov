package com.example.pact18_2_vankov

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val btnSimple: Button = findViewById(R.id.btnSimple)
        val btnWithAction: Button = findViewById(R.id.btnWithAction)
        val btnCustomColor: Button = findViewById(R.id.btnCustomColor)


        btnSimple.setOnClickListener { view: View ->
            Snackbar.make(view, "Это простой Snackbar", Snackbar.LENGTH_SHORT).show()
        }


        btnWithAction.setOnClickListener { view: View ->
            Snackbar.make(view, "Сообщение с кнопкой", Snackbar.LENGTH_LONG)
                .setAction("OK") {
                    Toast.makeText(this, "Нажата кнопка Snackbar", Toast.LENGTH_SHORT).show()
                }
                .show()
        }


        btnCustomColor.setOnClickListener { view: View ->
            val snackbar = Snackbar.make(view, "Цветной Snackbar", Snackbar.LENGTH_LONG)
            snackbar.setAction("CLOSE") {
                snackbar.dismiss()
            }
            snackbar.setActionTextColor(Color.YELLOW) // цвет кнопки
            snackbar.view.setBackgroundColor(Color.parseColor("#FF5722")) // цвет фона
            snackbar.show()
        }
    }
}