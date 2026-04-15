package com.proarqui.entity;
import com.proarqui.enums.EstadoServicioCliente;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
/**
 * @author Wilson
 */
public class ServicioCliente {

    private Integer idServicioCliente;
    private Integer idCliente;
    private Integer idServicio;
    private Integer idPersonalAsignado;
    private Integer idVenta;
    private Integer idCotizacion;
    private Timestamp fechaContratacion;
    private Date fechaInicio;
    private Date fechaFin;
    private EstadoServicioCliente estado;
    private BigDecimal precioFinal;
    private String detalles;
    private Integer calificacion;
    private String comentarios;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public ServicioCliente() {
    }

    public ServicioCliente(Integer idServicioCliente, Integer idCliente, Integer idServicio,
                           Integer idPersonalAsignado, Integer idVenta, Timestamp fechaContratacion,
                           Date fechaInicio, Date fechaFin, EstadoServicioCliente estado,
                           BigDecimal precioFinal, String detalles, Integer calificacion,
                           String comentarios, Timestamp createdAt, Timestamp updatedAt) {
        this.idServicioCliente = idServicioCliente;
        this.idCliente = idCliente;
        this.idServicio = idServicio;
        this.idPersonalAsignado = idPersonalAsignado;
        this.idVenta = idVenta;
        this.fechaContratacion = fechaContratacion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
        this.precioFinal = precioFinal;
        this.detalles = detalles;
        this.calificacion = calificacion;
        this.comentarios = comentarios;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Integer getIdServicioCliente() {
        return idServicioCliente;
    }

    public void setIdServicioCliente(Integer idServicioCliente) {
        this.idServicioCliente = idServicioCliente;
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public Integer getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(Integer idServicio) {
        this.idServicio = idServicio;
    }

    public Integer getIdPersonalAsignado() {
        return idPersonalAsignado;
    }

    public void setIdPersonalAsignado(Integer idPersonalAsignado) {
        this.idPersonalAsignado = idPersonalAsignado;
    }

    public Integer getIdCotizacion() {
        return idCotizacion;
    }

    public void setIdCotizacion(Integer idCotizacion) {
        this.idCotizacion = idCotizacion;
    }
    
    public Integer getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(Integer idVenta) {
        this.idVenta = idVenta;
    }

    public Timestamp getFechaContratacion() {
        return fechaContratacion;
    }

    public void setFechaContratacion(Timestamp fechaContratacion) {
        this.fechaContratacion = fechaContratacion;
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

    public EstadoServicioCliente getEstado() {
        return estado;
    }

    public void setEstado(EstadoServicioCliente estado) {
        this.estado = estado;
    }

    public BigDecimal getPrecioFinal() {
        return precioFinal;
    }

    public void setPrecioFinal(BigDecimal precioFinal) {
        this.precioFinal = precioFinal;
    }

    public String getDetalles() {
        return detalles;
    }

    public void setDetalles(String detalles) {
        this.detalles = detalles;
    }

    public Integer getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(Integer calificacion) {
        this.calificacion = calificacion;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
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