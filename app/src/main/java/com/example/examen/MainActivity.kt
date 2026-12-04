package com.example.examen

import android.annotation.SuppressLint
import android.os.Bundle
import android.text.style.BackgroundColorSpan
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.magnifier
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examen.ui.theme.ExamenTheme
import com.example.examen.ui.theme.Typography
import java.lang.Integer.parseInt
import kotlin.math.cosh

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamenTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TopBar()
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PanelEquipo(Goles: Int, equipo: String, shapes: Shapes, modifier: Modifier, colorScheme: ColorScheme, backgroundColorSpan: BackgroundColorSpan, background: Color = Color(0xFF1C1B1F)){
    var goles by remember { mutableStateOf(Goles) }
    Column(
        modifier = Modifier.padding(bottom = 70.dp).fillMaxWidth().clip(shapes.small),
        horizontalAlignment = Alignment.CenterHorizontally
        ) {
        Text (text = equipo, style = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Normal,
            fontSize = 18.sp,
            lineHeight = 28.sp,
            letterSpacing = 0.sp)
        )
        Text(
            text = goles.toString(),
            style = TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.Normal,
                fontSize = 26.sp,
                lineHeight = 24.sp,
                letterSpacing = 0.5.sp
            )
        )
        Button(onClick = { goles += 1}
            , modifier = Modifier.padding(bottom = 7.dp)) {
            Text(text = stringResource(R.string.gol))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(){
    CenterAlignedTopAppBar(
        title ={Text(text = stringResource(R.string.marcador_f_tbol),
        style = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Normal,
            fontSize = 22.sp,
            lineHeight = 28.sp,
            letterSpacing = 0.sp))})
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {
    var localScore by remember { mutableStateOf(0) }
    var visitorScore by remember { mutableStateOf(0) }
    Column(
        modifier = modifier.fillMaxWidth().fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceAround
    ) {
        PanelEquipo(localScore,stringResource(R.string.local),Shapes(), modifier = Modifier.padding(start = 100.dp, end = 50.dp), colorScheme = darkColorScheme(primary = Color.Gray), backgroundColorSpan = BackgroundColorSpan(2))
        PanelEquipo(visitorScore, stringResource(R.string.visitante), Shapes(), modifier = Modifier.padding(start = 100.dp, end = 50.dp), colorScheme = darkColorScheme(primary = Color.Gray), backgroundColorSpan = BackgroundColorSpan(2))
        Button(onClick = {localScore = 0
        visitorScore = 0}) {
            Text(text = stringResource(R.string.reiniciar))
        } }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ExamenTheme { Scaffold(topBar = {
        TopBar()
    }) { }
        Greeting()
    }
}