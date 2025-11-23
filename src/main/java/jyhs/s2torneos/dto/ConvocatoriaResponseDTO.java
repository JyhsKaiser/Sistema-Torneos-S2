package jyhs.s2torneos.dto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jyhs.s2torneos.entity.Estado;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ConvocatoriaResponseDTO {
    private Long id;
    private String titulo;
    private String disciplina; // fútbol, básquetbol, etc.
    private String categoria; // varonil, femenil, mixta
    private String fuerza; // Nivel o categoría de habilidad
    private LocalDate fechaInicio; // Fecha de apertura de inscripciones
    private LocalDate fechaFin; // Fecha de cierre de inscripciones
    private LocalDate fechaJunta;
    private LocalDate fechaInauguracion;
    private LocalDate fechaClausura;
    private String sede;
    private String reglamentoUrl;
    private Estado estado; // EJ: "VIGENTE", "CERRADA", "FINALIZADA", "CANCELADA"

}
