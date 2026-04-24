package com.examen.sustitutorio.orden.controlador;
import com.examen.sustitutorio.orden.cliente.CatalogoClient;
import com.examen.sustitutorio.orden.entidad.Orden;
import com.examen.sustitutorio.orden.repositorio.OrdenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.Map;
@RestController
@RequestMapping("/ordenes")
public class OrdenController {
    @Autowired
    private OrdenRepository ordenRepository;
    @Autowired
    private CatalogoClient catalogoClient;
    @PostMapping
    public ResponseEntity<Orden> create(@RequestBody Orden orden) {
        orden.setFecha(LocalDateTime.now());
        if (orden.getDetalles() != null) {
            for (var detalle : orden.getDetalles()) {
                Map<String, Object> producto = catalogoClient.getProductoById(detalle.getProductoId());
                if (producto != null) {
                    detalle.setPrecioUnitario((Double) producto.get("precio"));
                }
            }
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(ordenRepository.save(orden));
    }
    @GetMapping("/{id}")
    public ResponseEntity<Orden> getById(@PathVariable Long id) {
        return ordenRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
