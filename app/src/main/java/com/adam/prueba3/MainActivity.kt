package com.adam.prueba3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adam.prueba3.ui.theme.Prueba3Theme
import kotlin.math.roundToInt
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Prueba3Theme {
                AppImagenTexto()
            }
        }
    }
}

@Composable
fun AppImagenTexto() {
    var colorValue by rememberSaveable { mutableIntStateOf(Color.Red.toArgb()) }
    val colorFondo = Color(colorValue)
    
    // Guardamos la posición X e Y con rememberSaveable para que persistan al girar la pantalla
    var offsetX by rememberSaveable { mutableFloatStateOf(0f) }
    var offsetY by rememberSaveable { mutableFloatStateOf(0f) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorFondo)
            .padding(all = 20.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.perra),
            contentDescription = "Imagen de un perro",
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxSize()
        )

        // pointerInput: funcion de extension de Modifier, permite detectar eventos de usuario
        // detectDragGestures: funcion de extension de PointerInput
        // dragAmount: cantidad de desplazamiento o arrastre
        Text(
            text = "Killer Latin King",
            color = Color.Red,
            fontSize = 28.sp,
            fontFamily = FontFamily.Cursive,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.Center)
                .offset {
                    IntOffset(
                        offsetX.roundToInt(),
                        offsetY.roundToInt()
                    )
                }
                .pointerInput(Unit) {
                    detectDragGestures { change, dragAmount ->
                        change.consume()
                        offsetX += dragAmount.x
                        offsetY += dragAmount.y
                    }
                }
        )

        Button(
            onClick = {
                colorValue = Color(
                    red = Random.nextFloat(),
                    green = Random.nextFloat(),
                    blue = Random.nextFloat(),
                    alpha = 1f
                ).toArgb()
            },
            modifier = Modifier.align(Alignment.TopEnd)
        ) {
            Text(
                text = "Cambiar",
                color = Color.White,
                fontSize = 15.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    Prueba3Theme {
        AppImagenTexto()
    }
}