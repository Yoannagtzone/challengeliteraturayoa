package com.alura.challengeliteratura.modelo;

public class Libro {
    private String titulo;
    private String autor;
    private String idioma;
    private String fechaPublicacion; // lo estamos usando como campo para mostrar descargas o fecha ficticia

    public Libro() {
    }

    public Libro(String titulo, String autor, String idioma, String fechaPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.idioma = idioma;
        this.fechaPublicacion = fechaPublicacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(String fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    @Override
    public String toString() {
        return "\n📖 Título: " + titulo +
                "\n✍️ Autor: " + autor +
                "\n🌍 Idioma: " + idioma +
                "\n🗓️ Publicado: " + fechaPublicacion;
    }
}
