package com.example.parcial2.Servicios;

import com.example.parcial2.modelos.DetalleCine;
import com.example.parcial2.repositorios.IDetalleCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalleCineServicio {

    @Autowired
    private IDetalleCineRepositorio detalleCineRepositorio;

    public DetalleCine guardarDetalle(DetalleCine detalle) {
        return detalleCineRepositorio.save(detalle);
    }
}
