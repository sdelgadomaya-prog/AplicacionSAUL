package com.example.aplicacionsaul
import android.app.PendingIntent
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Ejercicio2Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio2)

        //buscamos el botón de la pantalla
        val boton = findViewById<Button>(R.id.botonIniciar)

        boton.setOnClickListener {
            //evitamos pulsarlo más de una vez
            boton.isEnabled = false

            //indicamos qué pantalla queremos abrir
            val intent = Intent(this, Destino2Activity::class.java)
            //Preparamos la acción
            val pendiente = PendingIntent.getActivity(
                this,
                2,
                intent,
                PendingIntent.FLAG_IMMUTABLE
            )

            //avisamos al usuario
            Toast.makeText(this, "Espera 5 segundos", Toast.LENGTH_SHORT).show()

            //esperamos 5 segundos
            Handler(Looper.getMainLooper()).postDelayed({
                //ejecutamos la acción
                pendiente.send()
                //volvemos a activar el botón
                boton.isEnabled = true

            }, 5000)
        }
    }
}
