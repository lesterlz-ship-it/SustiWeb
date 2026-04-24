package com.examen.sustitutorio.matricula.repositorio;
import com.examen.sustitutorio.matricula.entidad.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
}
