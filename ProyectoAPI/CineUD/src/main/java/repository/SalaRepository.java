package repository;

import modelo.Sala;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SalaRepository extends ApiCrudRepository<Sala> {

    public SalaRepository(ApiClient api) {
        super(api, "/salas", Sala.class);
    }

    public Sala cambiarDisponibilidad(int id, boolean disponible) {
        Map<String, Object> cuerpo = new HashMap<>();
        cuerpo.put("disponible", disponible);
        return apiClient.actualizarParcial("/salas/" + id + "/disponibilidad", cuerpo, Sala.class);
    }

    // Si tu ApiCrudRepository no existe, usa esto directo:
    public List<Sala> listar(){
        return apiClient.obtenerLista("/salas", Sala.class);
    }
}