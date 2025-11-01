/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Diego.web.dto;

/**
 *
 * @author diego
 */

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class ProductoRequest {
    @NotBlank
    private String nombre;

    @PositiveOrZero
    private BigDecimal precio;

    @PositiveOrZero
    private Integer stock;

    private Boolean activo = true;

    // getters/setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
}