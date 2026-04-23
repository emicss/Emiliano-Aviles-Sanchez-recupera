package com.example.demo.dto;

public record PartidaResponseDTO(
        Long id, DateTime fecha, Double saldo, Boolean activo;
) {
}
