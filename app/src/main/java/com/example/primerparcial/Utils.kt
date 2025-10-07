package com.example.primerparcial

import java.text.NumberFormat
import java.util.Locale

fun formatCurrency(value: Double): String {
    val nf = NumberFormat.getNumberInstance(Locale("es", "AR"))
    nf.maximumFractionDigits = 2
    nf.minimumFractionDigits = 2
    return nf.format(value)
}