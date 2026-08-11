package com.utn.tercerosapp.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "facturas_items")
public class FacturaItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_items")
    private Integer idItems;

    @Column(name = "monto", nullable = false)
    private Double monto;

    @Column(name = "cantidad", nullable = false)
    private Double cantidad;

    @Column(name = "detalle", length = 300)
    private String detalle;

    @ManyToOne
    @JoinColumn(name = "id_factura", nullable = false)
    private Factura factura;
}