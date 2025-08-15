package com.alura.challengeliteratura.servicio;

import com.alura.challengeliteratura.modelo.Libro;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class ServicioGutendex {
    private final String URL = "https://gutendex.com/books/";
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();

    public List<Libro> obtenerLibros() {
        List<Libro> libros = new ArrayList<>();
        try {
            String json = restTemplate.getForObject(URL, String.class);
            JsonNode root = mapper.readTree(json);
            JsonNode results = root.get("results");

            for (JsonNode node : results) {
                Libro libro = new Libro();
                libro.setTitulo(node.get("title").asText());

                List<String> autores = new ArrayList<>();
                for (JsonNode author : node.get("authors")) {
                    autores.add(author.get("name").asText());
                }
                libro.setAutor(String.join(", ", autores));


                libro.setAutor(node.get("formats").get("text/html").asText("No disponible"));

                libros.add(libro);
            }
        } catch (Exception e) {
            System.out.println("Error al obtener libros: " + e.getMessage());
        }
        return libros;
    }
}