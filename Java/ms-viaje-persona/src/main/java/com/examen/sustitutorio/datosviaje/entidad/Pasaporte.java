package com.examen.sustitutorio.datosviaje.entidad;
import jakarta.persistence.*;
import lombok.Data;
@Data
@Entity
@Table(name = "pasaportes")
public class Pasaporte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numero;
    private String paisEmision;
}
