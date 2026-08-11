package com.utn.tercerosapp.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

    @Data
    @NoArgsConstructor
    @Entity
    @Table(name = "facultad")
    public class Facultad {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "id_facultad")
        private Integer idFacultad;

        @Column(name = "nombre", nullable = false, length = 70)
        private String nombre;

        @Column(name = "direccion", nullable = false, length = 100)
        private String direccion;

        @Column(name = "cuit", nullable = false, length = 15)
        private String cuit;

        @Column(name = "sucursal", nullable = false)
        private Short sucursal;

        @Column(name = "telefonos", length = 120)
        private String telefonos;

        @Column(name = "email", length = 70)
        private String email;

        @Column(name = "defecto")
        private Boolean defecto = false;

    }
