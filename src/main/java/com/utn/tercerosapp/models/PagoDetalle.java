package com.utn.tercerosapp.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@Entity
@Table(name = "pagos_detalle")
public class PagoDetalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pagosdetalle")
    private Integer idPagoDetalle;

    @Column(name = "instrumentnumber", nullable = false, length = 15)
    private String instrumentNumber;

    @Column(name = "instrumentdate", nullable = false)
    private LocalDate instrumentDate;

    @Column(name = "banco", length = 100)
    private String banco;

    @Column(name = "pagorealizado")
    private Boolean pagoRealizado = false;

    @ManyToOne
    @JoinColumn(name = "id_pagos", nullable = false)
    private Pago pago;
}