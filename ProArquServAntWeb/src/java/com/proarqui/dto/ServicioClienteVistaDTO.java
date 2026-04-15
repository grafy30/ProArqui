package com.proarqui.dto;

import com.proarqui.enums.EstadoServicioCliente;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * @author Wilson
 */
public class ServicioClienteVistaDTO {

    private Integer idServicioCliente;
    private Integer idCliente;
    private Integer idServicio;
    private Integer idPersonalAsignado;
    private String nombreCliente;
    private String nombreServicio;
    private String nombrePersonal;
    private Date fechaInicio;
    private Date fechaFin;
    private EstadoServicioCliente estado;
    private BigDecimal precioFinal;
    private String detalles;
    private Timestamp fechaContratacion;
    private Boolean tienePago;
    private String estadoPago;

    public ServicioClienteVistaDTO() {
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

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getNombreServicio() {
        return nombreServicio;
    }

    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    public String getNombrePersonal() {
        return nombrePersonal;
    }

    public void setNombrePersonal(String nombrePersonal) {
        this.nombrePersonal = nombrePersonal;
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

    public Timestamp getFechaContratacion() {
        return fechaContratacion;
    }

    public void setFechaContratacion(Timestamp fechaContratacion) {
        this.fechaContratacion = fechaContratacion;
    }

    public Boolean getTienePago() {
        return tienePago;
    }

    public void setTienePago(Boolean tienePago) {
        this.tienePago = tienePago;
    }

    public String getEstadoPago() {
        return estadoPago;
    }

    public void setEstadoPago(String estadoPago) {
        this.estadoPago = estadoPago;
    }
    
}
