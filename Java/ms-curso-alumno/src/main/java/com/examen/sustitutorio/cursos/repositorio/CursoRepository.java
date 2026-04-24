package com.examen.sustitutorio.cursos.repositorio;
import com.examen.sustitutorio.cursos.entidad.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CursoRepository extends JpaRepository<Curso, Long> {
}
