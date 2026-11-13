package com.example.aplicacionsaul
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
class Ejercicio5Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio5)

        //pantalla donde mostramos los números
        val pantalla = findViewById<TextView>(R.id.pantalla)
        //guardamos el primer número y la operación
        var primero = 0.0
        var operacion = ""
        var nuevo = true
        //lista de botones numéricos del 0 al 9
        val numeros = listOf(
            R.id.n0, R.id.n1, R.id.n2, R.id.n3, R.id.n4,
            R.id.n5, R.id.n6, R.id.n7, R.id.n8, R.id.n9
        )

        //cada botón escribe su número en pantalla
        numeros.forEachIndexed { numero, id ->
            findViewById<Button>(id).setOnClickListener {

                if (nuevo || pantalla.text.toString() == "0"
                    || pantalla.text.toString() == "Error") {
                    pantalla.text = numero.toString()
                } else {
                    pantalla.append(numero.toString())
                }

                nuevo = false
            }
        }

        //botón decimal
        findViewById<Button>(R.id.decimal).setOnClickListener {
            if (nuevo) {
                pantalla.text = "0."
                nuevo = false
            } else if (!pantalla.text.contains(".")) {
                pantalla.append(".")
            }
        }

        //función para guardar la operación elegida
        fun elegirOperacion(simbolo: String) {
            val valor = pantalla.text.toString().toDoubleOrNull()
                ?: return

            primero = valor
            operacion = simbolo
            nuevo = true
        }

        //botones de operaciones
        findViewById<Button>(R.id.sumar).setOnClickListener {
            elegirOperacion("+")
        }
        findViewById<Button>(R.id.restar).setOnClickListener {
            elegirOperacion("-")
        }
        findViewById<Button>(R.id.multiplicar).setOnClickListener {
            elegirOperacion("*")
        }
        findViewById<Button>(R.id.dividir).setOnClickListener {
            elegirOperacion("/")
        }

        //botón igual: calcula el resultado
        findViewById<Button>(R.id.igual).setOnClickListener {
            val segundo = pantalla.text.toString().toDoubleOrNull()
            if (segundo != null && operacion.isNotEmpty()) {

                if (operacion == "/" && segundo == 0.0) {
                    pantalla.text = "Error"
                } else {
                    val resultado = when (operacion) {
                        "+" -> primero + segundo
                        "-" -> primero - segundo
                        "*" -> primero * segundo
                        "/" -> primero / segundo
                        else -> 0.0
                    }
                    pantalla.text = if (resultado % 1.0 == 0.0) {// Quitamos el .0 si el resultado es entero
                        resultado.toLong().toString()
                    } else {
                        resultado.toString()
                    }
                }
                operacion = ""
                nuevo = true
            }
        }
        findViewById<Button>(R.id.borrar).setOnClickListener {//botón C: borra todo y reinicia la calculadora
            pantalla.text = "0"
            primero = 0.0
            operacion = ""
            nuevo = true
        }
    }
}

