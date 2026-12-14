package com.example.minimalwar;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.StringReader;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;

import org.junit.Test;

public class HelloResourceIT {

    private static final String SERVER_URL = System.getProperty("server.url", "http://localhost:8080/minimal-war");

    @Test
    public void returnsGreetingAsJson() throws Exception {
        HttpRequest request = HttpRequest.newBuilder(URI.create(SERVER_URL + "/api/hello?name=EAP")).GET().build();

        HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());

        assertEquals(200, response.statusCode());
        assertTrue(response.headers().firstValue("Content-Type").orElse("").startsWith("application/json"));
        try (JsonReader reader = Json.createReader(new StringReader(response.body()))) {
            JsonObject json = reader.readObject();
            assertEquals("Hello, EAP!", json.getString("message"));
        }
    }
}
