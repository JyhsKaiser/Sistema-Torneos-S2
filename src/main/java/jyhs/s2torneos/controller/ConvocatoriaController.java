package jyhs.s2torneos.controller;


import jyhs.s2torneos.dto.ConvocatoriaResponseDTO;
import jyhs.s2torneos.entity.Convocatoria;
import jyhs.s2torneos.entity.Estado;
import jyhs.s2torneos.service.ConvocatoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/convocatorias")
public class ConvocatoriaController {

    //Listar convocatorias: GET /api/v2/convocatorias?estado=VIGENTE
// Obtener detalles: GET /api/v2/convocatorias/{id}
    @Autowired
    private ConvocatoriaService convocatoriaService;

    @GetMapping("/todas-las-convocatorias")
    public ResponseEntity<?> getConvocatorias() {
        List<ConvocatoriaResponseDTO> responseDTO = convocatoriaService.obtenerTodasLasConvocatorias();
        if (responseDTO == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(responseDTO);
    }

    /**
     * RF-02, RF-04: Permite listar y filtrar convocatorias vigentes.
     * Endpoint que consume el cliente REST de S1 (para listar en la UI)
     * ej. http://localhost:8080/api/v1/convocatorias?estado=VIGENTE&disciplina=Fútbol
     */
    @GetMapping
    public ResponseEntity<List<ConvocatoriaResponseDTO>> getAllConvocatoriasPorEstadoYDisciplina(
            @RequestParam(required = false) Estado estado,
            @RequestParam(required = false) String disciplina) {

        List<ConvocatoriaResponseDTO> convocatorias = convocatoriaService.encontrarPorEstadoYDiciplina(estado, disciplina);
        return ResponseEntity.ok(convocatorias);
    }

    @GetMapping("/estado")
    public ResponseEntity<?> getAllConvocatoriasporEstado(@RequestParam(required = false) Estado estado) {
        List<ConvocatoriaResponseDTO> respuesta = convocatoriaService.encontrarPorEstado(estado);
        if(respuesta.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(respuesta);
    }

    /**
     * Endpoint principal para la comunicación Síncrona.
     * Consumido por S1 para validar si un equipo se está inscribiendo a un torneo válido.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ConvocatoriaResponseDTO> getConvocatoriaById(@PathVariable Long id) {
        ConvocatoriaResponseDTO convocatoria = convocatoriaService.encontrarPorId(id);
        return ResponseEntity.ok(convocatoria);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ConvocatoriaResponseDTO> patchConvocatoria(
            @PathVariable Long id,
            @RequestBody Convocatoria convocatoria) {

        // Llama al servicio para realizar la actualización parcial
        ConvocatoriaResponseDTO responseDTO = convocatoriaService.actualizarParcialmenteConvocatoria(id, convocatoria);

        // Devuelve una respuesta HTTP 200 OK con el recurso actualizado
        // Si la actualización fue exitosa, se usa 200 OK (o 204 No Content si no hay cuerpo de respuesta)
        return ResponseEntity.ok(responseDTO);
    }

    // RF-01, RF-03: Endpoint para que el Admin CREE o ACTUALICE (no se muestra la lógica completa)
    @PostMapping
    public ResponseEntity<ConvocatoriaResponseDTO> postConvocatoria(@RequestBody Convocatoria convocatoria) {
        ConvocatoriaResponseDTO newConvocatoria = convocatoriaService.crearConvocatoria(convocatoria);
        return ResponseEntity
                .status(HttpStatus.CREATED) // Código 201
                .body(newConvocatoria);
    }


    @DeleteMapping
    public ResponseEntity<?> deleteTodasConvocatorias() {
        convocatoriaService.eliminarTodasConvocatorias();
        return ResponseEntity.noContent().build();
    }
}
