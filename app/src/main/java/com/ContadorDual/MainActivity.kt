package com.ContadorDual

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    //Propiedad de clase mutable de tipo var que guarda el valor numero del contador
    private var contador = 0
    //Referencia al TextView del numero
    private lateinit var txtNumero: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //Busca y enlaza las vistas definidas en activity_main.xml mediante sus IDs
        txtNumero = findViewById(R.id.NumeroPrincipal)
        val btnSumar = findViewById<Button>(R.id.boton_sumar)
        val btnRestar = findViewById<Button>(R.id.boton_restar)

        //estado inicial: muestra el 0 en negro
        actualizarNumero()
        //Listener del boton +: suma 1 al contador y actualiza el numero
        btnSumar.setOnClickListener {
            contador++
            actualizarNumero()
        }
        //Listener del boton -: resta 1 al contador y actualiza el numero
        btnRestar.setOnClickListener {
            contador--
            actualizarNumero()
        }
    }

    //Funcion privada para no repetir la actualización de texto y color en ambos botones
    private fun actualizarNumero() {
        txtNumero.text = "$contador"
        val color = when {
            contador > 0 -> Color.GREEN
            contador < 0 -> Color.RED
            else -> Color.BLACK
        }
        //aplica el color calculado al texto del numero
        txtNumero.setTextColor(color)
        }
    }