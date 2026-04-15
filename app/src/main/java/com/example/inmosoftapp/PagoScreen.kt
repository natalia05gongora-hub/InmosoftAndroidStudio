package com.example.inmosoftapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun PagoScreen() {
    val db = FirebaseFirestore.getInstance()
    var idPago by remember { mutableStateOf("") }
    var idContrato by remember { mutableStateOf("") }
    var monto by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(value = idPago, onValueChange = { idPago = it }, label = { Text("ID Pago") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = idContrato, onValueChange = { idContrato = it }, label = { Text("ID Contrato") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = monto, onValueChange = { monto = it }, label = { Text("Monto") })
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            val pago = Pago(
                id_pago = idPago.toIntOrNull() ?: 0,
                id_contrato = idContrato.toIntOrNull() ?: 0,
                monto = monto.toDoubleOrNull() ?: 0.0
            )
            db.collection("pagos").add(pago)
        }) {
            Text("Guardar Pago")
        }
    }
}