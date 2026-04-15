package com.proarqui.entity;
import com.proarqui.enums.EstadoVentaContrato;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
/**
 * @author Wilson
 */
public class VentaContrato {

    private Integer idVenta;
    private Integer idCliente;
    private String nombre;
    private String descripcion;
    private String ubicacion;
    private Date fechaInicio;
    private Date fechaFin;
    private EstadoVentaContrato estado;
    private BigDecimal presupuesto;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public VentaContrato() {
    }

    public VentaContrato(Integer idVenta, Integer idCliente, String nombre, String descripcion,
                         String ubicacion, Date fechaInicio, Date fechaFin,
                         EstadoVentaContrato estado, BigDecimal presupuesto,
                         Timestamp createdAt, Timestamp updatedAt) {
        this.idVenta = idVenta;
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.ubicacion = ubicacion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
        this.presupuesto = presupuesto;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Integer getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(Integer idVenta) {
        this.idVenta = idVenta;
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public EstadoVentaContrato getEstado() {
        return estado;
    }

    public void setEstado(EstadoVentaContrato estado) {
        this.estado = estado;
    }

    public BigDecimal getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(BigDecimal presupuesto) {
        this.presupuesto = presupuesto;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }
}