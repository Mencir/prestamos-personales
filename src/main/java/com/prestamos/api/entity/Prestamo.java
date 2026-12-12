
package com.prestamos.api.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "prestamos", schema = "public")
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal monto;

    @Column(name = "tasa_interes", nullable = false, precision = 7, scale = 4)
    private BigDecimal tasaInteres;

    @Column(name = "frecuencia_pago", nullable = false)
    private String frecuenciaPago;

    @Column(name = "numero_cuotas", nullable = false)
    private Long numeroCuotas;

    @Column(name = "metodo_amortizacion", nullable = false)
    private String metodoAmortizacion;

    @Column(name = "fecha_desembolso", nullable = false)
    private LocalDate fechaDesembolso;

    @Column(name = "fecha_primer_pago", nullable = false)
    private LocalDate fechaPrimerPago;

    @Column(nullable = false)
    private String estado;

    @Column(name = "fecha_registro", insertable = false, updatable = false)
    private OffsetDateTime fechaRegistro;

    @Column(name = "intervalo_dias")
    private Integer intervaloDias;

    public Prestamo() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }

    public BigDecimal getTasaInteres() { return tasaInteres; }
    public void setTasaInteres(BigDecimal tasaInteres) { this.tasaInteres = tasaInteres; }

    public String getFrecuenciaPago() { return frecuenciaPago; }
    public void setFrecuenciaPago(String frecuenciaPago) { this.frecuenciaPago = frecuenciaPago; }

    public Long getNumeroCuotas() { return numeroCuotas; }
    public void setNumeroCuotas(Long numeroCuotas) { this.numeroCuotas = numeroCuotas; }

    public String getMetodoAmortizacion() { return metodoAmortizacion; }
    public void setMetodoAmortizacion(String metodoAmortizacion) { this.metodoAmortizacion = metodoAmortizacion; }

    public LocalDate getFechaDesembolso() { return fechaDesembolso; }
    public void setFechaDesembolso(LocalDate fechaDesembolso) { this.fechaDesembolso = fechaDesembolso; }

    public LocalDate getFechaPrimerPago() { return fechaPrimerPago; }
    public void setFechaPrimerPago(LocalDate fechaPrimerPago) { this.fechaPrimerPago = fechaPrimerPago; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public OffsetDateTime getFechaRegistro() { return fechaRegistro; }

    public Integer getIntervaloDias() { return intervaloDias; }
    public void setIntervaloDias(Integer intervaloDias) { this.intervaloDias = intervaloDias; }
}
