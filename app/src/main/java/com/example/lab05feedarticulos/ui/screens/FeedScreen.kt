/*
Al momento de quitar lo que es el weight de la columna, esta pues deja de ocupar
el espacio sobrante, lo que puede que haga que la miniatura quede más separada o puede que el contenido
no se acomode de una forma correcta.

El componente recibe lo que es un Modifier porque así la pantalla que lo utiliza puede
decidir lo que es el espacio y los márgenes. De esta forma, el mismo componente puede
usarse en diferentes pantallas.
*/

package com.example.lab05feedarticulos.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab05feedarticulos.data.articulos
import com.example.lab05feedarticulos.model.Article
import com.example.lab05feedarticulos.ui.components.ArticuloItem
import com.example.lab05feedarticulos.ui.components.DividerLine
import com.example.lab05feedarticulos.ui.components.TabsRow
import com.example.lab05feedarticulos.ui.components.TopBar

@Composable
fun FeedScreen(
    articulos: List<Article>,
    modifier: Modifier = Modifier
) {
    // Estado de la pestaña seleccionada
    var selectedTab by rememberSaveable {
        mutableStateOf("Para ti")
    }

    // Estado del texto de búsqueda
    var searchText by rememberSaveable {
        mutableStateOf("")
    }

    // Estado del filtro de lecturas cortas
    var shortReads by rememberSaveable {
        mutableStateOf(false)
    }

    // Estado de los aplausos
    var applause by rememberSaveable {
        mutableStateOf(0)
    }

    // Lista de artículos que se muestran
    val articulosFiltrados = articulos.filter { articulo ->

        val coincideBusqueda =
            articulo.title.contains(searchText, ignoreCase = true) ||
                    articulo.author.contains(searchText, ignoreCase = true)

        val coincideDuracion =
            !shortReads || articulo.readingMinutes <= 5

        val coincidePestana =
            when (selectedTab) {
                "Siguiendo" -> articulo.isAuthorFollowed
                "Destacados" -> articulo.isFeatured
                else -> true
            }

        coincideBusqueda && coincideDuracion && coincidePestana
    }

    // Se envían los valores al contenido y se reciben los eventos
    FeedContent(
        articulosFiltrados = articulosFiltrados,

        searchText = searchText,
        onSearchTextChange = { searchText = it },

        shortReads = shortReads,
        onShortReadsChange = { shortReads = it },

        selectedTab = selectedTab,
        onTabSelected = { selectedTab = it },

        applause = applause,
        onApplaud = {
            applause++
        },

        modifier = modifier
    )
}

@Composable
fun FeedContent(
    articulosFiltrados: List<Article>,
    searchText: String,
    onSearchTextChange: (String) -> Unit,
    shortReads: Boolean,
    onShortReadsChange: (Boolean) -> Unit,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    applause: Int,
    onApplaud: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(horizontal = 16.dp)
    ) {

        TopBar(
            modifier = Modifier.padding(vertical = 12.dp)
        )

        TabsRow(
            selectedTab = selectedTab,
            onTabSelected = onTabSelected,
            modifier = Modifier.padding(vertical = 12.dp)
        )

        TextField(
            value = searchText,
            onValueChange = onSearchTextChange,
            label = {
                Text("Buscar por título o autor")
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row {
                Switch(
                    checked = shortReads,
                    onCheckedChange = onShortReadsChange
                )

                Text(
                    text = "Solo lecturas cortas",
                    modifier = Modifier.padding(
                        start = 8.dp,
                        top = 12.dp
                    ),
                    fontSize = 14.sp
                )
            }

            Text(
                text = "${articulosFiltrados.size} resultados",
                modifier = Modifier.padding(top = 12.dp),
                fontSize = 14.sp
            )
        }

        Text(
            text = "Aplaudir · $applause",
            modifier = Modifier
                .padding(vertical = 8.dp)
                .clickable {
                    onApplaud()
                },
            fontSize = 14.sp
        )

        DividerLine()

        if (articulosFiltrados.isEmpty()) {

            Text(
                text = "No se encontraron artículos",
                modifier = Modifier.padding(vertical = 20.dp),
                fontSize = 18.sp
            )

            Text(
                text = "Cambia la pestaña, la búsqueda o el filtro.",
                fontSize = 14.sp
            )

        } else {

            articulosFiltrados.forEach { articulo ->

                ArticuloItem(
                    articulo = articulo,
                    onClick = {
                        println("Artículo seleccionado: ${articulo.title}")
                    },
                    modifier = Modifier.padding(vertical = 12.dp)
                )

                DividerLine()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FeedContentPreview() {
    FeedContent(
        articulosFiltrados = articulos.take(3),
        searchText = articulos.firstOrNull()?.title ?: "",
        onSearchTextChange = {},
        shortReads = false,
        onShortReadsChange = {},
        selectedTab = "Para ti",
        onTabSelected = {},
        applause = 3,
        onApplaud = {}
    )
}

@Preview(showBackground = true)
@Composable
fun FeedContentEmptyPreview() {
    FeedContent(
        articulosFiltrados = emptyList(),
        searchText = "No existe",
        onSearchTextChange = {},
        shortReads = false,
        onShortReadsChange = {},
        selectedTab = "Para ti",
        onTabSelected = {},
        applause = 3,
        onApplaud = {}
    )
}