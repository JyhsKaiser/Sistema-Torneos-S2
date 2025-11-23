package jyhs.s2torneos.service;

import jyhs.s2torneos.entity.Datos;
import jyhs.s2torneos.repository.DatosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ReactiveAdapterRegistry;
import org.springframework.stereotype.Service;

@Service
public class DatosServiceImp implements DatosService{
    @Autowired
    private DatosRepository datosRepository;

    public Datos postDatos(Datos datos) {
        System.out.println("");
        return datos;
    }

}
