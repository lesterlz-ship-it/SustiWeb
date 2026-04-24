package com.examen.sustitutorio.cursos.controlador;
import com.examen.sustitutorio.cursos.entidad.Curso;
import com.examen.sustitutorio.cursos.repositorio.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/cursos")
public class CursoController {
    @Autowired
    private CursoRepository cursoRepository;
    @GetMapping
    public List<Curso> listAll() {
        return cursoRepository.findAll();
    }
    @GetMapping("/{id}")
    public Curso getById(@PathVariable Long id) {
        return cursoRepository.findById(id).orElse(null);
    }
    @PostMapping
    public Curso create(@RequestBody Curso curso) {
        return cursoRepository.save(curso);
    }
}
