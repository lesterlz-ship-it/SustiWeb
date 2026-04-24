package com.examen.sustitutorio.vuelos.cliente;
import com.examen.sustitutorio.vuelos.dto.PersonaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
@FeignClient(name = "ms-viaje-persona", url = "http://ms-viaje-persona:8081")
public interface PersonaClient {
    @GetMapping("/persona/buscar/{dni}")
    PersonaDTO obtenerDatosPersona(@PathVariable("dni") String dni);
}
