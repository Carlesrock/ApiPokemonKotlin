package net.iessochoa.sergiocontreras.pcdealguien.ui

import net.iessochoa.sergiocontreras.pcdealguien.model.Generation
import net.iessochoa.sergiocontreras.pcdealguien.model.Pokemon

/*
 * TODO 7 (final, cuando todo lo anterior funcione): modelar la rejilla de pokemon con una
 * `sealed interface`.
 *
 * ¿Por qué?
 *  Una llamada de red solo puede estar en UNO de estos tres estados, nunca en varios a la vez:
 *    - Cargando   (todavía no hay nada que mostrar)
 *    - Éxito      (tenemos la lista de pokemon)
 *    - Error      (tenemos un mensaje de error)
 *
 *  Con la data class de abajo (isLoading + pokemonList + errorMessage) el compilador permite
 *  combinaciones que no tienen sentido: isLoading = true Y errorMessage != null, o una lista
 *  llena Y un error. Hay que acordarse de limpiar campos a mano y comprobar todo con `if`.
 *
 *  Una `sealed interface` define un conjunto CERRADO de casos: el compilador conoce todos los
 *  subtipos posibles. Ventajas:
 *    - Cada caso lleva solo los datos que le corresponden (Éxito -> la lista, Error -> el
 *      mensaje, Cargando -> nada). Los estados imposibles no se pueden ni escribir.
 *    - Un `when` sobre ella es exhaustivo: no hace falta `else`, y si mañana añades un estado
 *      nuevo el compilador te marca todos los `when` donde te falte tratarlo.
 *
 * Qué hay que hacer:
 *  1. Crear `sealed interface PokemonListUiState` con tres casos:
 *       Loading (sin datos, `data object`), Success (lleva List<Pokemon>) y Error (lleva un mensaje).
 *     OJO: la lista es de Pokemon (modelo de dominio), no de PokemonSpecies (DTO). La UI no
 *     debe conocer los DTOs.
 *  2. Esta pantalla tiene dos cargas independientes: las generaciones (selector) y los pokemon
 *     (rejilla). La sealed interface describe solo la rejilla. Así, mientras cargan los
 *     pokemon, el selector no desaparece. PokemonScreenUiState pasa a tener:
 *       generations: List<Generation>   y   pokemon: PokemonListUiState
 *     (estado inicial de la rejilla: Success con lista vacía, todavía no se ha buscado nada)
 *  3. PokemonViewModel: fetchPokemonByGeneration() publica Loading y luego Success o Error.
 *  4. PokemonScreen: sustituir el acceso a `uiState.pokemonList` por un `when (uiState.pokemon)`
 *     con un caso por estado (spinner, rejilla de tarjetas, texto de error).
 */
data class PokemonScreenUiState(
    // Generaciones para el selector (vienen de la API)
    val generations: List<Generation> = emptyList(),

    val pokemonList: List<Pokemon> = emptyList(),

    // Un booleano para saber si estamos cargando (Opcional pero recomendado)
    val isLoading: Boolean = false,

    // Mensaje de error (null si no hay error)
    val errorMessage: String? = null
)
