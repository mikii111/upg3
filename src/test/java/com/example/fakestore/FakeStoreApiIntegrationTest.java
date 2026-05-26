package com.example.fakestore;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.logging.Logger;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FakeStoreApiIntegrationTest {

    private static final Logger log = Logger.getLogger(FakeStoreApiIntegrationTest.class.getName());
    private static final String BASE_URL = "https://fakestoreapi.com";
    private static final ObjectMapper mapper = new ObjectMapper();
    private static final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    @Test
    @DisplayName("Hämtar alla produkter och kollar statuskod")
    void getAllProducts() throws IOException, InterruptedException {
        HttpResponse<String> response = get("/products");
        log.info("Statuskod: " + response.statusCode());

        assertEquals(200, response.statusCode());
    }

    @Test
    @DisplayName("Kontrollerar att rätt antal produkter returneras")
    void produktlistaHarRattStorlek() throws IOException, InterruptedException {
        HttpResponse<String> response = get("/products");

        assertEquals(200, response.statusCode());

        JsonNode products = mapper.readTree(response.body());
        log.info("Antal produkter: " + products.size());
        assertTrue(products.isArray());
        assertEquals(20, products.size());
    }

    @Test
    @DisplayName("Hämtar produkt 1 och verifierar innehållet")
    void produktEttHarRattData() throws IOException, InterruptedException {
        HttpResponse<String> response = get("/products/1");

        assertEquals(200, response.statusCode());

        JsonNode product = mapper.readTree(response.body());
        log.info("Produkt: " + product.get("title").asText() + ", pris: " + product.get("price").asText());
        assertEquals(1, product.get("id").asInt());
        assertEquals("Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops", product.get("title").asText());
        assertEquals(109.95, product.get("price").asDouble(), 0.0001);
        assertEquals("men's clothing", product.get("category").asText());
    }

    @Test
    @DisplayName("Produkt 1 ska ha title, price och category")
    void produktEttHarObligatoriskaFalt() throws IOException, InterruptedException {
        HttpResponse<String> response = get("/products/1");

        assertEquals(200, response.statusCode());

        JsonNode product = mapper.readTree(response.body());
        log.info("Fält — title: " + product.get("title").asText()
                + ", price: " + product.get("price").asText()
                + ", category: " + product.get("category").asText());
        assertTrue(product.hasNonNull("title"));
        assertTrue(product.hasNonNull("price"));
        assertTrue(product.hasNonNull("category"));
    }

    private HttpResponse<String> get(String path) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .timeout(Duration.ofSeconds(15))
                .header("Accept", "application/json")
                .GET()
                .build();

        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }
}
