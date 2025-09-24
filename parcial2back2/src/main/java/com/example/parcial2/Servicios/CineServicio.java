package com.example.parcial2.Servicios;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.repositorios.ICineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineServicio {

    @Autowired
    private ICineRepositorio cineRepositorio;

    public Cine guardarCine(Cine cine) {
        return cineRepositorio.save(cine);
    }
}
