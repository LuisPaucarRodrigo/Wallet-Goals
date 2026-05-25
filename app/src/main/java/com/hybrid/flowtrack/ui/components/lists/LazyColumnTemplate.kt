package com.hybrid.flowtrack.ui.components.lists

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun <T> LazyColumnTemplate(
    itemList: List<T>,
    isLoading: Boolean,
    itemContent: @Composable (T) -> Unit
) {
    when {
        isLoading -> LoadingList()
        itemList.isEmpty() -> EmptyList()
        else -> {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(items = itemList, key = { it.hashCode() }) {
                    itemContent(it)
                }
            }
        }
    }
}