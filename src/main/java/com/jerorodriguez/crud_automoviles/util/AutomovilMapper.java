package com.jerorodriguez.crud_automoviles.util;

import com.jerorodriguez.crud_automoviles.dto.AutomovilDTO;
import com.jerorodriguez.crud_automoviles.entity.Automovil;

/**
 * Utilidad para mapear entre entidades Automovil y DTOs.
 * Implementa el patrón Mapper para separar la capa de dominio de la capa de presentación.
 */
public class AutomovilMapper {

    /**
     * Convierte una entidad Automovil a un DTO.
     *
     * @param automovil La entidad a convertir
     * @return El DTO correspondiente
     */
    public static AutomovilDTO toDTO(Automovil automovil) {
        if (automovil == null) {
            return null;
        }
        return new AutomovilDTO(
                automovil.getId(),
                automovil.getMarca(),
                automovil.getModelo(),
                automovil.getPlaca(),
                automovil.getAño(),
                automovil.getColor()
        );
    }

    /**
     * Convierte un DTO a una entidad Automovil.
     *
     * @param dto El DTO a convertir
     * @return La entidad correspondiente
     */
    public static Automovil toEntity(AutomovilDTO dto) {
        if (dto == null) {
            return null;
        }
        Automovil automovil = new Automovil(
                dto.getMarca(),
                dto.getModelo(),
                dto.getPlaca(),
                dto.getAño(),
                dto.getColor()
        );
        if (dto.getId() != null) {
            automovil.setId(dto.getId());
        }
        return automovil;
    }

    /**
     * Actualiza una entidad existente con los datos de un DTO.
     *
     * @param automovil La entidad a actualizar
     * @param dto El DTO con los nuevos datos
     */
    public static void updateEntityFromDTO(Automovil automovil, AutomovilDTO dto) {
        if (automovil == null || dto == null) {
            return;
        }
        automovil.setMarca(dto.getMarca());
        automovil.setModelo(dto.getModelo());
        automovil.setPlaca(dto.getPlaca());
        automovil.setAño(dto.getAño());
        automovil.setColor(dto.getColor());
    }
}

