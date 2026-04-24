package com.examen.sustitutorio.catalogo.entidad;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;
@Entity
@Table(name = "categorias")
@Data
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String descripcion;
}
