package net.iessochoa.sergiocontreras.pcdealguien.model

/**
 * Modelo de dominio: lo que la app necesita pintar de cada Pokémon.
 *
 * Para el ejercicio ya sabemos qué queremos mostrar en cada tarjeta (una imagen y un nombre),
 * así que este modelo viene dado. Lo que hay que hacer es traer los datos de la API y
 * convertirlos a esta clase (ver TODO 4 y TODO 5b).
 *
 * No es el JSON de la API (eso son los DTOs de `network/`): la UI solo conoce esta clase.
 *
 * @property name nombre de la especie, tal como llega de la API (por ejemplo "bulbasaur").
 * @property imageUrl URL del sprite que carga Coil en `PokemonCard`.
 */
data class Pokemon(
    val name: String,
    val imageUrl: String
)
