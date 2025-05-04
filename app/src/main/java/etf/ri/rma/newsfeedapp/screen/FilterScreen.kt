package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterScreen(
    navController: NavController,
    onApplyFilters: (String, Pair<String, String>?, List<String>) -> Unit
) {
    val categories = listOf("Politika", "Sport", "Nauka/Tehnologija", "Sve")
    val chipTags = listOf(
        "filter_chip_pol",
        "filter_chip_spo",
        "filter_chip_sci",
        "filter_chip_all"
    )
    val defaultCategory = navController.previousBackStackEntry
        ?.savedStateHandle
        ?.get<String>("selectedCategory") ?: "Sve"
    var selectedCategory by remember { mutableStateOf(defaultCategory) }

    var unwantedWord by remember { mutableStateOf("") }
    var unwantedWords by remember { mutableStateOf(listOf<String>()) }

    val dateRangePickerState = rememberDateRangePickerState()
    var showDatePicker by remember { mutableStateOf(false) }
    var selectedRange by remember { mutableStateOf<Pair<String, String>?>(null) }

    val outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        val start = dateRangePickerState.selectedStartDateMillis?.let {
                            Instant.ofEpochMilli(it).atZone(ZoneId.systemDefault()).toLocalDate()
                        }
                        val end = dateRangePickerState.selectedEndDateMillis?.let {
                            Instant.ofEpochMilli(it).atZone(ZoneId.systemDefault()).toLocalDate()
                        }
                        if (start != null && end != null) {
                            selectedRange = Pair(start.format(outputFormatter), end.format(outputFormatter))
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DateRangePicker(state = dateRangePickerState)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("filter_chip_more"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            categories.forEachIndexed { index, category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick  = { selectedCategory = category },
                    label    = { Text(category) },
                    modifier = Modifier.testTag(chipTags[index])
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = selectedRange?.let { "${it.first} - ${it.second}" } ?: "Izaberite opseg datuma",
                modifier = Modifier.testTag("filter_daterange_display")
            )
            Button(
                onClick = { showDatePicker = true },
                modifier = Modifier.testTag("filter_daterange_button")
            ) {
                Text("Odaberite datume")
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TextField(
                value = unwantedWord,
                onValueChange = { unwantedWord = it },
                modifier = Modifier.testTag("filter_unwanted_input"),
                label = { Text("Nezeljena rijec") }
            )
            Button(
                onClick = {
                    val word = unwantedWord.trim()
                    if (word.isNotEmpty() && unwantedWords.none { it.equals(word, ignoreCase = true) }) {
                        unwantedWords = unwantedWords + word
                        unwantedWord = ""
                    }
                },
                modifier = Modifier.testTag("filter_unwanted_add_button")
            ) {
                Text("Dodaj")
            }
        }

        LazyColumn(modifier = Modifier.testTag("filter_unwanted_list")) {
            items(unwantedWords) { word ->
                Text(word)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                navController.previousBackStackEntry?.savedStateHandle?.apply {
                    set("selectedCategory", selectedCategory)
                    selectedRange?.let { set("selectedRange", "${it.first}|${it.second}") }
                    set("unwantedWords", unwantedWords.joinToString("|"))
                }
                navController.popBackStack()
            },
            modifier = Modifier.testTag("filter_apply_button")
        ) {
            Text("Primijeni filtere")
        }
    }
}
