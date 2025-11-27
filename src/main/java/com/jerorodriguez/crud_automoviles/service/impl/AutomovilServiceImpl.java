package com.jerorodriguez.crud_automoviles.service.impl;

import com.jerorodriguez.crud_automoviles.dto.AutomovilDTO;
import com.jerorodriguez.crud_automoviles.entity.Automovil;
import com.jerorodriguez.crud_automoviles.exception.AutomovilAlreadyExistsException;
import com.jerorodriguez.crud_automoviles.exception.AutomovilNotFoundException;
import com.jerorodriguez.crud_automoviles.exception.InvalidDataException;
import com.jerorodriguez.crud_automoviles.repository.AutomovilRepository;
import com.jerorodriguez.crud_automoviles.service.AutomovilService;
import com.jerorodriguez.crud_automoviles.util.AutomovilMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación del servicio para operaciones CRUD de Automovil.
 * Contiene la lógica de negocio y utiliza logging profesional con SLF4J.
 */
@Service
@Transactional
public class AutomovilServiceImpl implements AutomovilService {

    private static final Logger logger = LoggerFactory.getLogger(AutomovilServiceImpl.class);

    private final AutomovilRepository automovilRepository;

    @Autowired
    public AutomovilServiceImpl(AutomovilRepository automovilRepository) {
        this.automovilRepository = automovilRepository;
    }

    @Override
    public AutomovilDTO registrarAutomovil(AutomovilDTO automovilDTO) {
        logger.info("Iniciando registro de automóvil con placa: {}", automovilDTO.getPlaca());

        validarDatosAutomovil(automovilDTO);

        if (automovilRepository.existsByPlaca(automovilDTO.getPlaca())) {
            logger.warn("Intento de registro de automóvil con placa duplicada: {}", automovilDTO.getPlaca());
            throw new AutomovilAlreadyExistsException(
                    "Ya existe un automóvil registrado con la placa: " + automovilDTO.getPlaca()
            );
        }

        Automovil automovil = AutomovilMapper.toEntity(automovilDTO);
        Automovil automovilGuardado = automovilRepository.save(automovil);

        logger.info("Automóvil registrado exitosamente con ID: {} y placa: {}", 
                    automovilGuardado.getId(), automovilGuardado.getPlaca());

        return AutomovilMapper.toDTO(automovilGuardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AutomovilDTO> listarAutomoviles() {
        logger.info("Listando todos los automóviles registrados");

        List<Automovil> automoviles = automovilRepository.findAll();
        List<AutomovilDTO> automovilesDTO = automoviles.stream()
                .map(AutomovilMapper::toDTO)
                .collect(Collectors.toList());

        logger.info("Se encontraron {} automóviles en el sistema", automovilesDTO.size());

        return automovilesDTO;
    }

    @Override
    @Transactional(readOnly = true)
    public AutomovilDTO buscarPorId(Long id) {
        logger.info("Buscando automóvil con ID: {}", id);

        if (id == null || id <= 0) {
            logger.warn("ID inválido proporcionado: {}", id);
            throw new InvalidDataException("El ID debe ser un número positivo");
        }

        Automovil automovil = automovilRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("No se encontró automóvil con ID: {}", id);
                    return new AutomovilNotFoundException("No se encontró un automóvil con ID: " + id);
                });

        logger.info("Automóvil encontrado con ID: {} y placa: {}", id, automovil.getPlaca());

        return AutomovilMapper.toDTO(automovil);
    }

    @Override
    @Transactional(readOnly = true)
    public AutomovilDTO buscarPorPlaca(String placa) {
        logger.info("Buscando automóvil con placa: {}", placa);

        if (placa == null || placa.trim().isEmpty()) {
            logger.warn("Placa inválida proporcionada: {}", placa);
            throw new InvalidDataException("La placa no puede estar vacía");
        }

        Automovil automovil = automovilRepository.findByPlaca(placa.trim())
                .orElseThrow(() -> {
                    logger.warn("No se encontró automóvil con placa: {}", placa);
                    return new AutomovilNotFoundException("No se encontró un automóvil con placa: " + placa);
                });

        logger.info("Automóvil encontrado con placa: {} e ID: {}", placa, automovil.getId());

        return AutomovilMapper.toDTO(automovil);
    }

