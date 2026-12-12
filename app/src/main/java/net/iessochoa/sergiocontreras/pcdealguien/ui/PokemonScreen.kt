package net.iessochoa.sergiocontreras.pcdealguien.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import net.iessochoa.sergiocontreras.pcdealguien.model.Generation
import net.iessochoa.sergiocontreras.pcdealguien.ui.components.DynamicSelectTextField
import net.iessochoa.sergiocontreras.pcdealguien.ui.components.PokemonCard
import net.iessochoa.sergiocontreras.pcdealguien.ui.theme.PCdeAlguienTheme
import net.iessochoa.sergiocontreras.pcdealguien.ui.theme.Typography

@Composable
fun PokemonScreen(viewModel: PokemonViewModel = viewModel(), modifier: Modifier = Modifier) {
    // Observamos el estado del ViewModel
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // TODO 7: cuando la rejilla use una sealed interface, este acceso se sustituye por un `when (uiState.pokemon)`
    val pokemonList = uiState.pokemonList

    // Variables para el Dropdown (UI ya resuelta)
    // Las generaciones NO están fijas: llegan de la API a través del ViewModel (TODO 6a)
    val generations = uiState.generations
    var selectedGen by remember { mutableStateOf<Generation?>(null) }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Pokedex Retrofit", style = Typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        // --- SELECTOR DE GENERACIÓN (Ya implementado) ---
        // Muestra las generaciones que haya en uiState (vacío hasta que lleguen de la API)
        DynamicSelectTextField(
            selectedValue = selectedGen?.name ?: "",
            options = generations.map { it.name },
            label = "Generación",
            onValueChangedEvent = { name ->
                selectedGen = generations.first { it.name == name }
            }
        )


        Spacer(modifier = Modifier.height(10.dp))

        // --- BOTÓN DE BÚSQUEDA ---
        Button(
            onClick = {
                // Llama al ViewModel con el id de la generación elegida
                selectedGen?.let { viewModel.fetchPokemonByGeneration(it.id) }
            },
            enabled = selectedGen != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Recuperar Pokémon")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- LISTA DE RESULTADOS ---
        LazyVerticalGrid(
            modifier = Modifier.weight(1f),
            columns = GridCells.Fixed(2), // 2 columnas
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(pokemonList) { pokemon ->
                // TODO 6b: descomentar cuando el ViewModel ya publique la lista de Pokemon
                //PokemonCard(pokemon)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PokemonScreenPreview() {
    PCdeAlguienTheme {
        PokemonScreen()
    }
}