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