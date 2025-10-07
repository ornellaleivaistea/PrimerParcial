package com.example.primerparcial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.primerparcial.ui.theme.PrimerParcialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrimerParcialTheme {
                val navController = rememberNavController()
                val saldoInicial = 100000.0
                var saldo by rememberSaveable { mutableStateOf(saldoInicial) }

                NavHost(navController = navController, startDestination = "billetera") {
                    composable("billetera") {
                        WalletPage(
                            navController = navController,
                            saldo = saldo,
                            onSaldoChange = { nuevoSaldo -> saldo = nuevoSaldo },
                            onReiniciar = {
                                saldo = saldoInicial
                            }
                        )
                    }
                    composable("comprobante/{monto}") { backStackEntry ->
                        val monto = backStackEntry.arguments?.getString("monto")?.toDoubleOrNull() ?: 0.0
                        ReceiptPage(
                            navController = navController,
                            monto = monto
                        )
                    }
                }
            }
        }
    }
}