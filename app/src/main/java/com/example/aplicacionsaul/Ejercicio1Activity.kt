package com.example.aplicacionsaul
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Ejercicio1Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio1)

        //buscamos la caja de texto y el botón
        val caja = findViewById<EditText>(R.id.cajaUrl)
        val boton = findViewById<Button>(R.id.botonAbrir)

        //cuando pulsamos el botón
        boton.setOnClickListener {

            //guardamos la URL escrita
            val url = caja.text.toString().trim()
            //comprobamos que sea una URL válida
            val valida = (url.startsWith("https://") ||
                    url.startsWith("http://")) &&
                    Patterns.WEB_URL.matcher(url).matches()

            if (valida) {

                //creamos un Intent para abrir la web
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))

                //abrimos la página en el navegador
                try {
                    startActivity(intent)
                } catch (e: android.content.ActivityNotFoundException) {
                    Toast.makeText(this, "No hay navegador disponible",
                        Toast.LENGTH_SHORT).show()
                }

            } else {//mensaje si no funciona
                Toast.makeText(this, "Introduce una URL válida",
                    Toast.LENGTH_SHORT).show()
            }
        }
    }
}

