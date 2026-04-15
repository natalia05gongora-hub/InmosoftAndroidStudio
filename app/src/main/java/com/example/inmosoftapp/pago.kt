package com.example.inmosoftapp

data class Pago(
    val id_pago: Int = 0,
    val id_contrato: Int = 0,
    val monto: Double = 0.0,
    val fecha_pago: Long = System.currentTimeMillis()
)