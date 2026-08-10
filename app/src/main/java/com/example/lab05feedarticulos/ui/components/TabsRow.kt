package com.example.lab05feedarticulos.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun TabsRow(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            text = "Para ti",
            color = Color(0xFF6A1B9A),
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )

        Text(
            text = "Siguiendo",
            fontSize = 14.sp
        )

        Text(
            text = "Destacados",
            fontSize = 14.sp
        )
    }
}