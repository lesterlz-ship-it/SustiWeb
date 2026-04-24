package com.examen.sustitutorio.datosviaje.controlador;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/viaje")
public class ViajeController {
    @GetMapping("/{id}")
    public ResponseEntity<String> obtenerViaje(@PathVariable Long id) {
        return ResponseEntity.ok("Datos del viaje con ID: " + id);
    }
}
