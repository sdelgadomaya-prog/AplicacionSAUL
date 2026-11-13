package com.example.aplicacionsaul
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //mostramos el menú principal
        setContentView(R.layout.activity_main)

        //buscamos los 6 botones del XML
        val boton1 = findViewById<Button>(R.id.btnEjercicio1)
        val boton2 = findViewById<Button>(R.id.btnEjercicio2)
        val boton3 = findViewById<Button>(R.id.btnEjercicio3)
        val boton4 = findViewById<Button>(R.id.btnEjercicio4)
        val boton5 = findViewById<Button>(R.id.btnEjercicio5)
        val boton6 = findViewById<Button>(R.id.btnEjercicio6)

        //ejer 1: Abrir una URL
        boton1.setOnClickListener {
            val intent = Intent(this, Ejercicio1Activity::class.java)
            startActivity(intent)
        }

        //ejer 2: Handler y PendingIntent
        boton2.setOnClickListener {
            val intent = Intent(this, Ejercicio2Activity::class.java)
            startActivity(intent)
        }

        //ejer 3: LinearLayout
        boton3.setOnClickListener {
            val intent = Intent(this, Ejercicio3Activity::class.java)
            startActivity(intent)
        }

        //ejer 4: FrameLayout
        boton4.setOnClickListener {
            val intent = Intent(this, Ejercicio4Activity::class.java)
            startActivity(intent)
        }

        //ejer 5: Calculadora
        boton5.setOnClickListener {
            val intent = Intent(this, Ejercicio5Activity::class.java)
            startActivity(intent)
        }

        //ejer 6: Perfil
        boton6.setOnClickListener {
            val intent = Intent(this, Ejercicio6Activity::class.java)
            startActivity(intent)
        }
    }
}


