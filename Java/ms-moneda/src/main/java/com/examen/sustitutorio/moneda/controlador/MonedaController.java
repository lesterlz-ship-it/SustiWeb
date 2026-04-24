package com.examen.sustitutorio.moneda.controlador;
import com.examen.sustitutorio.moneda.entidad.Moneda;
import com.examen.sustitutorio.moneda.repositorio.MonedaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/monedas")
public class MonedaController {
    @Autowired
    private MonedaRepository monedaRepository;
    @GetMapping
    public List<Moneda> listAll() {
        return monedaRepository.findAll();
    }
    @GetMapping("/{id}")
    public Moneda getById(@PathVariable Long id) {
        return monedaRepository.findById(id).orElse(null);
    }
    @PostMapping
    public Moneda create(@RequestBody Moneda moneda) {
        return monedaRepository.save(moneda);
    }
}
