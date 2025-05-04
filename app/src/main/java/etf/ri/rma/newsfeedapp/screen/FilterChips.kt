    package etf.ri.rma.newsfeedapp.screen

    import androidx.compose.foundation.layout.*
    import androidx.compose.foundation.lazy.LazyColumn
    import androidx.compose.foundation.lazy.items
    import androidx.compose.material3.*
    import androidx.compose.runtime.Composable
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.platform.testTag
    import androidx.compose.ui.unit.dp

    @Composable
    fun FilterChips(
        selectedCategory: String,
        onCategorySelected: (String) -> Unit
    ) {

        val categories = listOf(
            "Sve" to "all",
            "Politika" to "pol",
            "Sport" to "spo",
            "Nauka/Tehnologija" to "sci",
            "Zdravlje" to "zdr"
        )

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories.chunked(4)) { rowCategories ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    rowCategories.forEach { (label, key) ->
                        FilterChip(
                            selected = selectedCategory == label,
                            onClick = {
                                if (selectedCategory != label) onCategorySelected(label)
                            },
                            modifier = Modifier.testTag("filter_chip_$key"),
                            label = { Text(label) }
                        )
                    }
                }
            }
        }
    }
