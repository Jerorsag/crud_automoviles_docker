package com.jerorodriguez.crud_automoviles.service;

import com.jerorodriguez.crud_automoviles.dto.AutomovilDTO;

import java.util.List;

/**
 * Interfaz del servicio para operaciones CRUD de Automovil.
 * Define el contrato que debe cumplir la implementación del servicio.
 */
public interface AutomovilService {

    /**
     * Registra un nuevo automóvil en el sistema.
     *
     * @param automovilDTO DTO con los datos del automóvil a registrar
     * @return DTO del automóvil registrado
     */
    AutomovilDTO registrarAutomovil(AutomovilDTO automovilDTO);

    /**
     * Lista todos los automóviles registrados.
     *
     * @return Lista de DTOs de automóviles
     */
    List<AutomovilDTO> listarAutomoviles();

    /**
     * Busca un automóvil por su ID.
     *
     * @param id ID del automóvil a buscar
     * @return DTO del automóvil encontrado
     */
    AutomovilDTO buscarPorId(Long id);

    /**
     * Busca un automóvil por su placa.
     *
     * @param placa Placa del automóvil a buscar
     * @return DTO del automóvil encontrado
     */
    AutomovilDTO buscarPorPlaca(String placa);

    /**
     * Actualiza los datos de un automóvil existente.
     *
     * @param id ID del automóvil a actualizar
     * @param automovilDTO DTO con los nuevos datos
     * @return DTO del automóvil actualizado
     */
    AutomovilDTO actualizarAutomovil(Long id, AutomovilDTO automovilDTO);

    /**
     * Elimina un automóvil del sistema.
     *
     * @param id ID del automóvil a eliminar
     */
    void eliminarAutomovil(Long id);
}

