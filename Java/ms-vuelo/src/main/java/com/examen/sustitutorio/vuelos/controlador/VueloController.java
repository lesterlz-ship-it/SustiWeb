package com.examen.sustitutorio.vuelos.controlador;
import com.examen.sustitutorio.vuelos.cliente.PersonaClient;
import com.examen.sustitutorio.vuelos.dto.PersonaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/boletos")
public class VueloController {
    @Autowired
    private PersonaClient personaClient;
    @PostMapping("/registrar")
    public ResponseEntity<String> registrarVuelo(@RequestParam String dniPasajero) {
        System.out.println("Intentando registrar vuelo para DNI: " + dniPasajero);
        try {
            PersonaDTO datos = personaClient.obtenerDatosPersona(dniPasajero);
            if (datos != null) {
                String msg = "Vuelo guardado ok para " + datos.getNombre() + " (DNI " + datos.getDni() + ")";
                return new ResponseEntity<>(msg, HttpStatus.CREATED);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No existe esa persona en el sistema de viajes");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("El servicio de datos de viaje no responde");
        }
    }
    @GetMapping("/publico")
    public ResponseEntity<String> mensajeLibre() {
        return ResponseEntity.ok("Acceso libre sin token concedido");
    }
}
