package net.iessochoa.sergiocontreras.pcdealguien.network

object RetrofitClient {
    private const val BASE_URL = "https://pokeapi.co/api/v2/"

    val service: PokeApiService by lazy {
        // TODO 3: Implementar el builder de Retrofit
        //  1. Retrofit.Builder().baseUrl(BASE_URL)
        //  2. .addConverterFactory(...) para que Retrofit convierta el JSON con kotlinx.serialization:
        //     Json { ignoreUnknownKeys = true }.asConverterFactory("application/json".toMediaType())
        //     (ignoreUnknownKeys evita que falle por los muchos campos del JSON que no mapeamos)
        //  3. .build().create(PokeApiService::class.java)

        TODO("Devolver la implementación")
    }
}

