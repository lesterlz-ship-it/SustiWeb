package com.examen.sustitutorio.orden.repositorio;
import com.examen.sustitutorio.orden.entidad.Orden;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrdenRepository extends JpaRepository<Orden, Long> {
}
