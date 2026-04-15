package com.example.inmosoftapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import com.google.firebase.FirebaseApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this) //inicializa firebase
        setContent {
            MenuPrincipal()
        }
    }
}
@Composable
fun MenuPrincipal() {
    var pantalla by remember { mutableStateOf("menu") }

    when (pantalla) {
        "menu" -> Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = { pantalla = "clientes" }) { Text("Clientes") }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { pantalla = "propiedades" }) { Text("Propiedades") }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { pantalla = "pagos" }) { Text("Pagos") }
        }

        "clientes" -> Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ClienteScreen()
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { pantalla = "menu" }) { Text("Volver al menú") }
        }

        "propiedades" -> Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PropiedadScreen()
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { pantalla = "menu" }) { Text("Volver al menú") }
        }

        "pagos" -> Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PagoScreen()
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { pantalla = "menu" }) { Text("Volver al menú") }
        }
    }
}