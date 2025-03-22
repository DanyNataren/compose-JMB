package com.daniel.holamundo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.daniel.holamundo.presentation.components.*
import com.daniel.holamundo.ui.theme.HolaMundoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var darkmode = remember { mutableStateOf(false) }
            HolaMundoTheme(
                darkTheme = darkmode.value
            ) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Content(innerPadding, darkmode)
                }
            }
        }
    }
}

@Composable
fun Content(paddingValues: PaddingValues = PaddingValues(16.dp), darkMode: MutableState<Boolean>) {
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxWidth()
            .fillMaxHeight()
            .wrapContentSize(Alignment.Center),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        NormalButtonDisabled()
        SpaceY(5.dp)
        NormalButton()
        SpaceY(5.dp)
        TextButtonExample()
        SpaceY(5.dp)
        OutlinedButtonExample()
        SpaceY(5.dp)
        IconButtonExample()
        SpaceY(5.dp)
        SwitchButtonExample()
        SpaceY(5.dp)
        DarkMode(darkMode)
        FloatingAction()
    }
}

