package com.examen.sustitutorio.catalogo.repositorio;
import com.examen.sustitutorio.catalogo.entidad.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
