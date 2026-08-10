package com.example.lab05feedarticulos.ui.components

import androidx.compose.foundation.background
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
import com.example.lab05feedarticulos.model.Articulo

@Composable
fun ArticuloItem(
    articulo: Articulo,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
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
                    text = articulo.autor,
                    modifier = Modifier.padding(start = 8.dp),
                    fontSize = 12.sp
                )
            }

            Text(
                text = articulo.titulo,
                fontSize = 18.sp
            )

            Text(
                text = articulo.extracto,
                fontSize = 14.sp
            )

            Row {
                Text(
                    text = "${articulo.minutosLectura} min de lectura",
                    fontSize = 12.sp
                )

                Text(
                    text = " · ${articulo.fecha}",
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