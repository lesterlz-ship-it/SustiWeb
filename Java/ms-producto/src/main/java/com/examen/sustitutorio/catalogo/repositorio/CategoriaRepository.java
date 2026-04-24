package com.examen.sustitutorio.catalogo.repositorio;
import com.examen.sustitutorio.catalogo.entidad.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
