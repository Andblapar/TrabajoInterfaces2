package com.example.trabajointerfaces

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.trabajointerfaces.ui.theme.TrabajoInterfacesTheme
import java.nio.file.WatchEvent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GreetingPreview()
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    var counter by rememberSaveable { mutableStateOf(value =0) }

    LazyColumn(
        modifier = Modifier
            .padding(top=0.dp)
            .fillMaxSize()
    ){
        item{
            Image(
                modifier = Modifier.height(600.dp),
                painter = painterResource(id = R.drawable.unnamed),
                contentDescription = "logo"
            )
            Text(text = "nombre", fontSize = 32.sp, color = Color.Blue, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            Text(text = "apellidos", fontSize = 32.sp, color = Color.Red, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            Text(text = "dirección", fontSize = 32.sp, color = Color.Yellow, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            Row{
                Text(text = "Ciudad")
                Text(text = "Calle")
                Text(text = "Portal")
            }
            Text(text = "teléfono", fontSize = 32.sp, color = Color.Green, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            Text(text = counter.toString(), color = Color.Black, modifier= Modifier.padding(start = 10.dp))
            Image(
                modifier = Modifier.clickable{counter++}
                    .padding(top=0.dp),
                painter = painterResource(id = R.drawable.baseline_back_hand_24),
                contentDescription = "mano"
            )
        }
    }
}