package org.example;

import org.example.dao.PeliculaDAO;
import org.example.model.Pelicula;

public class Main {
    public static void main(String[] args) throws Exception {
        PeliculaDAO dao = new PeliculaDAO();

        try {
            // Prueba de conexión
            System.out.println("Conectando...");
            dao.listar();
            System.out.println("Conexión OK.");
            System.out.println("-----------------------");

            // nueva pelicula
            Pelicula nuevo = new Pelicula("Toy Story 4", "Animación", "2019", "Josh Cooley");
            dao.guardar(nuevo);
            System.out.println("Pelicula agregada a la base de datos.");

            //contar peliculas
            long totalPeliculas = dao.countAll();
            System.out.println("Películas totales: " + totalPeliculas);

            // listar peliculas
            dao.listar().forEach(System.out::println);

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }

        //actualizar género de peliculas
        int afectados = dao.updateGeneroForGenero("Deporte", "Nuevo Genero");
        System.out.println("Películas actualizadas de Deporte a Nuevo Genero: " + afectados);
    }

}