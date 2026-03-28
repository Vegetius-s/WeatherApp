package com.example.weatherapp.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun LocationSearchBar(
    value: String,
    onChange: (String) -> Unit,
    onClick: () -> Unit,
    showMap: () -> Unit,
) {

    Box(
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = { onClick() }) {
                Icon(
                    imageVector = Icons.Default.Search,
                    tint = MaterialTheme.colorScheme.primary,
                    contentDescription = "Search"
                )
            }

            TextField(
                onValueChange = onChange,
                value = value,
                placeholder = { Text("Search for location") },
                singleLine = true,
                modifier = Modifier.align(Alignment.CenterVertically)
            )

            IconButton(onClick = { showMap() }) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    tint = MaterialTheme.colorScheme.primary,
                    contentDescription = "Location"
                )
            }
        }
    }
}
