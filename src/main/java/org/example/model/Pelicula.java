package org.example.model;

public class Pelicula {
    int id;
    String titulo;
    String genero;
    int anio_lanzamiento;
    String director;


    public Pelicula(int id, String titulo, String genero, int anio_lanzamiento, String director) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.anio_lanzamiento = anio_lanzamiento;
        this.director = director;
    }
    public Pelicula(String titulo, String genero, String anio_lanzamiento, String director) {
        this.titulo = titulo;
        this.genero = genero;
        this.anio_lanzamiento = Integer.parseInt(anio_lanzamiento);
        this.director = director;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAnio_lanzamiento() {
        return anio_lanzamiento;
    }

    public void setAnio_lanzamiento(int anio_lanzamiento) {
        this.anio_lanzamiento = anio_lanzamiento;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public String toString() {
        return "Pelicula:" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", genero='" + genero + '\'' +
                ", anio_lanzamiento=" + anio_lanzamiento +
                ", director='" + director +
                '.';
    }
}