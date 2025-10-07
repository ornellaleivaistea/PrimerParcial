package com.example.primerparcial

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.primerparcial.formatCurrency

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WalletPage(navController: NavController,
               saldo: Double,
               onSaldoChange: (Double) -> Unit,
               onReiniciar: () -> Unit)
    {
    var monto by remember { mutableStateOf("") }
    var mensajeError by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = { BarraSuperior(
                    onReiniciar = { onReiniciar() }
                )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Saldo actual: $${formatCurrency(saldo)}",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = monto,
                onValueChange = { monto = it },
                label = { Text("Monto a retirar") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    val valor = monto.toDoubleOrNull()
                    if (valor == null || valor <= 0) {
                        mensajeError = "Ingrese un monto válido"
                    } else if (valor > saldo) {
                        mensajeError = "Saldo insuficiente"
                    } else {
                        val nuevoSaldo = saldo - valor
                        onSaldoChange(nuevoSaldo)
                        mensajeError = null
                        monto = ""
                        navController.navigate("comprobante/${valor}")
                    }
                }
            )
            {
                Text("Retirar dinero")
            }

            mensajeError?.let {
                Spacer(modifier = Modifier.height(10.dp))
                Text(text = it, color = MaterialTheme.colorScheme.error)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperior(onReiniciar: () -> Unit){
    TopAppBar(
        title = { Text(text = "Billetera Virtual") },
        actions = {
            TextButton(onClick = { onReiniciar() }) {
                Text("Reiniciar saldo")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.primary,
        )
    )
}