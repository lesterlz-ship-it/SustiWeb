package com.examen.sustitutorio.datosviaje.repositorio;
import com.examen.sustitutorio.datosviaje.entidad.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {
    Persona findByDni(String dni);
}
