package com.example.lab05feedarticulos.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab05feedarticulos.model.Article

@Composable
fun ArticuloItem(
    articulo: Article,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .background(Color(0xFF8E44AD))
                )

                Text(
                    text = articulo.author,
                    modifier = Modifier.padding(start = 8.dp),
                    fontSize = 12.sp
                )
            }

            Text(
                text = articulo.title,
                fontSize = 18.sp
            )

            Text(
                text = articulo.excerpt,
                fontSize = 14.sp
            )

            Row {
                Text(
                    text = "${articulo.readingMinutes} min de lectura",
                    fontSize = 12.sp
                )

                Text(
                    text = " · ${articulo.date}",
                    fontSize = 12.sp
                )
            }
        }

        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xFFD7BDE2))
        )
    }
}