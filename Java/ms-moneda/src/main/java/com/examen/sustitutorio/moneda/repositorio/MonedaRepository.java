package com.examen.sustitutorio.moneda.repositorio;
import com.examen.sustitutorio.moneda.entidad.Moneda;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MonedaRepository extends JpaRepository<Moneda, Long> {
}
