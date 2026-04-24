package com.examen.sustitutorio.cambio.cliente;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Map;
@FeignClient(name = "ms-moneda", url = "http://ms-moneda:8088")
public interface MonedaClient {
    @GetMapping("/monedas/{id}")
    Map<String, Object> getMonedaById(@PathVariable("id") Long id);
}
