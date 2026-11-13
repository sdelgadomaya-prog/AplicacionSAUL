package com.example.aplicacionsaul
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
class Ejercicio3Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio3)

        //buscamos los 3 botones
        val boton1 = findViewById<Button>(R.id.botonPantalla1)
        val boton2 = findViewById<Button>(R.id.botonPantalla2)
        val boton3 = findViewById<Button>(R.id.botonPantalla3)

        boton1.setOnClickListener {//abrimos la pantalla 1
            val intent = Intent(this, Pantalla1Activity::class.java)
            startActivity(intent)
        }
        boton2.setOnClickListener {//abrimos la pantalla 2
            val intent = Intent(this, Pantalla2Activity::class.java)
            startActivity(intent)
        }
        boton3.setOnClickListener {//abrimos la pantalla 3
            val intent = Intent(this, Pantalla3Activity::class.java)
            startActivity(intent)
        }
    }
}

