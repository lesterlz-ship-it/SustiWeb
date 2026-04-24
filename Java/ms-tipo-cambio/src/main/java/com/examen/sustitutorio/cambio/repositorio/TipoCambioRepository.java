package com.examen.sustitutorio.cambio.repositorio;
import com.examen.sustitutorio.cambio.entidad.TipoCambio;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TipoCambioRepository extends JpaRepository<TipoCambio, Long> {
}
