package com.example.androidpracties.teams.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.androidpracties.teams.domain.model.TeamsFilter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamsFilterScreen(
    initialFilter: TeamsFilter,
    nationalities: List<String>,
    onDone: (TeamsFilter) -> Unit
) {
    var nameQuery by remember { mutableStateOf(initialFilter.nameQuery.orEmpty()) }
    var nationality by remember { mutableStateOf(initialFilter.nationality ?: "") }
    val nationalitiesWithAny = listOf("Все страны") + nationalities
    var minConstructors by remember {
        mutableStateOf(
            initialFilter.minConstructors?.toString().orEmpty()
        )
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            value = nameQuery,
            onValueChange = { nameQuery = it },
            label = { Text("Название команды") },
            modifier = Modifier.fillMaxWidth()
        )
        // Dropdown меню
        var expanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                readOnly = true,
                value = nationality.ifBlank { "Все страны" },
                onValueChange = {},
                label = { Text("Страна") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                nationalitiesWithAny.forEach { country ->
                    DropdownMenuItem(
                        text = { Text(country) },
                        onClick = {
                            nationality = if (country == "Все страны") "" else country
                            expanded = false
                        }
                    )
                }
            }
        }
        OutlinedTextField(
            value = minConstructors,
            onValueChange = { if (it.all { ch -> ch.isDigit() }) minConstructors = it },
            label = { Text("Мин. титулов конструкторов") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Button(
            onClick = {
                onDone(
                    TeamsFilter(
                        nationality = nationality.ifBlank { null },
                        minConstructors = minConstructors.toIntOrNull(),
                        nameQuery = nameQuery.ifBlank { null }
                    )
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Готово")
        }
    }
}