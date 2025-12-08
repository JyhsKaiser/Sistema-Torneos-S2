package jyhs.s2torneos.repository;

import jyhs.s2torneos.entity.Convocatoria;
import jyhs.s2torneos.entity.Estado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConvocatoriaRepository extends JpaRepository<Convocatoria, Long> {
    List<Convocatoria> findByEstadoAndDisciplina(Estado estado, String disciplina);

    List<Convocatoria> findConvocatoriaByEstado(Estado estado);
}
