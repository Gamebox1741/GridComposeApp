package com.example.gridcomposeapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gridcomposeapp.ui.theme.GridItemText

data class GridScreenState(
    val rows: Int,
    val columns: Int
)

@Composable
fun GridScreenContent(
    state: GridScreenState,
    modifier: Modifier = Modifier
) {
    Scaffold { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Text(
                text = "Grid: ${state.rows} rows × ${state.columns} columns",
                fontSize = 18.sp,
                modifier = Modifier.padding(16.dp)
            )
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items((1..state.rows).toList()) { rowIndex ->
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items((1..state.columns).toList()) { columnIndex ->
                            GridItemText(
                                text = "",
                                modifier = Modifier
                                    .background(MaterialTheme.colorScheme.primary)
                                    .padding(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GridScreen(
    rows: String,
    columns: String,
    modifier: Modifier = Modifier
) {
    val rowsInt = rows.toIntOrNull() ?: 0
    val columnsInt = columns.toIntOrNull() ?: 0

    val state = GridScreenState(rows = rowsInt, columns = columnsInt)

    GridScreenContent(
        state = state,
        modifier = modifier
    )
}