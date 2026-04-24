package com.examen.sustitutorio.cambio.entidad;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
@Entity
@Table(name = "tipos_cambio")
@Data
public class TipoCambio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long monedaOrigenId;
    private Long monedaDestinoId;
    private Double factorCambio;
    private LocalDateTime fechaActualizacion;
}
