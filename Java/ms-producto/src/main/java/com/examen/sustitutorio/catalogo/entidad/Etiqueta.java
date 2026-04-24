package com.examen.sustitutorio.catalogo.entidad;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;
@Entity
@Table(name = "etiquetas")
@Data
public class Etiqueta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    @ManyToMany(mappedBy = "etiquetas")
    private List<Producto> productos;
}
