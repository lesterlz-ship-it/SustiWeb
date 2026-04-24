package com.examen.sustitutorio.catalogo.entidad;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "productos")
@Data
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Double precio;
    private Integer stock;
    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;
    @ManyToMany
    @JoinTable(
      name = "producto_etiqueta", 
      joinColumns = @JoinColumn(name = "producto_id"), 
      inverseJoinColumns = @JoinColumn(name = "etiqueta_id"))
    private java.util.List<Etiqueta> etiquetas;
}
