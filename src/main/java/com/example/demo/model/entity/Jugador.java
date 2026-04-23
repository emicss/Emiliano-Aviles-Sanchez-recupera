package com.example.demo.model.entity;

import jakarta.persistence.*;

import java.util.List;

@OneToMany(mappedBy = "jugador")
private List Partida;

@Entity
@Table(name = "jugador")
public class Jugador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    private Double saldo;
    private Boolean activo;
}