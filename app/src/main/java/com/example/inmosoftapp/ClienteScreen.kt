package com.example.inmosoftapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun ClienteScreen() {
    val db = FirebaseFirestore.getInstance()
    var idCliente by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(value = idCliente, onValueChange = { idCliente = it }, label = { Text("ID Cliente") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = telefono, onValueChange = { telefono = it }, label = { Text("Teléfono") })
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            val cliente = Cliente(
                id_cliente = idCliente.toIntOrNull() ?: 0,
                nombre = nombre,
                email = email,
                telefono = telefono
            )
            db.collection("clientes").add(cliente)
        }) {
            Text("Guardar Cliente")
        }
    }
}