package com.example.parcial2.modelos.dtos;

public class SalaDTO {

    private Integer id;
    private Integer capacidad;
    private String tipo;

    public SalaDTO() {
    }

    public SalaDTO(Integer capacidad, Integer id, String tipo) {
        this.capacidad = capacidad;
        this.id = id;
        this.tipo = tipo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }
}
