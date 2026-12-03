package repository;

import modelo.Funcion;
import java.util.List;

public class FuncionRepository extends ApiCrudRepository<Funcion> {
    public FuncionRepository(ApiClient api) {
        super(api, "/funciones", Funcion.class);
    }

    // Solo lo extra, el CRUD ya lo hereda
    public List<Funcion> listarPorPelicula(int peliculaId) {
        return apiClient.obtenerLista("/peliculas/" + peliculaId + "/funciones", Funcion.class);
    }
}
