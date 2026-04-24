package com.examen.sustitutorio.cambio.controlador;
import com.examen.sustitutorio.cambio.cliente.MonedaClient;
import com.examen.sustitutorio.cambio.entidad.TipoCambio;
import com.examen.sustitutorio.cambio.repositorio.TipoCambioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.Map;
@RestController
@RequestMapping("/cambio")
public class TipoCambioController {
    @Autowired
    private TipoCambioRepository tipoCambioRepository;
    @Autowired
    private MonedaClient monedaClient;
    @PostMapping
    public ResponseEntity<TipoCambio> create(@RequestBody TipoCambio tipoCambio) {
        Map<String, Object> m1 = monedaClient.getMonedaById(tipoCambio.getMonedaOrigenId());
        Map<String, Object> m2 = monedaClient.getMonedaById(tipoCambio.getMonedaDestinoId());
        if (m1 == null || m2 == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        tipoCambio.setFechaActualizacion(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(tipoCambioRepository.save(tipoCambio));
    }
    @GetMapping("/{id}")
    public ResponseEntity<TipoCambio> getById(@PathVariable Long id) {
        return tipoCambioRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
