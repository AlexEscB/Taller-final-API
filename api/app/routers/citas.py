"""Router del recurso Citas: CRUD y filtro opcional por estado."""
from typing import Annotated

from fastapi import APIRouter, HTTPException, Query
from sqlmodel import select

from app.database import SessionDep
from app.models import Cita, CitaCreate, CitaPublic, Mascota

router = APIRouter(prefix="/citas", tags=["Citas"])

PATRON_ESTADO = r"^(pendiente|atendida|cancelada)$"


def obtener_cita_o_404(id: int, session: SessionDep) -> Cita:
    """Busca una cita por id o lanza 404 si no existe.

    Args:
        id: identificador de la cita.
        session: sesión de base de datos de la petición.

    Returns:
        La cita encontrada.

    Raises:
        HTTPException: 404 si la cita no existe.
    """
    cita = session.get(Cita, id)
    if not cita:
        raise HTTPException(status_code=404, detail=f"No existe la cita con id {id}")
    return cita


def validar_mascota(mascota_id: int, session: SessionDep) -> None:
    """Comprueba que exista la mascota indicada.

    Args:
        mascota_id: identificador de la mascota a validar.
        session: sesión de base de datos de la petición.

    Raises:
        HTTPException: 404 si la mascota no existe.
    """
    if not session.get(Mascota, mascota_id):
        raise HTTPException(
            status_code=404, detail=f"No existe la mascota con id {mascota_id}"
        )


@router.get("", response_model=list[CitaPublic], summary="Listar citas")
def listar_citas(
    session: SessionDep,
    estado: Annotated[str | None, Query(pattern=PATRON_ESTADO)] = None,
    offset: int = Query(default=0, ge=0),
    limit: int = Query(default=20, ge=1, le=100),
) -> list[CitaPublic]:
    """Lista las citas, con filtro opcional por estado, de forma paginada."""
    consulta = select(Cita)
    if estado is not None:
        consulta = consulta.where(Cita.estado == estado)
    return list(session.exec(consulta.offset(offset).limit(limit)))


@router.get("/{id}", response_model=CitaPublic, summary="Consultar una cita")
def consultar_cita(id: int, session: SessionDep) -> CitaPublic:
    """Consulta una cita por su id."""
    return obtener_cita_o_404(id, session)


@router.post("", response_model=CitaPublic, status_code=201, summary="Crear una cita")
def crear_cita(datos: CitaCreate, session: SessionDep) -> CitaPublic:
    """Crea una cita nueva validando que su mascota exista."""
    validar_mascota(datos.mascota_id, session)
    cita = Cita.model_validate(datos)
    session.add(cita)
    session.commit()
    session.refresh(cita)
    return cita


@router.put("/{id}", response_model=CitaPublic, summary="Reemplazar una cita")
def reemplazar_cita(id: int, datos: CitaCreate, session: SessionDep) -> CitaPublic:
    """Reemplaza por completo una cita validando la mascota indicada."""
    cita = obtener_cita_o_404(id, session)
    validar_mascota(datos.mascota_id, session)
    for campo, valor in datos.model_dump().items():
        setattr(cita, campo, valor)
    session.add(cita)
    session.commit()
    session.refresh(cita)
    return cita


@router.delete("/{id}", status_code=204, summary="Eliminar una cita")
def eliminar_cita(id: int, session: SessionDep) -> None:
    """Elimina una cita por su id."""
    cita = obtener_cita_o_404(id, session)
    session.delete(cita)
    session.commit()
