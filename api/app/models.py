"""Modelos SQLModel de VetCare: Dueno, Mascota y Cita.

Cada recurso sigue el patrón de cuatro clases:
``XBase`` (atributos y validaciones comunes), ``X`` (tabla),
``XCreate`` (entrada sin id) y ``XPublic`` (salida con id).
"""
from pydantic import Field as PydField
from sqlmodel import Field, Relationship, SQLModel


class DuenoBase(SQLModel):
    """Atributos y validaciones comunes de un dueño."""

    nombre: str = Field(min_length=2, max_length=100)
    telefono: str = Field(min_length=7, max_length=15)
    correo: str = Field(min_length=5, max_length=120)
    direccion: str = Field(min_length=5, max_length=150)


class Dueno(DuenoBase, table=True):
    """Tabla ``dueno``: persona responsable de una o varias mascotas."""

    id: int | None = Field(default=None, primary_key=True)
    mascotas: list["Mascota"] = Relationship(back_populates="dueno")


class DuenoCreate(DuenoBase):
    """Datos para crear un dueño (sin id)."""


class DuenoPublic(DuenoBase):
    """Datos de un dueño que la API entrega al cliente (con id)."""

    id: int


class MascotaBase(SQLModel):
    """Atributos y validaciones comunes de una mascota."""

    nombre: str = Field(min_length=1, max_length=60)
    especie: str = Field(min_length=2, max_length=40)
    edad: int = Field(ge=0, le=40)
    peso: float = Field(gt=0, le=200)
    dueno_id: int = Field(foreign_key="dueno.id", index=True)


class Mascota(MascotaBase, table=True):
    """Tabla ``mascota``: animal registrado en la clínica."""

    id: int | None = Field(default=None, primary_key=True)
    dueno: Dueno = Relationship(back_populates="mascotas")
    citas: list["Cita"] = Relationship(back_populates="mascota")


class MascotaCreate(MascotaBase):
    """Datos para crear una mascota (sin id)."""


class MascotaPublic(MascotaBase):
    """Datos de una mascota que la API entrega al cliente (con id)."""

    id: int


class CitaBase(SQLModel):
    """Atributos y validaciones comunes de una cita."""

    fecha: str = PydField(pattern=r"^\d{4}-\d{2}-\d{2}$")
    motivo: str = Field(min_length=3, max_length=200)
    estado: str = PydField(
        default="pendiente", pattern=r"^(pendiente|atendida|cancelada)$"
    )
    costo: float = Field(ge=0)
    mascota_id: int = Field(foreign_key="mascota.id", index=True)


class Cita(CitaBase, table=True):
    """Tabla ``cita``: turno agendado para atender a una mascota."""

    id: int | None = Field(default=None, primary_key=True)
    mascota: Mascota = Relationship(back_populates="citas")


class CitaCreate(CitaBase):
    """Datos para crear una cita (sin id)."""


class CitaPublic(CitaBase):
    """Datos de una cita que la API entrega al cliente (con id)."""

    id: int
