package com.examen.sustitutorio.datosviaje.controlador;
import com.examen.sustitutorio.datosviaje.entidad.Persona;
import com.examen.sustitutorio.datosviaje.servicio.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/persona")
public class PersonaController {
    @Autowired
    private PersonaService service;
    @GetMapping("/todos")
    public ResponseEntity<List<Persona>> listar() {
        List<Persona> lista = service.obtenerTodas();
        return ResponseEntity.ok(lista);
    }
    @PostMapping("/guardar")
    public ResponseEntity<Persona> crear(@RequestBody Persona p) {
        Persona guardada = service.guardar(p);
        return new ResponseEntity<>(guardada, HttpStatus.CREATED);
    }
    @GetMapping("/buscar/{dni}")
    public ResponseEntity<Persona> buscar(@PathVariable String dni) {
        Persona p = service.buscarPorDni(dni);
        if (p == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(p);
    }
}
