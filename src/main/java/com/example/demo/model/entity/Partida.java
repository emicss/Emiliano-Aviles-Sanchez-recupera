package com.example.demo.model.entity;

import jakarta.persistence.*;
import jakarta.persistence.criteria.LocalDateTimeField;
@ManyToOne
@JoinColumn(name="jugador_id")
private Jugador jugador;

@Entity
@Table(name = "partida")
public class Partida {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private LocalDateTimeField fecha;

    private String saldo;
    private Boolean activo;

}
