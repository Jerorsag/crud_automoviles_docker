package com.jerorodriguez.crud_automoviles.repository;

import com.jerorodriguez.crud_automoviles.entity.Automovil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio para operaciones de persistencia de Automovil.
 * Extiende JpaRepository para obtener métodos CRUD básicos.
 */
@Repository
public interface AutomovilRepository extends JpaRepository<Automovil, Long> {

    /**
     * Busca un automóvil por su placa.
     *
     * @param placa La placa del automóvil
     * @return Optional con el automóvil si existe
     */
    Optional<Automovil> findByPlaca(String placa);

    /**
     * Verifica si existe un automóvil con la placa especificada.
     *
     * @param placa La placa del automóvil
     * @return true si existe, false en caso contrario
     */
    boolean existsByPlaca(String placa);
}

