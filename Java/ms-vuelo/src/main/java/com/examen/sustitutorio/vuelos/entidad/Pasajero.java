package com.examen.sustitutorio.vuelos.entidad;
import jakarta.persistence.*;
import lombok.Data;
@Data
@Entity
@Table(name = "pasajeros")
public class Pasajero {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombreCompleto;
    private String dni;
}
