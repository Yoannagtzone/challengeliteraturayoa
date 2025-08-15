package com.alura.challengeliteratura;

import com.alura.challengeliteratura.modelo.Libro;
import com.alura.challengeliteratura.servicio.ServicioGutendex;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/libros")
public class LibroController {
    private final ServicioGutendex servicio;

    public LibroController(ServicioGutendex servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Libro> obtenerLibros() {
        return servicio.obtenerLibros();
    }
}
