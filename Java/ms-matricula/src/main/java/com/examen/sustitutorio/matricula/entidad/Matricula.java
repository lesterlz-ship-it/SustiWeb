package com.examen.sustitutorio.matricula.entidad;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
@Entity
@Table(name = "matriculas")
@Data
public class Matricula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long cursoId;
    private LocalDateTime fechaMatricula;
    @ManyToOne
    @JoinColumn(name = "alumno_id")
    private Alumno alumno;
}