    @Override
    public AutomovilDTO actualizarAutomovil(Long id, AutomovilDTO automovilDTO) {
        logger.info("Iniciando actualización de automóvil con ID: {}", id);

        if (id == null || id <= 0) {
            logger.warn("ID inválido proporcionado: {}", id);
            throw new InvalidDataException("El ID debe ser un número positivo");
        }

        Automovil automovilExistente = automovilRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("No se encontró automóvil con ID: {} para actualizar", id);
                    return new AutomovilNotFoundException("No se encontró un automóvil con ID: " + id);
                });

        validarDatosAutomovil(automovilDTO);

        // Verificar si la nueva placa ya existe en otro automóvil
        if (!automovilExistente.getPlaca().equals(automovilDTO.getPlaca()) &&
            automovilRepository.existsByPlaca(automovilDTO.getPlaca())) {
            logger.warn("Intento de actualizar automóvil ID: {} con placa duplicada: {}", 
                       id, automovilDTO.getPlaca());
            throw new AutomovilAlreadyExistsException(
                    "Ya existe otro automóvil registrado con la placa: " + automovilDTO.getPlaca()
            );
        }

        AutomovilMapper.updateEntityFromDTO(automovilExistente, automovilDTO);
        Automovil automovilActualizado = automovilRepository.save(automovilExistente);

        logger.info("Automóvil actualizado exitosamente con ID: {} y placa: {}", 
                   automovilActualizado.getId(), automovilActualizado.getPlaca());

        return AutomovilMapper.toDTO(automovilActualizado);
    }

    @Override
    public void eliminarAutomovil(Long id) {
        logger.info("Iniciando eliminación de automóvil con ID: {}", id);

        if (id == null || id <= 0) {
            logger.warn("ID inválido proporcionado: {}", id);
            throw new InvalidDataException("El ID debe ser un número positivo");
        }

        Automovil automovil = automovilRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("No se encontró automóvil con ID: {} para eliminar", id);
                    return new AutomovilNotFoundException("No se encontró un automóvil con ID: " + id);
                });

        automovilRepository.delete(automovil);

        logger.info("Automóvil eliminado exitosamente con ID: {} y placa: {}", 
                   id, automovil.getPlaca());
    }

    /**
     * Valida los datos del automóvil antes de persistir.
     *
     * @param automovilDTO DTO a validar
     * @throws InvalidDataException si los datos son inválidos
     */
    private void validarDatosAutomovil(AutomovilDTO automovilDTO) {
        if (automovilDTO == null) {
            logger.error("Intento de operación con DTO nulo");
            throw new InvalidDataException("Los datos del automóvil no pueden ser nulos");
        }

        if (automovilDTO.getMarca() == null || automovilDTO.getMarca().trim().isEmpty()) {
            logger.warn("Validación fallida: marca vacía o nula");
            throw new InvalidDataException("La marca del automóvil es obligatoria");
        }

        if (automovilDTO.getModelo() == null || automovilDTO.getModelo().trim().isEmpty()) {
            logger.warn("Validación fallida: modelo vacío o nulo");
            throw new InvalidDataException("El modelo del automóvil es obligatorio");
        }

        if (automovilDTO.getPlaca() == null || automovilDTO.getPlaca().trim().isEmpty()) {
            logger.warn("Validación fallida: placa vacía o nula");
            throw new InvalidDataException("La placa del automóvil es obligatoria");
        }

        if (automovilDTO.getAño() == null || automovilDTO.getAño() < 1900 || automovilDTO.getAño() > 2100) {
            logger.warn("Validación fallida: año inválido: {}", automovilDTO.getAño());
            throw new InvalidDataException("El año debe estar entre 1900 y 2100");
        }

        if (automovilDTO.getColor() == null || automovilDTO.getColor().trim().isEmpty()) {
            logger.warn("Validación fallida: color vacío o nulo");
            throw new InvalidDataException("El color del automóvil es obligatorio");
        }

        logger.debug("Validación de datos exitosa para automóvil con placa: {}", automovilDTO.getPlaca());
    }
}

