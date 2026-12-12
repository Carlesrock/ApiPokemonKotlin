package net.iessochoa.sergiocontreras.pcdealguien.model

/**
 * Modelo de dominio: una generación de Pokémon (1 = Kanto, 2 = Johto, ...).
 *
 * Para el ejercicio ya sabemos qué queremos pintar: un selector con el nombre de cada
 * generación y, al elegir una, sus Pokémon. Lo que hay que hacer es traer la lista de
 * generaciones de la API y convertirla a esta clase (ver TODO 4 y TODO 5a).
 *
 * No es el JSON de la API (eso son los DTOs de `network/`): la UI solo conoce esta clase.
 *
 * @property id número de la generación; es el que va en la ruta del endpoint `generation/{id}/`.
 * @property name nombre tal como lo devuelve la API (por ejemplo "generation-i"); es el texto
 * que muestra el selector.
 */
data class Generation(
    val id: Int,
    val name: String
)
