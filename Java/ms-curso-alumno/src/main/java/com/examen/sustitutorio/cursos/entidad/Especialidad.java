package com.examen.sustitutorio.cursos.entidad;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "especialidades")
@Data
public class Especialidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
}
