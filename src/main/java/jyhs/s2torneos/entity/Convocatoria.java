package jyhs.s2torneos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Convocatoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //@Column(nullable = false)
    private String titulo;

    //@Column(nullable = false)
    private String disciplina; // fútbol, básquetbol, etc.

    //@Column(nullable = false)
    private String categoria; // varonil, femenil, mixta

    //@Column(nullable = false)
    private String fuerza; // Nivel o categoría de habilidad

    private LocalDate fechaInicio; // Fecha de apertura de inscripciones
    private LocalDate fechaFin; // Fecha de cierre de inscripciones

    private LocalDate fechaJunta;
    private LocalDate fechaInauguracion;
    private LocalDate fechaClausura;

    private String sede;

    // URL o referencia al documento de reglamento (RNF-04)
    private String reglamentoUrl;

    //@Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Estado estado; // EJ: "VIGENTE", "CERRADA", "FINALIZADA", "CANCELADA"
}
