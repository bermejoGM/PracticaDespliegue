package es.daw.biblioteca.repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * T → el tipo de entidad (Producto, Usuario, etc.)
 * <p>
 * ID → el tipo de la clave primaria (Integer, Long, String...)
 * <p>
 * save() → inserta un nuevo registro en la BD.
 * <p>
 * findById() → devuelve un Optional<T> (puede existir o no el registro).
 * <p>
 * findAll() → devuelve todos los registros.
 * <p>
 * update() → actualiza un registro existente.
 * <p>
 * delete() → elimina por ID.
 */
public interface GenericDAO<T, ID> {
    // CREATE
    void save(T entity) throws SQLException;

    // READ
    Optional<T> findById(ID id) throws SQLException;

    List<T> findAll() throws SQLException;

    // UPDATE
    void update(T entity) throws SQLException;

    // DELETE
    void delete(ID id) throws SQLException;
}