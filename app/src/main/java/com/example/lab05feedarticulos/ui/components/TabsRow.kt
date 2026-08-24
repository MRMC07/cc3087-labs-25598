package com.example.lab05feedarticulos.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TabsRow(
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            text = "Para ti",
            color = if (selectedTab == "Para ti") Color(0xFF6A1B9A) else Color.Black,
            fontWeight = if (selectedTab == "Para ti") FontWeight.Bold else FontWeight.Normal,
            fontSize = 14.sp,
            modifier = Modifier.clickable {
                onTabSelected("Para ti")
            }
        )

        Text(
            text = "Siguiendo",
            color = if (selectedTab == "Siguiendo") Color(0xFF6A1B9A) else Color.Black,
            fontWeight = if (selectedTab == "Siguiendo") FontWeight.Bold else FontWeight.Normal,
            fontSize = 14.sp,
            modifier = Modifier.clickable {
                onTabSelected("Siguiendo")
            }
        )

        Text(
            text = "Destacados",
            color = if (selectedTab == "Destacados") Color(0xFF6A1B9A) else Color.Black,
            fontWeight = if (selectedTab == "Destacados") FontWeight.Bold else FontWeight.Normal,
            fontSize = 14.sp,
            modifier = Modifier.clickable {
                onTabSelected("Destacados")
            }
        )
    }
}