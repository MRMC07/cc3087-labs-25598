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
    var selectedTab by rememberSaveable {
        mutableStateOf("Para ti")
    }

    var searchText by rememberSaveable {
        mutableStateOf("")
    }

    var shortReads by rememberSaveable {
        mutableStateOf(false)
    }

    // PRUEBA C: rememberSaveable
    var applause by rememberSaveable {
        mutableStateOf(0)
    }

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

    Column(
        modifier = modifier.padding(horizontal = 16.dp)
    ) {

        TopBar(
            modifier = Modifier.padding(vertical = 12.dp)
        )

        TabsRow(
            selectedTab = selectedTab,
            onTabSelected = { selectedTab = it },
            modifier = Modifier.padding(vertical = 12.dp)
        )

        TextField(
            value = searchText,
            onValueChange = { searchText = it },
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
                    onCheckedChange = { shortReads = it }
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
                    applause++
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
fun FeedScreenPreview() {
    FeedScreen(articulos)
}