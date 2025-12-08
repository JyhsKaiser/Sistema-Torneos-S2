package jyhs.s2torneos.service;

import jakarta.transaction.Transactional;
import jyhs.s2torneos.dto.ConvocatoriaResponseDTO;
import jyhs.s2torneos.entity.Convocatoria;
import jyhs.s2torneos.entity.Estado;
import jyhs.s2torneos.repository.ConvocatoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class ConvocatoriaServiceImp implements ConvocatoriaService {

    @Autowired
    private ConvocatoriaRepository convocatoriaRepository;

    @Transactional
    @Override
    public List<ConvocatoriaResponseDTO> obtenerTodasLasConvocatorias()
    {
        List<Convocatoria> listaConvocatorias = convocatoriaRepository.findAll();
        List<ConvocatoriaResponseDTO> responseDTO = new ArrayList<>();
        listaConvocatorias.forEach(convocatoria -> {
            responseDTO.add(convertirConvocatoriaADTO(convocatoria));
        });
        return responseDTO;
    }

    @Override
    @Transactional
    public ConvocatoriaResponseDTO encontrarPorId(Long id) {
        Convocatoria convocatoria = convocatoriaRepository.findById(id).orElse(null);
        ConvocatoriaResponseDTO convocatoriaResponseDTO = convertirConvocatoriaADTO(convocatoria);
        return convocatoriaResponseDTO;
    }

    @Override
    @Transactional
    public List<ConvocatoriaResponseDTO> encontrarPorEstadoYDiciplina(Estado estado, String disciplina) {
        List<Convocatoria> listaConvocatorias = convocatoriaRepository.findByEstadoAndDisciplina(estado, disciplina);
        List<ConvocatoriaResponseDTO> listaConvocatoriaResponseDTO = new ArrayList<>();
        listaConvocatorias.forEach(convocatoria -> {
            ConvocatoriaResponseDTO convotacoriaDTO = convertirConvocatoriaADTO(convocatoria);
            listaConvocatoriaResponseDTO.add(convotacoriaDTO);
        });
        return listaConvocatoriaResponseDTO;
    }

    @Transactional
    @Override
    public List<ConvocatoriaResponseDTO> encontrarPorEstado(Estado estado)
    {
            List<Convocatoria> listaConvocatorias = convocatoriaRepository.findConvocatoriaByEstado(estado);
            if(listaConvocatorias.isEmpty())
            {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Convocatorias no encontradas");
            }
            List<ConvocatoriaResponseDTO> listaConvocatoriaResponseDTO = new ArrayList<>();
            listaConvocatorias.forEach(convocatoria -> {
                listaConvocatoriaResponseDTO.add(convertirConvocatoriaADTO(convocatoria));
            });
            return listaConvocatoriaResponseDTO;
    }

    @Override
    @Transactional
    public ConvocatoriaResponseDTO crearConvocatoria(Convocatoria convocatoria) {
        Convocatoria newConvocatoria = convocatoriaRepository.save(convocatoria);
        return convertirConvocatoriaADTO(newConvocatoria);
    }

    @Override
    @Transactional
    public ConvocatoriaResponseDTO actualizarParcialmenteConvocatoria(Long id, Convocatoria nuevaConvocatoria) {
        Convocatoria convocatoria = convocatoriaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Convocatoria con ID " + id + " no encontrada"
                ));

        // --- ATRIBUTOS TIPO STRING ---

// Si el título viene en el DTO, lo actualizamos.
        if (nuevaConvocatoria.getTitulo() != null) {
            convocatoria.setTitulo(nuevaConvocatoria.getTitulo());
        }

// Si la disciplina viene en el DTO, lo actualizamos.
        if (nuevaConvocatoria.getDisciplina() != null) {
            convocatoria.setDisciplina(nuevaConvocatoria.getDisciplina());
        }

// Si la categoría viene en el DTO, lo actualizamos.
        if (nuevaConvocatoria.getCategoria() != null) {
            convocatoria.setCategoria(nuevaConvocatoria.getCategoria());
        }

