package com.daniel.holamundo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daniel.holamundo.ui.theme.HolaMundoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HolaMundoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Content(innerPadding)
                }
            }
        }
    }
}

val items =
    listOf<Color>(
        Color.Red,
        Color.Yellow,
        Color.Black,
        Color.Cyan,
        Color.DarkGray,
        Color.Magenta,
        Color.Green
    )

val buttonName = "Likes";

/*
* Modifiers:
* - position
*   - width
*   - height
* - functionality:
*   - click
*   - scroll
* - of appearance:
*   - background
*   - padding
*   - border
* - listeners:
*   - onKeyEvent
* */

@Composable
fun Content(paddingValues: PaddingValues = PaddingValues(16.dp)) {
    var likes by remember { mutableIntStateOf(0) }
    Surface(
        modifier = Modifier.padding(paddingValues)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .wrapContentSize(Alignment.Center)
                .padding(horizontal = 5.dp)
        ) {
            CustomText("Bienvenido")
            Space()
            CustomText("a")
            Space()
            CustomText("Jetpack")
            Space()
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                items.forEach {
                    item {
                        Circle(it)
                        Spacer(modifier = Modifier.width(10.dp))
                    }
                }
            }
            Space()
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {
                        likes++
                    }
                ) {
                    Text(buttonName)
                }
                Space()
                Result(likes)
            }
        }
    }
}

@Composable
fun Result(likes: Int) {
    Text(text = "$likes", fontWeight = FontWeight.Bold, fontSize = 50.sp)
}

@Composable
fun Space() {
    Spacer(modifier = Modifier.padding(5.dp))
}

@Composable
fun Circle(color: Color) {
    Box(
        modifier = Modifier
            .size(70.dp)
            .background(color, CircleShape)

    )
}

@Preview(showBackground = true)
@Composable()
fun CustomText(text: String = "Hello JetPack") {
    Text(
        text = text,
        color = Color.Red,
        fontWeight = FontWeight.Bold,
        fontSize = 40.sp,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .background(Color.Black)
            .padding(horizontal = 30.dp)
            .fillMaxWidth()
            .clickable {
                println("Hello JetPack")
            }

    )
}