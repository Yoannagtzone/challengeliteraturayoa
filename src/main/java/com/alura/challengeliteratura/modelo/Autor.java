package com.alura.challengeliteratura.modelo;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Autor {

    @JsonAlias("name")
    private String nombre;

    @JsonAlias("birth_year")
    private int fechaNacimiento;

    @JsonAlias("death_year")
    private int fechaMuerte;

    public String getNombre() {
        return nombre;
    }

    public int getFechaNacimiento() {
        return fechaNacimiento;
    }

    public int getFechaMuerte() {
        return fechaMuerte;
    }
}
