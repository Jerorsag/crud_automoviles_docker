package com.jerorodriguez.crud_automoviles.dto;

/**
 * DTO (Data Transfer Object) para transferir datos de Automovil entre capas.
 * Evita exponer directamente la entidad en las capas superiores.
 */
public class AutomovilDTO {

    private Long id;
    private String marca;
    private String modelo;
    private String placa;
    private Integer año;
    private String color;

    // Constructores
    public AutomovilDTO() {
    }

    public AutomovilDTO(String marca, String modelo, String placa, Integer año, String color) {
        this.marca = marca;
        this.modelo = modelo;
        this.placa = placa;
        this.año = año;
        this.color = color;
    }

    public AutomovilDTO(Long id, String marca, String modelo, String placa, Integer año, String color) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.placa = placa;
        this.año = año;
        this.color = color;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public Integer getAño() {
        return año;
    }

    public void setAño(Integer año) {
        this.año = año;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "AutomovilDTO{" +
                "id=" + id +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", placa='" + placa + '\'' +
                ", año=" + año +
                ", color='" + color + '\'' +
                '}';
    }
}

