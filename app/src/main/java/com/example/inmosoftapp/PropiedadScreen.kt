package com.example.inmosoftapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun PropiedadScreen() {
    val db = FirebaseFirestore.getInstance()
    var idPropiedad by remember { mutableStateOf("") }
    var ciudad by remember { mutableStateOf("") }
    var codigo by remember { mutableStateOf("") }
    var estado by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()              // ocupa toda la pantalla
            .padding(16.dp),            // margen interno
        verticalArrangement = Arrangement.Center,   // centra verticalmente
        horizontalAlignment = Alignment.CenterHorizontally // centra horizontalmente
    ) {
        TextField(value = idPropiedad, onValueChange = { idPropiedad = it }, label = { Text("ID Propiedad") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = ciudad, onValueChange = { ciudad = it }, label = { Text("Ciudad") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = codigo, onValueChange = { codigo = it }, label = { Text("Código") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = estado, onValueChange = { estado = it }, label = { Text("Estado") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = precio, onValueChange = { precio = it }, label = { Text("Precio") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = tipo, onValueChange = { tipo = it }, label = { Text("Tipo") })
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            val propiedad = Propiedad(
                id_propiedad = idPropiedad.toIntOrNull() ?: 0,
                ciudad = ciudad,
                codigo = codigo,
                estado = estado,
                precio = precio.toDoubleOrNull() ?: 0.0,
                tipo = tipo
            )
            db.collection("propiedades").add(propiedad)
        }) {
            Text("Guardar Propiedad")
        }
    }
}