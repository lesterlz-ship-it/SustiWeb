package com.examen.sustitutorio.orden.cliente;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Map;
@FeignClient(name = "ms-producto", url = "http://ms-producto:8084")
public interface CatalogoClient {
    @GetMapping("/productos/{id}")
    Map<String, Object> getProductoById(@PathVariable("id") Long id);
}
