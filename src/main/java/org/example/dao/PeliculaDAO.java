package org.example.dao;

import org.example.infra.DataSourceProvider;
import org.example.model.Pelicula;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación concreta de LibroDAO usando JDBC y DataSource.
 */
public class PeliculaDAO implements iDAO<Pelicula> {

    private final DataSource ds = DataSourceProvider.get();

    @Override
    public List<Pelicula> listar() throws SQLException {
        List<Pelicula> out = new ArrayList<>();
        String sql = "SELECT * FROM pelicula";

        try (Connection cn = ds.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Pelicula pelicula = new Pelicula(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("genero"),
                        rs.getInt("año")
                        ,rs.getString("director")
                        );
                out.add(pelicula);
            }
        }
        return out;
    }

    @Override
    public void guardar(Pelicula pelicula) throws SQLException {
        String sql = "INSERT INTO pelicula (titulo, año, genero, director) VALUES (?,?,?,?)";

        try (Connection cn = ds.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, pelicula.getTitulo());
            ps.setInt(2, pelicula.getAnio_lanzamiento());
            ps.setString(3, pelicula.getGenero());
            ps.setString(4, pelicula.getDirector());

            ps.executeUpdate();
        }
    }

    @Override
    public void actualizar(Pelicula entidad) throws Exception {

    }

    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM pelicula WHERE id=?";
        try (Connection cn = ds.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public Pelicula buscarPorId(int id) throws Exception {
        return null;
    }


    @Override
    public long countAll() throws Exception {
        String sql = "SELECT COUNT(*) AS totalPeliculas FROM pelicula";
        try (Connection cn = ds.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getLong("totalPeliculas");
            }
            return 0;
        }
    }
    @Override
    public int updateGeneroForGenero(String oldGenero, String newGenero) throws Exception {
        String sql = "UPDATE pelicula SET genero = ? WHERE genero = ?";
        try (Connection cn = ds.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, newGenero);
            ps.setString(2, oldGenero);

            return ps.executeUpdate();
        }
    }

}
