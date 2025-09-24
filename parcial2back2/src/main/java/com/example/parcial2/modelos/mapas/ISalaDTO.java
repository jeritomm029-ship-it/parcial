package com.example.parcial2.modelos.mapas;

import com.example.parcial2.modelos.Sala;
import com.example.parcial2.modelos.dtos.SalaDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;


@Mapper(componentModel = "spring")
public interface ISalaDTO {
    ISalaDTO INSTANCE = Mappers.getMapper(ISalaDTO.class);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "capacidad", target = "capacidad")
    @Mapping(source = "tipo", target = "tipo")
    SalaDTO convertir_modelo_a_dto(Sala sala);

    List<SalaDTO> convertir_a_lista_dto(List<Sala>lista);

}
