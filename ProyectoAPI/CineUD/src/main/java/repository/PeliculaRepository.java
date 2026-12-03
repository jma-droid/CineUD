package repository;

import modelo.Pelicula;

public class PeliculaRepository extends ApiCrudRepository<Pelicula> {
    public PeliculaRepository(ApiClient api) {
        super(api, "/peliculas", Pelicula.class);
    }
}