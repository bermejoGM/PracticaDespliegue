package es.daw.biblioteca.repository;

import es.daw.biblioteca.model.Autor;
import es.daw.biblioteca.model.Libro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AutorDAO implements GenericDAO<Autor, Integer> {
    private Connection conn;

    public AutorDAO() throws SQLException {
        conn = DBConnection.getConnection();
    }

    @Override
    public void save(Autor entity) throws SQLException {
        String sql = "INSERT INTO Author (name) VALUES (?)";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, entity.getName());

            ps.executeUpdate();
        }
    }

    @Override
    public Optional<Autor> findById(Integer id) throws SQLException {
        String sql = "SELECT * FROM Author WHERE id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Autor autor = new Autor(
                        rs.getInt("id"),
                        rs.getString("name")
                );
                return Optional.of(autor);
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Autor> findAll() throws SQLException {
        List<Autor> autores = new ArrayList<>();
        String sql = "SELECT * FROM Author";

        try(PreparedStatement ps = conn.prepareStatement(sql);){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                autores.add(
                        new  Autor(
                                rs.getInt("id"),
                                rs.getString("name")
                        )
                );
            }
        }

        return autores;
    }

    @Override
    public void update(Autor entity) throws SQLException {
        String sql = "UPDATE Author SET  name=? WHERE id=?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, entity.getName());
            ps.setInt(2, entity.getId());

            ps.executeUpdate();
        }
    }

    @Override
    public void delete(Integer id) throws SQLException {
        try(PreparedStatement ps = conn.prepareStatement("DELETE FROM Author WHERE id = ?")){
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
