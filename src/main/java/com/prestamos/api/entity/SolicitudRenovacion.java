
package com.prestamos.api.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "solicitudes_renovacion", schema = "public")
public class SolicitudRenovacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prestamo_id", nullable = false)
    private Prestamo prestamo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cuota_anterior_id", nullable = false)
    private Cuota cuotaAnterior;

    @Column(name = "fecha_solicitud", nullable = false,
            insertable = false, updatable = false)
    private OffsetDateTime fechaSolicitud;

    @Column(name = "fecha_vencimiento_anterior", nullable = false)
    private LocalDate fechaVencimientoAnterior;

    @Column(name = "fecha_nuevo_vencimiento", nullable = false)
    private LocalDate fechaNuevoVencimiento;

    @Column(name = "capital_pendiente", nullable = false)
    private BigDecimal capitalPendiente;

    @Column(name = "interes_pendiente", nullable = false)
    private BigDecimal interesPendiente;

    @Column(name = "mora_pendiente", nullable = false)
    private BigDecimal moraPendiente;

    @Column(name = "tasa_interes_anterior", nullable = false)
    private BigDecimal tasaInteresAnterior;

    @Column(name = "tasa_interes_propuesta", nullable = false)
    private BigDecimal tasaInteresPropuesta;

    @Column(name = "tasa_mora_diaria_propuesta", nullable = false)
    private BigDecimal tasaMoraDiariaPropuesta;

    @Column(name = "modalidad_mora_propuesta", nullable = false)
    private String modalidadMoraPropuesta;

    @Column(name = "aceptacion_cambio_tasa", nullable = false)
    private Boolean aceptacionCambioTasa = false;

    @Column(name = "fecha_aceptacion")
    private OffsetDateTime fechaAceptacion;

    @Column(name = "medio_aceptacion")
    private String medioAceptacion;

    @Column(name = "referencia_aceptacion")
    private String referenciaAceptacion;

    @Column(nullable = false)
    private String estado;

    @Column(name = "fecha_respuesta")
    private OffsetDateTime fechaRespuesta;

    @Column
    private String observaciones;

    @Column(name = "fecha_registro", insertable = false, updatable = false)
    private OffsetDateTime fechaRegistro;

    public SolicitudRenovacion() {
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

    public Cuota getCuotaAnterior() {
        return cuotaAnterior;
    }

    public void setCuotaAnterior(Cuota cuotaAnterior) {
        this.cuotaAnterior = cuotaAnterior;
    }

    public OffsetDateTime getFechaSolicitud() {
        return fechaSolicitud;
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

    public BigDecimal getInteresPendiente() {
        return interesPendiente;
    }

    public void setInteresPendiente(BigDecimal interesPendiente) {
        this.interesPendiente = interesPendiente;
    }

    public BigDecimal getMoraPendiente() {
        return moraPendiente;
    }

    public void setMoraPendiente(BigDecimal moraPendiente) {
        this.moraPendiente = moraPendiente;
    }

    public BigDecimal getTasaInteresAnterior() {
        return tasaInteresAnterior;
    }

    public void setTasaInteresAnterior(BigDecimal tasaInteresAnterior) {
        this.tasaInteresAnterior = tasaInteresAnterior;
    }

    public BigDecimal getTasaInteresPropuesta() {
        return tasaInteresPropuesta;
    }

    public void setTasaInteresPropuesta(BigDecimal tasaInteresPropuesta) {
        this.tasaInteresPropuesta = tasaInteresPropuesta;
    }

    public BigDecimal getTasaMoraDiariaPropuesta() {
        return tasaMoraDiariaPropuesta;
    }

    public void setTasaMoraDiariaPropuesta(BigDecimal tasaMoraDiariaPropuesta) {
        this.tasaMoraDiariaPropuesta = tasaMoraDiariaPropuesta;
    }

    public String getModalidadMoraPropuesta() {
        return modalidadMoraPropuesta;
    }

    public void setModalidadMoraPropuesta(String modalidadMoraPropuesta) {
        this.modalidadMoraPropuesta = modalidadMoraPropuesta;
    }

    public Boolean getAceptacionCambioTasa() {
        return aceptacionCambioTasa;
    }

    public void setAceptacionCambioTasa(Boolean aceptacionCambioTasa) {
        this.aceptacionCambioTasa = aceptacionCambioTasa;
    }

    public OffsetDateTime getFechaAceptacion() {
        return fechaAceptacion;
    }

    public void setFechaAceptacion(OffsetDateTime fechaAceptacion) {
        this.fechaAceptacion = fechaAceptacion;
    }

    public String getMedioAceptacion() {
        return medioAceptacion;
    }

    public void setMedioAceptacion(String medioAceptacion) {
        this.medioAceptacion = medioAceptacion;
    }

    public String getReferenciaAceptacion() {
        return referenciaAceptacion;
    }

    public void setReferenciaAceptacion(String referenciaAceptacion) {
        this.referenciaAceptacion = referenciaAceptacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public OffsetDateTime getFechaRespuesta() {
        return fechaRespuesta;
    }

    public void setFechaRespuesta(OffsetDateTime fechaRespuesta) {
        this.fechaRespuesta = fechaRespuesta;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public OffsetDateTime getFechaRegistro() {
        return fechaRegistro;
    }
}
