package com.fiscalizafotos.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val equipamentos = listOf(
    "PRB24040038-P-C-1",
    "PRB24040038-P-C-2",
    "PRB24040038-P-D-1",
    "PRB24040038-P-D-2",
    "PRB26020091-P-C-1",
    "PRB26090105-P-C-1",
    "PRB26090106-P-D-1",
    "PRP25060001-P-C-1",
    "PRP25060001-P-D-1",
    "PRR24040119-P-D-1",
    "PRR24040120-P-C-1",
    "PRR24040120-P-D-1",
    "PRR24040121-P-C-1",
    "PRR24040122-P-D-1",
    "PRR24040123-P-C-1",
    "PRR24040123-P-C-2",
    "PRR24040123-P-C-3",
    "PRR24040123-P-D-1",
    "PRR24040123-P-D-2",
    "PRR24040123-P-D-3",
    "PRR24040124-P-C-1",
    "PRR24040124-P-D-1",
    "PRR24040125-P-C-1",
    "PRR26020200-P-C-1",
    "PRR26020200-P-D-1",
    "PRR26020203-P-C-1",
    "PRR26020203-P-D-1",
    "PRR26080219-P-C-1",
    "PRR26080219-P-D-1",
    "PRR26110225-P-C-1",
    "PRR26110225-P-D-1",
    "PRS24040010-P-C-1",
    "PRS24040010-P-C-2",
    "PRS24040010-P-C-3",
    "PRS24040010-P-C-4",
    "PRS24040010-P-D-1",
    "PRS24040010-P-D-2",
    "PRS24040011-M-D-1",
    "PRS24040012-P-C-1",
    "PRS24040012-P-C-2",
    "PRS24040012-P-C-3",
    "PRS24040012-P-C-4",
    "PRS24040012-P-D-1",
    "PRS24040012-P-D-2",
    "PRS24040012-P-D-3",
    "PRS24040012-P-D-4",
    "PRS24040013-P-C-1",
    "PRS24040013-P-C-2",
    "PRS24040013-P-C-3",
    "PRS24040013-P-C-4",
    "PRS24040014-P-C-1",
    "PRS24040014-P-C-2",
    "PRS24040014-P-C-3",
    "PRS24040014-P-D-1",
    "PRS24040014-P-D-2",
    "PRS24040014-P-D-3",
    "PRS24040015-P-C-1",
    "PRS24040015-P-C-2",
    "PRS24040015-P-C-3",
    "PRS24040015-P-C-4",
    "PRS24040016-P-D-1",
    "PRS24040016-P-D-2",
    "PRS24040016-P-D-3",
    "PRS24040016-P-D-4",
    "PRS24040017-P-C-1",
    "PRS24040017-P-C-2",
    "PRS24040017-P-C-3",
    "PRS24040017-P-D-1",
    "PRS24040017-P-D-2",
    "PRS24040017-P-D-3"
)

private val categorias = listOf(
    "FISCALIZAÇÃO",
    "R-19 ANTES",
    "R-19 COMPOSTA",
    "EQUIPAMENTO",
    "JUNTO AO EQUIPAMENTO",
    "R-19 DEPOIS",
    "R-19 VEL ANTERIOR"
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var equipamento by remember { mutableStateOf("") }
            var categoria by remember { mutableStateOf("") }
            var mensagem by remember {
                mutableStateOf("Selecione um equipamento.")
            }

            val galeria = rememberLauncherForActivityResult(
                ActivityResultContracts.GetMultipleContents()
            ) { fotos ->
                mensagem = "${fotos.size} fotografia(s) selecionada(s)."
            }

            MaterialTheme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("Fiscaliza Fotos") }
                        )
                    }
                ) { padding ->
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(padding)
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            Text(
                                "SELECIONE O EQUIPAMENTO",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }

                        items(equipamentos) { item ->
                            OutlinedButton(
                                onClick = {
                                    equipamento = item
                                    mensagem = "Equipamento selecionado: $item"
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    if (equipamento == item) "✓ $item"
                                    else item
                                )
                            }
                        }

                        item {
                            HorizontalDivider()
                            Text(
                                "SELECIONE A CATEGORIA",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }

                        items(categorias) { item ->
                            OutlinedButton(
                                onClick = {
                                    categoria = item
                                    mensagem = "Categoria selecionada: $item"
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    if (categoria == item) "✓ $item"
                                    else item
                                )
                            }
                        }

                        item {
                            HorizontalDivider()

                            Button(
                                onClick = {
                                    if (equipamento.isNotBlank() &&
                                        categoria.isNotBlank()
                                    ) {
                                        galeria.launch("image/*")
                                    } else {
                                        mensagem =
                                            "Selecione o equipamento e a categoria."
                                    }
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Selecionar fotos da galeria")
                            }

                            Text(mensagem)
                        }
                    }
                }
            }
        }
    }
}
