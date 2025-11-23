package jyhs.s2torneos.repository;

import jyhs.s2torneos.entity.Datos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DatosRepository extends JpaRepository<Datos, Long> {
}
