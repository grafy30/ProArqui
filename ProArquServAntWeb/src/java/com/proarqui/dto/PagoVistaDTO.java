package com.proarqui.dto;

import com.proarqui.enums.EstadoPago;
import com.proarqui.enums.MetodoPago;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * @author Wilson
 */
public class PagoVistaDTO {

    private Integer idPago;
    private Integer idServicioCliente;
    private String nombreCliente;
    private String nombreServicio;
    private BigDecimal monto;
    private Timestamp fechaPago;
    private MetodoPago metodo;
    private EstadoPago estado;
    private String comprobanteUrl;
    private String observaciones;

    public PagoVistaDTO() {
    }

    public Integer getIdPago() {
        return idPago;
    }

    public void setIdPago(Integer idPago) {
        this.idPago = idPago;
    }

    public Integer getIdServicioCliente() {
        return idServicioCliente;
    }

    public void setIdServicioCliente(Integer idServicioCliente) {
        this.idServicioCliente = idServicioCliente;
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

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public Timestamp getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(Timestamp fechaPago) {
        this.fechaPago = fechaPago;
    }

    public MetodoPago getMetodo() {
        return metodo;
    }

    public void setMetodo(MetodoPago metodo) {
        this.metodo = metodo;
    }

    public EstadoPago getEstado() {
        return estado;
    }

    public void setEstado(EstadoPago estado) {
        this.estado = estado;
    }

    public String getComprobanteUrl() {
        return comprobanteUrl;
    }

    public void setComprobanteUrl(String comprobanteUrl) {
        this.comprobanteUrl = comprobanteUrl;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
