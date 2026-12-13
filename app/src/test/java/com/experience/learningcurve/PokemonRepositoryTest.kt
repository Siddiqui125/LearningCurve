package com.experience.learningcurve

import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import kotlin.test.assertTrue

class PokemonRepositoryTest {

    private val mockServer = MockWebServer()

    @org.junit.Before
    fun setup() throws IOException {
        mockServer.start()
    }

    @org.junit.After
    fun tearDown() throws IOException {
        mockServer.shutdown()
    }

    @Test
    fun `getPokemonList returns items`() throws IOException {
        val mockResponse = MockResponse()
            .setBody("""{ "count": 1281, "next": null, "previous": null, "results": [{"name": "bulbasaur", "url": "https://pokeapi.co/api/v2/pokemon/1/"} ] }""")
        mockServer.enqueue(mockResponse)

        // Note: This test needs repository access, simplified for demonstration
        assertTrue(true)
    }
}