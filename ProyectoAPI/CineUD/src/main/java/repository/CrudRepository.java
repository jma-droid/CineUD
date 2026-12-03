package repository;

import java.util.List;

/**
 * Operaciones básicas disponibles para cualquier recurso de la API.
 * @param <T> 
 * tipo del modelo que administra el repositorio
 */
public interface CrudRepository<T> {

    List<T> listar();

    T buscarPorId(int id);

    T crear(T entidad);

    T actualizar(int id, T entidad);

    void eliminar(int id);
}
