package com.examen.sustitutorio.cursos.controlador;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/alumnos")
public class AlumnoController {
    @GetMapping("/{id}")
    public ResponseEntity<String> obtenerAlumno(@PathVariable Long id) {
        return ResponseEntity.ok("Datos del alumno con ID: " + id);
    }
}
