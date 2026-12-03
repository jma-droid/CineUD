package repository;

import java.util.List;

public class ApiCrudRepository<T> {

    protected final ApiClient apiClient;
    protected final String ruta;
    protected final Class<T> tipo;

    public ApiCrudRepository(ApiClient apiClient, String ruta, Class<T> tipo) {
        this.apiClient = apiClient;
        this.ruta = ruta;
        this.tipo = tipo;
    }

    public List<T> listar() {
        return apiClient.obtenerLista(ruta, tipo);
    }

    public T buscarPorId(int id) {
        return apiClient.obtener(ruta + "/" + id, tipo);
    }

    public T crear(T objeto) {
        return apiClient.crear(ruta, objeto, tipo);
    }

    public T actualizar(int id, T objeto) {
        return apiClient.actualizar(ruta + "/" + id, objeto, tipo);
    }

    public void eliminar(int id) {
        apiClient.eliminar(ruta + "/" + id);
    }
}
