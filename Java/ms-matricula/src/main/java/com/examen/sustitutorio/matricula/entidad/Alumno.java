package com.examen.sustitutorio.matricula.entidad;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "alumnos")
@Data
public class Alumno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String apellido;
    private String codigo;
}
