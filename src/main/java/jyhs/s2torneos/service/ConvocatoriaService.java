package jyhs.s2torneos.service;

import aj.org.objectweb.asm.commons.Remapper;
import jyhs.s2torneos.dto.ConvocatoriaResponseDTO;
import jyhs.s2torneos.entity.Convocatoria;
import jyhs.s2torneos.entity.Estado;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface ConvocatoriaService {
    List<ConvocatoriaResponseDTO> encontrarPorEstadoYDiciplina(Estado estado, String disciplina);

    ConvocatoriaResponseDTO crearConvocatoria(Convocatoria convocatoria);

    ConvocatoriaResponseDTO encontrarPorId(Long id);


    ConvocatoriaResponseDTO actualizarParcialmenteConvocatoria(Long id, Convocatoria convocatoria);

    void eliminarTodasConvocatorias();

    List<ConvocatoriaResponseDTO> encontrarPorEstado(Estado estado);

    List<ConvocatoriaResponseDTO> obtenerTodasLasConvocatorias();
}
