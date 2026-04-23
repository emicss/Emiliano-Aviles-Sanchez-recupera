package com.example.demo.dto;

public record JugadorResponseDTO (
    Long id, String nombre, Double saldo, Boolean activo;)
{
}
