package com.examen.sustitutorio.moneda.entidad;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "monedas")
@Data
public class Moneda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codigo; 
    private String nombre;
    private Double valorReferencial;
}
