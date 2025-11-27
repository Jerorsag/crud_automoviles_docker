package com.jerorodriguez.crud_automoviles.console;

import com.jerorodriguez.crud_automoviles.dto.AutomovilDTO;
import com.jerorodriguez.crud_automoviles.exception.AutomovilAlreadyExistsException;
import com.jerorodriguez.crud_automoviles.exception.AutomovilNotFoundException;
import com.jerorodriguez.crud_automoviles.exception.InvalidDataException;
import com.jerorodriguez.crud_automoviles.service.AutomovilService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

/**
 * Clase principal para la interacción por consola con el usuario.
 * Implementa CommandLineRunner para ejecutarse al iniciar la aplicación.
 */
@Component
public class ConsoleApplication implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(ConsoleApplication.class);

    private final AutomovilService automovilService;
    private final Scanner scanner;

    @Autowired
    public ConsoleApplication(AutomovilService automovilService) {
        this.automovilService = automovilService;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public void run(String... args) {
        logger.info("=== Sistema CRUD de Automóviles iniciado ===");
        mostrarMenu();
        procesarOpciones();
    }

    /**
     * Muestra el menú principal de opciones.
     */
    private void mostrarMenu() {
        logger.info("\n=== MENÚ PRINCIPAL ===");
        logger.info("1. Registrar automóvil");
        logger.info("2. Listar todos los automóviles");
        logger.info("3. Buscar automóvil por ID");
        logger.info("4. Buscar automóvil por placa");
        logger.info("5. Actualizar automóvil");
        logger.info("6. Eliminar automóvil");
        logger.info("0. Salir");
        logger.info("=====================\n");
    }

    /**
     * Procesa las opciones del menú en un bucle hasta que el usuario elija salir.
     */
    private void procesarOpciones() {
        boolean continuar = true;

        while (continuar) {
            logger.info("Seleccione una opción: ");
            String opcion = scanner.nextLine().trim();

            try {
                switch (opcion) {
                    case "1":
                        registrarAutomovil();
                        break;
                    case "2":
                        listarAutomoviles();
                        break;
                    case "3":
                        buscarPorId();
                        break;
                    case "4":
                        buscarPorPlaca();
                        break;
                    case "5":
                        actualizarAutomovil();
                        break;
                    case "6":
                        eliminarAutomovil();
                        break;
                    case "0":
                        continuar = false;
                        logger.info("Saliendo del sistema...");
                        break;
                    default:
                        logger.warn("Opción inválida. Por favor, seleccione una opción válida.");
                }
            } catch (AutomovilNotFoundException e) {
                logger.error("Error: {}", e.getMessage());
            } catch (AutomovilAlreadyExistsException e) {
                logger.error("Error: {}", e.getMessage());
            } catch (InvalidDataException e) {
                logger.error("Error de validación: {}", e.getMessage());
            } catch (Exception e) {
                logger.error("Error inesperado: {}", e.getMessage(), e);
            }

            if (continuar) {
                logger.info("\nPresione Enter para continuar...");
                scanner.nextLine();
                mostrarMenu();
            }
        }

        scanner.close();
        logger.info("=== Sistema finalizado ===");
    }

    /**
     * Registra un nuevo automóvil solicitando los datos al usuario.
     */
    private void registrarAutomovil() {
        logger.info("\n=== REGISTRAR AUTOMÓVIL ===");
        
        logger.info("Ingrese la marca: ");
        String marca = scanner.nextLine().trim();

        logger.info("Ingrese el modelo: ");
        String modelo = scanner.nextLine().trim();

        logger.info("Ingrese la placa: ");
        String placa = scanner.nextLine().trim();

        logger.info("Ingrese el año: ");
        String añoStr = scanner.nextLine().trim();
        Integer año = Integer.parseInt(añoStr);

        logger.info("Ingrese el color: ");
        String color = scanner.nextLine().trim();

        AutomovilDTO automovilDTO = new AutomovilDTO(marca, modelo, placa, año, color);
        AutomovilDTO automovilRegistrado = automovilService.registrarAutomovil(automovilDTO);

        logger.info("✓ Automóvil registrado exitosamente:");
        mostrarAutomovil(automovilRegistrado);
    }

    /**
     * Lista todos los automóviles registrados.
     */
    private void listarAutomoviles() {
        logger.info("\n=== LISTAR AUTOMÓVILES ===");
        
        List<AutomovilDTO> automoviles = automovilService.listarAutomoviles();

        if (automoviles.isEmpty()) {
            logger.info("No hay automóviles registrados en el sistema.");
        } else {
            logger.info("Total de automóviles: {}", automoviles.size());
            logger.info("----------------------------------------");
            for (AutomovilDTO automovil : automoviles) {
                mostrarAutomovil(automovil);
                logger.info("----------------------------------------");
            }
        }
    }

    /**
     * Busca un automóvil por su ID.
     */
    private void buscarPorId() {
        logger.info("\n=== BUSCAR AUTOMÓVIL POR ID ===");
        
        logger.info("Ingrese el ID del automóvil: ");
        String idStr = scanner.nextLine().trim();
        Long id = Long.parseLong(idStr);

        AutomovilDTO automovil = automovilService.buscarPorId(id);
        logger.info("✓ Automóvil encontrado:");
        mostrarAutomovil(automovil);
    }

    /**
     * Busca un automóvil por su placa.
     */
    private void buscarPorPlaca() {
        logger.info("\n=== BUSCAR AUTOMÓVIL POR PLACA ===");
        
        logger.info("Ingrese la placa del automóvil: ");
        String placa = scanner.nextLine().trim();

        AutomovilDTO automovil = automovilService.buscarPorPlaca(placa);
        logger.info("✓ Automóvil encontrado:");
        mostrarAutomovil(automovil);
    }

    /**
     * Actualiza un automóvil existente.
     */
    private void actualizarAutomovil() {
        logger.info("\n=== ACTUALIZAR AUTOMÓVIL ===");
        
        logger.info("Ingrese el ID del automóvil a actualizar: ");
        String idStr = scanner.nextLine().trim();
        Long id = Long.parseLong(idStr);

        // Primero buscar el automóvil para mostrar sus datos actuales
        AutomovilDTO automovilExistente = automovilService.buscarPorId(id);
        logger.info("Datos actuales del automóvil:");
        mostrarAutomovil(automovilExistente);

        logger.info("\nIngrese los nuevos datos (presione Enter para mantener el valor actual):");

        logger.info("Nueva marca (actual: {}): ", automovilExistente.getMarca());
        String marca = scanner.nextLine().trim();
        if (marca.isEmpty()) {
            marca = automovilExistente.getMarca();
        }

        logger.info("Nuevo modelo (actual: {}): ", automovilExistente.getModelo());
        String modelo = scanner.nextLine().trim();
        if (modelo.isEmpty()) {
            modelo = automovilExistente.getModelo();
        }

        logger.info("Nueva placa (actual: {}): ", automovilExistente.getPlaca());
        String placa = scanner.nextLine().trim();
        if (placa.isEmpty()) {
            placa = automovilExistente.getPlaca();
        }

        logger.info("Nuevo año (actual: {}): ", automovilExistente.getAño());
        String añoStr = scanner.nextLine().trim();
        Integer año = añoStr.isEmpty() ? automovilExistente.getAño() : Integer.parseInt(añoStr);

        logger.info("Nuevo color (actual: {}): ", automovilExistente.getColor());
        String color = scanner.nextLine().trim();
        if (color.isEmpty()) {
            color = automovilExistente.getColor();
        }

        AutomovilDTO automovilDTO = new AutomovilDTO(marca, modelo, placa, año, color);
        AutomovilDTO automovilActualizado = automovilService.actualizarAutomovil(id, automovilDTO);

        logger.info("✓ Automóvil actualizado exitosamente:");
        mostrarAutomovil(automovilActualizado);
    }

    /**
     * Elimina un automóvil del sistema.
     */
    private void eliminarAutomovil() {
        logger.info("\n=== ELIMINAR AUTOMÓVIL ===");
        
        logger.info("Ingrese el ID del automóvil a eliminar: ");
        String idStr = scanner.nextLine().trim();
        Long id = Long.parseLong(idStr);

        // Mostrar el automóvil antes de eliminar
        AutomovilDTO automovil = automovilService.buscarPorId(id);
        logger.info("Automóvil a eliminar:");
        mostrarAutomovil(automovil);

        logger.info("¿Está seguro de que desea eliminar este automóvil? (s/n): ");
        String confirmacion = scanner.nextLine().trim().toLowerCase();

        if ("s".equals(confirmacion) || "si".equals(confirmacion) || "sí".equals(confirmacion)) {
            automovilService.eliminarAutomovil(id);
            logger.info("✓ Automóvil eliminado exitosamente.");
        } else {
            logger.info("Operación cancelada.");
        }
    }

    /**
     * Muestra los datos de un automóvil de forma formateada.
     *
     * @param automovil DTO del automóvil a mostrar
     */
    private void mostrarAutomovil(AutomovilDTO automovil) {
        logger.info("ID: {}", automovil.getId());
        logger.info("Marca: {}", automovil.getMarca());
        logger.info("Modelo: {}", automovil.getModelo());
        logger.info("Placa: {}", automovil.getPlaca());
        logger.info("Año: {}", automovil.getAño());
        logger.info("Color: {}", automovil.getColor());
    }
}