// Si la fuerza (nivel) viene en el DTO, lo actualizamos.
        if (nuevaConvocatoria.getFuerza() != null) {
            convocatoria.setFuerza(nuevaConvocatoria.getFuerza());
        }

// Si la sede viene en el DTO, lo actualizamos.
        if (nuevaConvocatoria.getSede() != null) {
            convocatoria.setSede(nuevaConvocatoria.getSede());
        }

// Si la URL del reglamento viene en el DTO, lo actualizamos.
        if (nuevaConvocatoria.getReglamentoUrl() != null) {
            convocatoria.setReglamentoUrl(nuevaConvocatoria.getReglamentoUrl());
        }

// Si el estado viene en el DTO, lo actualizamos.
        if (nuevaConvocatoria.getEstado() != null) {
            convocatoria.setEstado(nuevaConvocatoria.getEstado());
        }

// --- ATRIBUTOS TIPO FECHA (LocalDate) ---

// Si la fecha de inicio viene en el DTO, lo actualizamos.
        if (nuevaConvocatoria.getFechaInicio() != null) {
            convocatoria.setFechaInicio(nuevaConvocatoria.getFechaInicio());
        }

// Si la fecha de fin viene en el DTO, lo actualizamos.
        if (nuevaConvocatoria.getFechaFin() != null) {
            convocatoria.setFechaFin(nuevaConvocatoria.getFechaFin());
        }

// Si la fecha de junta viene en el DTO, lo actualizamos.
        if (nuevaConvocatoria.getFechaJunta() != null) {
            convocatoria.setFechaJunta(nuevaConvocatoria.getFechaJunta());
        }

// Si la fecha de inauguración viene en el DTO, lo actualizamos.
        if (nuevaConvocatoria.getFechaInauguracion() != null) {
            convocatoria.setFechaInauguracion(nuevaConvocatoria.getFechaInauguracion());
        }

// Si la fecha de clausura viene en el DTO, lo actualizamos.
        if (nuevaConvocatoria.getFechaClausura() != null) {
            convocatoria.setFechaClausura(nuevaConvocatoria.getFechaClausura());
        }

        convocatoriaRepository.save(convocatoria);

        ConvocatoriaResponseDTO convocatoriaResponseDTO = convertirConvocatoriaADTO(convocatoria);
        return convocatoriaResponseDTO;
    }


    @Override
    @Transactional
    public void eliminarTodasConvocatorias()
    {
        convocatoriaRepository.deleteAll();
    }

    public ConvocatoriaResponseDTO convertirConvocatoriaADTO(Convocatoria convocatoria) {
        ConvocatoriaResponseDTO convocatoriaResponseDTO = new ConvocatoriaResponseDTO();
        convocatoriaResponseDTO.setId(convocatoria.getId());
        convocatoriaResponseDTO.setTitulo(convocatoria.getTitulo());
        convocatoriaResponseDTO.setCategoria(convocatoria.getCategoria());
        convocatoriaResponseDTO.setDisciplina(convocatoria.getDisciplina());

        convocatoriaResponseDTO.setEstado(convocatoria.getEstado());

        convocatoriaResponseDTO.setFechaFin(convocatoria.getFechaFin());
        convocatoriaResponseDTO.setFechaInicio(convocatoria.getFechaInicio());
        convocatoriaResponseDTO.setFechaClausura(convocatoria.getFechaClausura());
        convocatoriaResponseDTO.setFechaJunta(convocatoria.getFechaJunta());
        convocatoriaResponseDTO.setFuerza(convocatoria.getFuerza());
        convocatoriaResponseDTO.setFechaInauguracion(convocatoria.getFechaInauguracion());
        convocatoriaResponseDTO.setSede(convocatoria.getSede());
        convocatoriaResponseDTO.setReglamentoUrl(convocatoria.getReglamentoUrl());
        return convocatoriaResponseDTO;
    }

}
