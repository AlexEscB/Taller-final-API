"""Router del recurso Dueños: CRUD, paginación y mascotas por dueño."""
from fastapi import APIRouter, HTTPException, Query
from sqlmodel import select

from app.database import SessionDep
from app.models import Dueno, DuenoCreate, DuenoPublic, MascotaPublic

router = APIRouter(prefix="/duenos", tags=["Dueños"])


def obtener_dueno_o_404(id: int, session: SessionDep) -> Dueno:
    """Busca un dueño por id o lanza 404 si no existe.

    Args:
        id: identificador del dueño.
        session: sesión de base de datos de la petición.

    Returns:
        El dueño encontrado.

    Raises:
        HTTPException: 404 si el dueño no existe.
    """
    dueno = session.get(Dueno, id)
    if not dueno:
        raise HTTPException(status_code=404, detail=f"No existe el dueño con id {id}")
    return dueno


@router.get("", response_model=list[DuenoPublic], summary="Listar dueños")
def listar_duenos(
    session: SessionDep,
    offset: int = Query(default=0, ge=0),
    limit: int = Query(default=20, ge=1, le=100),
) -> list[DuenoPublic]:
    """Lista los dueños de forma paginada."""
    return list(session.exec(select(Dueno).offset(offset).limit(limit)))


@router.get("/{id}", response_model=DuenoPublic, summary="Consultar un dueño")
def consultar_dueno(id: int, session: SessionDep) -> DuenoPublic:
    """Consulta un dueño por su id."""
    return obtener_dueno_o_404(id, session)


@router.get(
    "/{id}/mascotas",
    response_model=list[MascotaPublic],
    summary="Mascotas de un dueño",
)
def listar_mascotas_de_dueno(id: int, session: SessionDep) -> list[MascotaPublic]:
    """Lista las mascotas registradas a nombre de un dueño."""
    return obtener_dueno_o_404(id, session).mascotas


@router.post("", response_model=DuenoPublic, status_code=201, summary="Crear un dueño")
def crear_dueno(datos: DuenoCreate, session: SessionDep) -> DuenoPublic:
    """Crea un dueño nuevo con los datos validados."""
    dueno = Dueno.model_validate(datos)
    session.add(dueno)
    session.commit()
    session.refresh(dueno)
    return dueno


@router.put("/{id}", response_model=DuenoPublic, summary="Reemplazar un dueño")
def reemplazar_dueno(id: int, datos: DuenoCreate, session: SessionDep) -> DuenoPublic:
    """Reemplaza por completo los datos de un dueño existente."""
    dueno = obtener_dueno_o_404(id, session)
    for campo, valor in datos.model_dump().items():
        setattr(dueno, campo, valor)
    session.add(dueno)
    session.commit()
    session.refresh(dueno)
    return dueno


@router.delete("/{id}", status_code=204, summary="Eliminar un dueño")
def eliminar_dueno(id: int, session: SessionDep) -> None:
    """Elimina un dueño solo si no tiene mascotas registradas."""
    dueno = obtener_dueno_o_404(id, session)
    if dueno.mascotas:
        raise HTTPException(
            status_code=409,
            detail=f"El dueño con id {id} tiene mascotas registradas y no se puede eliminar",
        )
    session.delete(dueno)
    session.commit()
