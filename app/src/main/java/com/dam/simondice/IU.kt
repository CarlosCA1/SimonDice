package com.dam.simondice

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun IU() {
    Botonera()
}

/**
 * Botones de colores
 */
@Composable
fun Botonera() {
    // Usa una Columna para apilar las filas verticalmente
    Column(
        modifier = Modifier.fillMaxSize(),
        // Opcional: Centra todo el contenido en la pantalla
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // PRIMERA FILA: Botones de puntuación
        Row {
            BotonScore()
        }
        // SEGUNDA FILA: Botones de colores (rojo, verde)
        Row {
            for (color in Colores1.values()) {
                Log.d("Juego", "Botonera: ${color.ordinal}")
                Boton(color)
            }
        }
        // TERCERA FILA: Botones de colores (azul, amarillo)
        Row {
            for (color in Colores2.values()) {
                Log.d("Juego", "Botonera: ${color.ordinal}")
                Boton2(color)
            }
        }

        // CUARTA FILA: Botón de Start
        Row {
            BotonStart()
        }
    }
}

@Composable
fun BotonScore() {
    Button(
        colors= ButtonDefaults.buttonColors(Color.Black),
        onClick = { Log.d("Juego","Click!") },
        shape = RectangleShape,
        modifier = Modifier
            .size((170).dp, (70).dp)
            .padding(15.dp)
    ) {
        // utilizamos el texto del enum
        Text(text = "Score: ", fontSize = 20.sp)
    }
}


@Composable
fun Boton(enum_color: Colores1) {
    Button(
        // utilizamos el color del enum
        colors =  ButtonDefaults.buttonColors(enum_color.color),
        onClick = { Log.d("Juego","Click!") },
        shape = RectangleShape,
        modifier = Modifier
            .size((180).dp, (100).dp)
            .padding(10.dp)
    ) {
        // utilizamos el texto del enum
        Text(text = enum_color.txt, fontSize = 20.sp, color = Color.Black)
    }
}

@Composable
fun Boton2(enum_color: Colores2) {
    Button(
        // utilizamos el color del enum
        colors =  ButtonDefaults.buttonColors(enum_color.color),
        onClick = { Log.d("Juego","Click!") },
        shape = RectangleShape,
        modifier = Modifier
            .size((180).dp, (100).dp)
            .padding(10.dp)
    ) {
        // utilizamos el texto del enum
        Text(text = enum_color.txt, fontSize = 20.sp, color = Color.Black)
    }
}

@Composable
fun BotonStart(){
        Button(
            colors= ButtonDefaults.buttonColors(Color.Black),
            onClick = { Log.d("Juego", "Click!") },
            modifier = Modifier
                .size((130).dp, (70).dp)
                .padding(15.dp)
        ) {
            Text(text = "Start", fontSize = 20.sp)
        }
}

/**
 * Preview de la interfaz de usuario
 */

@Preview(showBackground = true)
@Composable
fun IUPreview() {
    IU()
}