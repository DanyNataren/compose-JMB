package com.daniel.corutinesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.daniel.corutinesapp.ui.theme.CorutinesAppTheme
import com.daniel.corutinesapp.viewModels.ItemsViewModel
import com.daniel.corutinesapp.viewModels.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModel: ItemsViewModel by viewModels()
        enableEdgeToEdge()
        setContent {
            CorutinesAppTheme {
                Scaffold {
                    ItemsView(it, viewModel)
                }
            }
        }
    }
}

@Composable
fun Content(paddingValues: PaddingValues, viewModel: MainViewModel) {
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ColorButton()
        if (viewModel.isLoading) CircularProgressIndicator()
        else {
            Text(viewModel.resultState)
            Button(onClick = {
                viewModel.fetchData()
            }) {
                Text("Call API")
            }
        }
    }
}

@Composable
fun ColorButton() {
    var color by remember { mutableStateOf(false) }
    Button(
        onClick = { color = !color }, colors = ButtonDefaults.buttonColors(
            containerColor = if (color) Color.Blue else Color.Red
        )
    ) {
        Text("Change color")
    }
}


@Composable
fun ItemsView(paddingValues: PaddingValues, viewModel: ItemsViewModel) {
    val itemList by viewModel.itemList.collectAsState()

//    LaunchedEffect(Unit) {
//        viewModel.fetchData()
//    }
    if (viewModel.isLoading || itemList.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            items(itemList){
                Text(it.name)
            }
        }
    }
}