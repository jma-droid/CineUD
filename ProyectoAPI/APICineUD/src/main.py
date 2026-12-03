from fastapi import FastAPI, HTTPException
from pydantic import BaseModel
from typing import List, Optional
from enum import Enum

app = FastAPI(title="CineUD API")


# enums
class Historia(str, Enum):
    ACCION = "ACCION"
    DRAMA = "DRAMA"
    FANTASIA = "FANTASIA"
    SCI_FI = "SCI_FI"
    DOCUMENTAL = "DOCUMENTAL"
    ANIMADA = "ANIMADA"
    COMEDIA = "COMEDIA"

class Clasificacion(str, Enum):
    G = "G"
    PG = "PG"
    PG_13 = "PG_13"
    R = "R"
    NC_17 = "NC_17"

class Tipo(str, Enum):
    NORMAL = "NORMAL"
    VIP = "VIP"
    PREMIUM = "PREMIUM"


# models
class Pelicula(BaseModel):
    id: Optional[int] = None
    titulo: str
    anio: int
    duracion: int
    resumen: str
    genero: Historia
    director: str
    publico: Clasificacion


class Sala(BaseModel):
    id: Optional[int] = None
    numero_sala: int
    experiencia: Tipo
    asientos: int
    disponible: bool = True


class Funcion(BaseModel):
    id: Optional[int] = None
    pelicula_id: int
    sala_id: int
    doblaje: bool
    subtitulos: bool
    fecha: str  # AAAA-MM-DD
    hora: str  # HH:MM


class DisponibilidadUpdate(BaseModel):
    disponible: bool


#Base en memoria
peliculas: List[Pelicula] = [
    Pelicula(id=1, titulo="Dune", anio=2024, duracion=166, resumen="Desierto", genero=Historia.SCI_FI,
             director="Villeneuve", publico=Clasificacion.PG_13),
]
salas: List[Sala] = [
    Sala(id=1, numero_sala=1, experiencia=Tipo.NORMAL, asientos=100, disponible=True),
    Sala(id=2, numero_sala=2, experiencia=Tipo.VIP, asientos=50, disponible=True),
]
funciones: List[Funcion] = [
    Funcion(id=1, pelicula_id=1, sala_id=1, doblaje=True, subtitulos=False, fecha="2026-12-05", hora="19:00"),
]
next_id = {"pelicula": 2, "sala": 3, "funcion": 2}


#peliculas
@app.get("/peliculas", response_model=List[Pelicula])
def listar_peliculas(): return peliculas


@app.get("/peliculas/{id}", response_model=Pelicula)
def buscar_pelicula(id: int):
    for p in peliculas:
        if p.id == id: return p
    raise HTTPException(404, "Pelicula no encontrada")


@app.post("/peliculas", response_model=Pelicula, status_code=201)
def crear_pelicula(p: Pelicula):
    p.id = next_id["pelicula"];
    next_id["pelicula"] += 1
    peliculas.append(p);
    return p


@app.put("/peliculas/{id}", response_model=Pelicula)
def actualizar_pelicula(id: int, datos: Pelicula):
    for i, p in enumerate(peliculas):
        if p.id == id:
            datos.id = id;
            peliculas[i] = datos;
            return datos
    raise HTTPException(404, "Pelicula no encontrada")


@app.delete("/peliculas/{id}")
def eliminar_pelicula(id: int):
    global peliculas
    peliculas = [p for p in peliculas if p.id != id]
    return {"ok": True}


@app.get("/peliculas/{id}/funciones", response_model=List[Funcion])
def funciones_de_pelicula(id: int):
    return [f for f in funciones if f.pelicula_id == id]


#salas
@app.get("/salas", response_model=List[Sala])
def listar_salas(): return salas


@app.get("/salas/{id}", response_model=Sala)
def buscar_sala(id: int):
    for s in salas:
        if s.id == id: return s
    raise HTTPException(404, "Sala no encontrada")


@app.post("/salas", response_model=Sala, status_code=201)
def crear_sala(s: Sala):
    s.id = next_id["sala"];
    next_id["sala"] += 1
    salas.append(s);
    return s


@app.put("/salas/{id}", response_model=Sala)
def actualizar_sala(id: int, datos: Sala):
    for i, s in enumerate(salas):
        if s.id == id:
            datos.id = id;
            salas[i] = datos;
            return datos
    raise HTTPException(404, "Sala no encontrada")


@app.delete("/salas/{id}")
def eliminar_sala(id: int):
    global salas
    salas = [s for s in salas if s.id != id]
    return {"ok": True}


@app.patch("/salas/{id}/disponibilidad", response_model=Sala)
def cambiar_disponibilidad(id: int, datos: DisponibilidadUpdate):
    for s in salas:
        if s.id == id:
            s.disponible = datos.disponible
            return s
    raise HTTPException(404, "Sala no encontrada")


#funciones
@app.get("/funciones", response_model=List[Funcion])
def listar_funciones(): return funciones


@app.get("/funciones/{id}", response_model=Funcion)
def buscar_funcion(id: int):
    for f in funciones:
        if f.id == id: return f
    raise HTTPException(404, "Funcion no encontrada")


@app.post("/funciones", response_model=Funcion, status_code=201)
def crear_funcion(f: Funcion):
    f.id = next_id["funcion"];
    next_id["funcion"] += 1
    funciones.append(f);
    return f


@app.put("/funciones/{id}", response_model=Funcion)
def actualizar_funcion(id: int, datos: Funcion):
    for i, f in enumerate(funciones):
        if f.id == id:
            datos.id = id;
            funciones[i] = datos;
            return datos
    raise HTTPException(404, "Funcion no encontrada")


@app.delete("/funciones/{id}")
def eliminar_funcion(id: int):
    global funciones
    funciones = [f for f in funciones if f.id != id]
    return {"ok": True}