package com.examen.sustitutorio.orden.entidad;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "detalles_orden")
@Data
public class DetalleOrden {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long productoId;
    private Integer cantidad;
    private Double precioUnitario;
}
