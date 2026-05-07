package com.example.pra5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pra5.ui.theme.Pra5Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Permite usar mejor toda la pantalla
        enableEdgeToEdge()

        // Inicia el contenido visual de la app
        setContent {

            // Aplica el tema visual de la aplicación
            Pra5Theme {

                // Scaffold organiza la estructura principal
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    // Llama a la pantalla principal
                    PantallaCalculadora(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PantallaCalculadora(modifier: Modifier = Modifier) {

    // Guarda el primer número
    var num1 by remember { mutableStateOf("") }

    // Guarda el segundo número
    var num2 by remember { mutableStateOf("") }

    // Guarda el resultado
    var resultado by remember { mutableStateOf("0") }


    // Column organiza todos los elementos verticalmente
    Column(

        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),

        // Centra los elementos horizontalmente
        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        // Título principal
        Text(
            text = "Calculadora Básica",
            style = MaterialTheme.typography.headlineMedium
        )

        // Espacio entre elementos
        Spacer(modifier = Modifier.height(20.dp))

        // Campo para escribir el primer número
        OutlinedTextField(

            value = num1,

            // Guarda lo que escribe el usuario
            onValueChange = { num1 = it },

            // Texto guía
            label = { Text("Primer número") },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Campo para escribir el segundo número
        OutlinedTextField(

            value = num2,

            // Guarda lo que escribe el usuario
            onValueChange = { num2 = it },

            label = { Text("Segundo número") },

            modifier = Modifier.fillMaxWidth()
        )

        Button(

            onClick = {

                // Convierte texto a número
                val n1 = num1.toDoubleOrNull() ?: 0.0
                val n2 = num2.toDoubleOrNull() ?: 0.0

                // Realiza la suma
                resultado = (n1 + n2).toString()
            },

            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp)

        ) {

            Text("Sumar")
        }


        Spacer(modifier = Modifier.height(20.dp))

        // Muestra el resultado en pantalla
        Text(

            text = "Resultado: $resultado",

            style = MaterialTheme.typography.headlineMedium
        )


        // Botón para limpiar datos
        Button(

            onClick = {

                // Reinicia variables
                num1 = ""
                num2 = ""
                resultado = "0"
            },

            modifier = Modifier.padding(top = 10.dp)

        ) {

            Text("Limpiar")
        }
    }
}

// Vista previa dentro de Android Studio
@Preview(showBackground = true, showSystemUi = true)

@Composable
fun PreviewCalculadora() {

    Pra5Theme {

        PantallaCalculadora()
    }
}