package com.examen.sustitutorio.cursos.entidad;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "cursos")
@Data
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Integer creditos;
    @ManyToOne
    @JoinColumn(name = "especialidad_id")
    private Especialidad especialidad;
}
