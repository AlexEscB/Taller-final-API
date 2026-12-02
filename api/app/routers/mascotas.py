"""Router del recurso Mascotas: CRUD con validación del dueño."""
from fastapi import APIRouter, HTTPException, Query
from sqlmodel import select

from app.database import SessionDep
from app.models import Dueno, Mascota, MascotaCreate, MascotaPublic

router = APIRouter(prefix="/mascotas", tags=["Mascotas"])


def obtener_mascota_o_404(id: int, session: SessionDep) -> Mascota:
    """Busca una mascota por id o lanza 404 si no existe.

    Args:
        id: identificador de la mascota.
        session: sesión de base de datos de la petición.

    Returns:
        La mascota encontrada.

    Raises:
        HTTPException: 404 si la mascota no existe.
    """
    mascota = session.get(Mascota, id)
    if not mascota:
        raise HTTPException(
            status_code=404, detail=f"No existe la mascota con id {id}"
        )
    return mascota


def validar_dueno(dueno_id: int, session: SessionDep) -> None:
    """Comprueba que exista el dueño indicado.

    Args:
        dueno_id: identificador del dueño a validar.
        session: sesión de base de datos de la petición.

    Raises:
        HTTPException: 404 si el dueño no existe.
    """
    if not session.get(Dueno, dueno_id):
        raise HTTPException(
            status_code=404, detail=f"No existe el dueño con id {dueno_id}"
        )


@router.get("", response_model=list[MascotaPublic], summary="Listar mascotas")
def listar_mascotas(
    session: SessionDep,
    offset: int = Query(default=0, ge=0),
    limit: int = Query(default=20, ge=1, le=100),
) -> list[MascotaPublic]:
    """Lista las mascotas de forma paginada."""
    return list(session.exec(select(Mascota).offset(offset).limit(limit)))


@router.get("/{id}", response_model=MascotaPublic, summary="Consultar una mascota")
def consultar_mascota(id: int, session: SessionDep) -> MascotaPublic:
    """Consulta una mascota por su id."""
    return obtener_mascota_o_404(id, session)


@router.post(
    "", response_model=MascotaPublic, status_code=201, summary="Crear una mascota"
)
def crear_mascota(datos: MascotaCreate, session: SessionDep) -> MascotaPublic:
    """Crea una mascota nueva validando que su dueño exista."""
    validar_dueno(datos.dueno_id, session)
    mascota = Mascota.model_validate(datos)
    session.add(mascota)
    session.commit()
    session.refresh(mascota)
    return mascota


@router.put("/{id}", response_model=MascotaPublic, summary="Reemplazar una mascota")
def reemplazar_mascota(
    id: int, datos: MascotaCreate, session: SessionDep
) -> MascotaPublic:
    """Reemplaza por completo una mascota validando el dueño indicado."""
    mascota = obtener_mascota_o_404(id, session)
    validar_dueno(datos.dueno_id, session)
    for campo, valor in datos.model_dump().items():
        setattr(mascota, campo, valor)
    session.add(mascota)
    session.commit()
    session.refresh(mascota)
    return mascota


@router.delete("/{id}", status_code=204, summary="Eliminar una mascota")
def eliminar_mascota(id: int, session: SessionDep) -> None:
    """Elimina una mascota solo si no tiene citas registradas."""
    mascota = obtener_mascota_o_404(id, session)
    if mascota.citas:
        raise HTTPException(
            status_code=409,
            detail=f"La mascota con id {id} tiene citas registradas y no se puede eliminar",
        )
    session.delete(mascota)
    session.commit()
