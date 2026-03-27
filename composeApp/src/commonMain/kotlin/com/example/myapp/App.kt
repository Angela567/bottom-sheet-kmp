package com.example.myapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

// ─────────────────────────────────────────────
// BLOQUE 6: Componente principal separado
// ─────────────────────────────────────────────
@Composable
fun MainScreen(
    openCount: Int,
    onInfoClick: () -> Unit,
    onConfigClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // BLOQUE 3: Uso de lógica compartida con remember
        // remember se usa incluso para objetos inmutables para evitar
        // re-instanciarlos en cada recomposición
        val greeting = remember { Greeting().greet() }

        Text(
            text = greeting,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary   // Ejercicio 2: color del tema
        )

        Spacer(modifier = Modifier.height(16.dp))

        // EJERCICIO 1: Contador de aperturas
        Text(
            text = "Aperturas del Bottom Sheet: $openCount",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(32.dp))

        // EJERCICIO 3: Botón para Bottom Sheet de información
        Button(onClick = onInfoClick) {
            Text("Mostrar información")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // EJERCICIO 3: Botón para Bottom Sheet de configuración
        OutlinedButton(onClick = onConfigClick) {
            Text("Configuración")
        }
    }
}

// ─────────────────────────────────────────────
// BLOQUE 6 + EJERCICIO 5: Contenido del Bottom Sheet de Información
// Refactorizado con botones Aceptar/Cancelar
// ─────────────────────────────────────────────
@Composable
fun BottomSheetContent(
    onAccept: () -> Unit,
    onClose: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Ejercicio 2: título con color del tema
        Text(
            text = "Acerca de",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary   // <-- color del tema
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Aplicación demo - Kotlin Multiplatform",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(24.dp))

        // Ejercicio 5: botón Aceptar
        Button(
            onClick = onAccept,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary   // Ejercicio 2
            )
        ) {
            Text("Aceptar")
        }

        Spacer(Modifier.height(8.dp))

        // Ejercicio 5: botón Cancelar
        OutlinedButton(
            onClick = onClose,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Cancelar",
                color = MaterialTheme.colorScheme.primary   // Ejercicio 2
            )
        }
    }
}

// ─────────────────────────────────────────────
// EJERCICIO 3: Bottom Sheet de Configuración
// ─────────────────────────────────────────────
@Composable
fun ConfigBottomSheetContent(
    onClose: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Configuración",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.tertiary
        )
        Spacer(Modifier.height(16.dp))

        // Opciones de configuración simuladas
        var notificaciones by remember { mutableStateOf(true) }
        var modoOscuro by remember { mutableStateOf(false) }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Notificaciones")
            Switch(
                checked = notificaciones,
                onCheckedChange = { notificaciones = it }
            )
        }
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Modo oscuro")
            Switch(
                checked = modoOscuro,
                onCheckedChange = { modoOscuro = it }
            )
        }

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onClose,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cerrar")
        }
    }
}

// ─────────────────────────────────────────────
// FUNCIÓN PRINCIPAL App()
// ─────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun App() {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            // BLOQUE 1: Estado para controlar visibilidad de los Bottom Sheets
            var showInfoBottomSheet by remember { mutableStateOf(false) }
            var showConfigBottomSheet by remember { mutableStateOf(false) }

            // EJERCICIO 1: Estado para el contador de aperturas
            var openCount by remember { mutableStateOf(0) }

            // BLOQUE 6: Pantalla principal como componente separado
            MainScreen(
                openCount = openCount,
                onInfoClick = {
                    showInfoBottomSheet = true
                    openCount++   // Ejercicio 1: incrementar contador
                },
                onConfigClick = {
                    showConfigBottomSheet = true
                    openCount++
                }
            )

            // BLOQUE 5: ModalBottomSheet de Información
            if (showInfoBottomSheet) {
                ModalBottomSheet(
                    onDismissRequest = { showInfoBottomSheet = false }
                ) {
                    BottomSheetContent(
                        onAccept = { showInfoBottomSheet = false },
                        onClose = { showInfoBottomSheet = false }
                    )
                }
            }

            // EJERCICIO 3: ModalBottomSheet de Configuración
            if (showConfigBottomSheet) {
                ModalBottomSheet(
                    onDismissRequest = { showConfigBottomSheet = false }
                ) {
                    ConfigBottomSheetContent(
                        onClose = { showConfigBottomSheet = false }
                    )
                }
            }
        }
    }
}