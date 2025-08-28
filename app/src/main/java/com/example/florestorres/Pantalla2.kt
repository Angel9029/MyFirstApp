package com.example.florestorres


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
import android.content.Intent

class Pantalla2 : ComponentActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        val txtSaludo = findViewById<TextView>(R.id.txtSaludo)
        val btnVolver = findViewById<Button>(R.id.btnVolver)
        val resultado = intent.getStringExtra("resultado")
        txtSaludo.text = "El resultado es: $resultado"

        btnVolver.setOnClickListener {
            val intente = Intent(this, MainActivity::class.java)
            startActivity(intente)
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
}