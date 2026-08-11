package com.utn.tercerosapp.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "terceros")
public class Tercero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tercero")
    private Integer idTercero;

    @Column(name = "nombre", nullable = false, length = 70)
    private String nombre;

    @Column(name = "cuitl", nullable = false, length = 15)
    private String cuitl;

    @Column(name = "sitiva", nullable = false, length = 50)
    private String sitiva;

    @Column(name = "direccion", nullable = false, length = 70)
    private String direccion;

    @Column(name = "localidad", length = 70)
    private String localidad;

    @Column(name = "provincia", length = 20)
    private String provincia;

    @Column(name = "telefonos", length = 120)
    private String telefonos;

    @Column(name = "saldo_apertura")
    private Double saldoApertura;

    @Column(name = "tipo_saldo", length = 8)
    private String tipoSaldo;
}
