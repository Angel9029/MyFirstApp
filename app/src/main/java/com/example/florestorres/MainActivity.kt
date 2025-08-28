package com.example.florestorres

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.florestorres.ui.theme.FloresTorresTheme
import android.widget.Button
import android.widget.TextView
import android.annotation.SuppressLint
import android.graphics.Color
import android.net.Uri
import android.widget.EditText
class MainActivity : ComponentActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtMensaje = findViewById<TextView>(R.id.txtMensaje)
        val btnSumar = findViewById<Button>(R.id.btnSumar)
        val btnRestar = findViewById<Button>(R.id.btnRestar)
        val btnMultiplicar = findViewById<Button>(R.id.btnMultiplicar)
        val btnDividir = findViewById<Button>(R.id.btnDividir)
        val btnSearch = findViewById<Button>(R.id.btnSearch)
        val edtNumb1 = findViewById<EditText>(R.id.edtNumb1)
        val edtNumb2 = findViewById<EditText>(R.id.edtNumb2)
        val edtSearch = findViewById<EditText>(R.id.edtSearch)
        var result: Float = 0.0f

        btnSearch.setOnClickListener {
            if (edtSearch.text.isEmpty()) {
                txtMensaje.text = "Escribe algun termino"
                txtMensaje.setTextColor(Color.RED)
                return@setOnClickListener
            }

            txtMensaje.setTextColor(Color.BLACK)
            val googleSearchUrl = "https://www.google.com/search?q=${edtSearch.text.toString()}"

            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(googleSearchUrl))

            // Crear unchooser para permitir al usuario elegir la aplicación
            startActivity(Intent.createChooser(intent, "Abrir Google con..."))
        }

        btnSumar.setOnClickListener {
            if (edtNumb1.text.isEmpty() || edtNumb2.text.isEmpty()) {
                txtMensaje.text = "Debes rellenar ambos campos"
                txtMensaje.setTextColor(Color.RED)
                return@setOnClickListener
            }

            txtMensaje.setTextColor(Color.BLACK)

            val numb1 = edtNumb1.text.toString().toFloat()
            val numb2 = edtNumb2.text.toString().toFloat()
            txtMensaje.text = "Calculando resultado..."
            result = numb1 + numb2
            val intente = Intent(this, Pantalla2::class.java)
            intente.putExtra("resultado", result.toString())

            startActivity(intente)
        }

        btnRestar.setOnClickListener {
            if (edtNumb1.text.isEmpty() || edtNumb2.text.isEmpty()) {
                txtMensaje.text = "Debes rellenar ambos campos"
                txtMensaje.setTextColor(Color.RED)
                return@setOnClickListener
            }

            txtMensaje.setTextColor(Color.BLACK)

            val numb1 = edtNumb1.text.toString().toFloat()
            val numb2 = edtNumb2.text.toString().toFloat()
            txtMensaje.text = "Calculando resultado..."
            result = numb1 - numb2
            val intente = Intent(this, Pantalla2::class.java)
            intente.putExtra("resultado", result.toString())

            startActivity(intente)
        }

        btnMultiplicar.setOnClickListener {
            if (edtNumb1.text.isEmpty() || edtNumb2.text.isEmpty()) {
                txtMensaje.text = "Debes rellenar ambos campos"
                txtMensaje.setTextColor(Color.RED)
                return@setOnClickListener
            }

            txtMensaje.setTextColor(Color.BLACK)

            val numb1 = edtNumb1.text.toString().toFloat()
            val numb2 = edtNumb2.text.toString().toFloat()
            txtMensaje.text = "Calculando resultado..."
            result = numb1 * numb2
            val intente = Intent(this, Pantalla2::class.java)
            intente.putExtra("resultado", result.toString())

            startActivity(intente)
        }

        btnDividir.setOnClickListener {
            if (edtNumb1.text.isEmpty() || edtNumb2.text.isEmpty()) {
                txtMensaje.text = "Debes rellenar ambos campos"
                txtMensaje.setTextColor(Color.RED)
                return@setOnClickListener
            }

            txtMensaje.setTextColor(Color.BLACK)

            val numb1 = edtNumb1.text.toString().toFloat()
            val numb2 = edtNumb2.text.toString().toFloat()

            if (numb2 == 0.0f) {
                txtMensaje.text = "El divisor no puede ser igual a cero"
                txtMensaje.setTextColor(Color.RED)
                return@setOnClickListener
            }

            txtMensaje.text = "Calculando resultado..."
            result = numb1 / numb2
            val intente = Intent(this, Pantalla2::class.java)
            intente.putExtra("resultado", result.toString())

            startActivity(intente)
        }
    }
}




@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FloresTorresTheme {
        Greeting("Android")
    }
}