
package com.prestamos.api.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "renovaciones", schema = "public")
public class Renovacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prestamo_id", nullable = false)
    private Prestamo prestamo;

    @Column(name = "numero_renovacion", nullable = false)
    private Integer numeroRenovacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cuota_anterior_id", nullable = false)
    private Cuota cuotaAnterior;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cuota_nueva_id", nullable = false)
    private Cuota cuotaNueva;

    @Column(name = "fecha_renovacion", nullable = false,
            insertable = false, updatable = false)
    private OffsetDateTime fechaRenovacion;

    @Column(name = "fecha_vencimiento_anterior", nullable = false)
    private LocalDate fechaVencimientoAnterior;

    @Column(name = "fecha_nuevo_vencimiento", nullable = false)
    private LocalDate fechaNuevoVencimiento;

    @Column(name = "capital_pendiente", nullable = false,
            precision = 12, scale = 2)
    private BigDecimal capitalPendiente;

    @Column(name = "tasa_interes_anterior", nullable = false)
    private BigDecimal tasaInteresAnterior;

    @Column(name = "tasa_interes_aplicada", nullable = false)
    private BigDecimal tasaInteresAplicada;

    @Column(name = "interes_generado", nullable = false,
            precision = 12, scale = 2)
    private BigDecimal interesGenerado;

    @Column(name = "modalidad_mora", nullable = false)
    private String modalidadMora;

    @Column(name = "tasa_mora_diaria", nullable = false)
    private BigDecimal tasaMoraDiaria;

    @Column(name = "mora_trasladada", nullable = false,
            precision = 12, scale = 2)
    private BigDecimal moraTrasladada = BigDecimal.ZERO;

    @Column(name = "aceptacion_cambio_tasa")
    private Boolean aceptacionCambioTasa;

    @Column(name = "fecha_aceptacion_cambio_tasa")
    private OffsetDateTime fechaAceptacionCambioTasa;

    @Column(name = "medio_aceptacion_cambio_tasa")
    private String medioAceptacionCambioTasa;

    @Column(name = "referencia_aceptacion_cambio_tasa")
    private String referenciaAceptacionCambioTasa;

    @Column(name = "fecha_registro", nullable = false,
            insertable = false, updatable = false)
    private OffsetDateTime fechaRegistro;

    public Renovacion() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Prestamo getPrestamo() {
        return prestamo;
    }

    public void setPrestamo(Prestamo prestamo) {
        this.prestamo = prestamo;
    }

    public Integer getNumeroRenovacion() {
        return numeroRenovacion;
    }

    public void setNumeroRenovacion(Integer numeroRenovacion) {
        this.numeroRenovacion = numeroRenovacion;
    }

    public Cuota getCuotaAnterior() {
        return cuotaAnterior;
    }

    public void setCuotaAnterior(Cuota cuotaAnterior) {
        this.cuotaAnterior = cuotaAnterior;
    }

    public Cuota getCuotaNueva() {
        return cuotaNueva;
    }

    public void setCuotaNueva(Cuota cuotaNueva) {
        this.cuotaNueva = cuotaNueva;
    }

    public OffsetDateTime getFechaRenovacion() {
        return fechaRenovacion;
    }

    public LocalDate getFechaVencimientoAnterior() {
        return fechaVencimientoAnterior;
    }

    public void setFechaVencimientoAnterior(LocalDate fechaVencimientoAnterior) {
        this.fechaVencimientoAnterior = fechaVencimientoAnterior;
    }

    public LocalDate getFechaNuevoVencimiento() {
        return fechaNuevoVencimiento;
    }

    public void setFechaNuevoVencimiento(LocalDate fechaNuevoVencimiento) {
        this.fechaNuevoVencimiento = fechaNuevoVencimiento;
    }

    public BigDecimal getCapitalPendiente() {
        return capitalPendiente;
    }

    public void setCapitalPendiente(BigDecimal capitalPendiente) {
        this.capitalPendiente = capitalPendiente;
    }

    public BigDecimal getTasaInteresAnterior() {
        return tasaInteresAnterior;
    }

    public void setTasaInteresAnterior(BigDecimal tasaInteresAnterior) {
        this.tasaInteresAnterior = tasaInteresAnterior;
    }

    public BigDecimal getTasaInteresAplicada() {
        return tasaInteresAplicada;
    }

    public void setTasaInteresAplicada(BigDecimal tasaInteresAplicada) {
        this.tasaInteresAplicada = tasaInteresAplicada;
    }

    public BigDecimal getInteresGenerado() {
        return interesGenerado;
    }

    public void setInteresGenerado(BigDecimal interesGenerado) {
        this.interesGenerado = interesGenerado;
    }

    public String getModalidadMora() {
        return modalidadMora;
    }

    public void setModalidadMora(String modalidadMora) {
        this.modalidadMora = modalidadMora;
    }

    public BigDecimal getTasaMoraDiaria() {
        return tasaMoraDiaria;
    }

    public void setTasaMoraDiaria(BigDecimal tasaMoraDiaria) {
        this.tasaMoraDiaria = tasaMoraDiaria;
    }

    public BigDecimal getMoraTrasladada() {
        return moraTrasladada;
    }

    public void setMoraTrasladada(BigDecimal moraTrasladada) {
        this.moraTrasladada = moraTrasladada;
    }

    public Boolean getAceptacionCambioTasa() {
        return aceptacionCambioTasa;
    }

    public void setAceptacionCambioTasa(Boolean aceptacionCambioTasa) {
        this.aceptacionCambioTasa = aceptacionCambioTasa;
    }

    public OffsetDateTime getFechaAceptacionCambioTasa() {
        return fechaAceptacionCambioTasa;
    }

    public void setFechaAceptacionCambioTasa(OffsetDateTime fechaAceptacionCambioTasa) {
        this.fechaAceptacionCambioTasa = fechaAceptacionCambioTasa;
    }

    public String getMedioAceptacionCambioTasa() {
        return medioAceptacionCambioTasa;
    }

    public void setMedioAceptacionCambioTasa(String medioAceptacionCambioTasa) {
        this.medioAceptacionCambioTasa = medioAceptacionCambioTasa;
    }

    public String getReferenciaAceptacionCambioTasa() {
        return referenciaAceptacionCambioTasa;
    }

    public void setReferenciaAceptacionCambioTasa(String referenciaAceptacionCambioTasa) {
        this.referenciaAceptacionCambioTasa = referenciaAceptacionCambioTasa;
    }

    public OffsetDateTime getFechaRegistro() {
        return fechaRegistro;
    }
}
