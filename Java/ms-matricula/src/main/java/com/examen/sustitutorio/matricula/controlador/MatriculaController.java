package com.examen.sustitutorio.matricula.controlador;
import com.examen.sustitutorio.matricula.cliente.CursoClient;
import com.examen.sustitutorio.matricula.entidad.Matricula;
import com.examen.sustitutorio.matricula.repositorio.MatriculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.Map;
@RestController
@RequestMapping("/matriculas")
public class MatriculaController {
    @Autowired
    private MatriculaRepository matriculaRepository;
    @Autowired
    private CursoClient cursoClient;
    @PostMapping
    public ResponseEntity<Matricula> matricular(@RequestBody Matricula matricula) {
        Map<String, Object> curso = cursoClient.getCursoById(matricula.getCursoId());
        if (curso == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        matricula.setFechaMatricula(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(matriculaRepository.save(matricula));
    }
    @GetMapping("/{id}")
    public ResponseEntity<Matricula> getById(@PathVariable Long id) {
        return matriculaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
