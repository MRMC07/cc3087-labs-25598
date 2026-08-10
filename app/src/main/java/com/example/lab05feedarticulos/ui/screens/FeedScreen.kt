/*
Al momento de quitar lo que es el weight de la columna, esta pues deja de ocupar
el espacio sobrantel lo que puede que haga que la miniatura quede más separada o puede que el contenido
 no se acomode de una forma correcta.

El componente recibe lo que es un Modifier porque así la pantalla que lo utiliza puede
decidir lo que es el espacio y los márgenes. Haciendo que al final este mismo componente pueda
usarse en diferentes pantallas.
*/

package com.example.lab05feedarticulos.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding
import com.example.lab05feedarticulos.data.articulos
import com.example.lab05feedarticulos.model.Articulo
import com.example.lab05feedarticulos.ui.components.ArticuloItem
import com.example.lab05feedarticulos.ui.components.DividerLine
import com.example.lab05feedarticulos.ui.components.TabsRow
import com.example.lab05feedarticulos.ui.components.TopBar

@Composable
fun FeedScreen(
    articulos: List<Articulo>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(horizontal = 16.dp)
    ) {
        TopBar(
            modifier = Modifier.padding(vertical = 12.dp)
        )

        TabsRow(
            modifier = Modifier.padding(vertical = 12.dp)
        )

        DividerLine()

        articulos.forEach { articulo ->
            ArticuloItem(
                articulo = articulo,
                modifier = Modifier.padding(vertical = 12.dp)
            )

            DividerLine()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FeedScreenPreview() {
    FeedScreen(articulos)
}