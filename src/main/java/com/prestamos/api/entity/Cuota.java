
package com.prestamos.api.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "cuotas", schema = "public")
public class Cuota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prestamo_id", nullable = false)
    private Prestamo prestamo;

    @Column(name = "numero_cuota", nullable = false)
    private Integer numeroCuota;

    @Column(name = "fecha_vencimiento", nullable = false)
    private LocalDate fechaVencimiento;

    @Column(name = "capital_programado", nullable = false, precision = 12, scale = 2)
    private BigDecimal capitalProgramado;

    @Column(name = "interes_programado", nullable = false, precision = 12, scale = 2)
    private BigDecimal interesProgramado;

    @Column(name = "mora_acumulada", nullable = false, precision = 12, scale = 2)
    private BigDecimal moraAcumulada;

    @Column(name = "capital_pagado", nullable = false, precision = 12, scale = 2)
    private BigDecimal capitalPagado;

    @Column(name = "interes_pagado", nullable = false, precision = 12, scale = 2)
    private BigDecimal interesPagado;

    @Column(name = "mora_pagada", nullable = false, precision = 12, scale = 2)
    private BigDecimal moraPagada;

    @Column(nullable = false)
    private String estado;

    @Column(name = "fecha_registro", insertable = false, updatable = false)
    private OffsetDateTime fechaRegistro;

    public Cuota() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Prestamo getPrestamo() { return prestamo; }
    public void setPrestamo(Prestamo prestamo) { this.prestamo = prestamo; }

    public Integer getNumeroCuota() { return numeroCuota; }
    public void setNumeroCuota(Integer numeroCuota) { this.numeroCuota = numeroCuota; }

    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public BigDecimal getCapitalProgramado() { return capitalProgramado; }
    public void setCapitalProgramado(BigDecimal capitalProgramado) { this.capitalProgramado = capitalProgramado; }

    public BigDecimal getInteresProgramado() { return interesProgramado; }
    public void setInteresProgramado(BigDecimal interesProgramado) { this.interesProgramado = interesProgramado; }

    public BigDecimal getMoraAcumulada() { return moraAcumulada; }
    public void setMoraAcumulada(BigDecimal moraAcumulada) { this.moraAcumulada = moraAcumulada; }

    public BigDecimal getCapitalPagado() { return capitalPagado; }
    public void setCapitalPagado(BigDecimal capitalPagado) { this.capitalPagado = capitalPagado; }

    public BigDecimal getInteresPagado() { return interesPagado; }
    public void setInteresPagado(BigDecimal interesPagado) { this.interesPagado = interesPagado; }

    public BigDecimal getMoraPagada() { return moraPagada; }
    public void setMoraPagada(BigDecimal moraPagada) { this.moraPagada = moraPagada; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public OffsetDateTime getFechaRegistro() { return fechaRegistro; }
}
