package com.examen.sustitutorio.datosviaje.servicio;
import com.examen.sustitutorio.datosviaje.entidad.Persona;
import com.examen.sustitutorio.datosviaje.repositorio.PersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class PersonaService {
    @Autowired
    private PersonaRepository repo;
    public List<Persona> obtenerTodas() {
        System.out.println("Buscando a todos los registrados..."); 
        return repo.findAll();
    }
    public Persona guardar(Persona p) {
        if (p.getDni() == null || p.getDni().isEmpty()) {
            throw new RuntimeException("El DNI es obligatorio, profe");
        }
        return repo.save(p);
    }
    public Persona buscarPorDni(String dni) {
        return repo.findByDni(dni);
    }
}
