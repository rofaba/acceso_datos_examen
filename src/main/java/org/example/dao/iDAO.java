package org.example.dao;


import java.util.List;

/**
 * Interfaz genérica DAO para operaciones CRUD.
 * @param <T> Tipo de entidad (por ejemplo, Libro, Usuario, etc.)
 */
public interface iDAO<T> {

    List<T> listar() throws Exception;

    void guardar(T entidad) throws Exception;

    void actualizar(T entidad) throws Exception;

    void eliminar(int id) throws Exception;

    T buscarPorId(int id) throws Exception;

    int updateGeneroForGenero(String oldGenero, String newGenero) throws Exception;

    long countAll() throws Exception;
}
