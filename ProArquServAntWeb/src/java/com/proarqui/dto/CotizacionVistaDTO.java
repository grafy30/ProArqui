package com.proarqui.dto;

import com.proarqui.enums.EstadoCotizacion;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * @author Wilson
 */
public class CotizacionVistaDTO {

    private Integer idCotizacion;
    private Integer idCliente;
    private Integer idServicio;
    private String nombreCliente;
    private String nombreServicio;
    private String tituloProyecto;
    private String ubicacion;
    private EstadoCotizacion estadoCotizacion;
    private BigDecimal precioCotizado;
    private String observacionesAdmin;
    private Timestamp fechaSolicitud;

    public CotizacionVistaDTO() {
    }

    public Integer getIdCotizacion() {
        return idCotizacion;
    }

    public void setIdCotizacion(Integer idCotizacion) {
        this.idCotizacion = idCotizacion;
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

    public String getTituloProyecto() {
        return tituloProyecto;
    }

    public void setTituloProyecto(String tituloProyecto) {
        this.tituloProyecto = tituloProyecto;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public EstadoCotizacion getEstadoCotizacion() {
        return estadoCotizacion;
    }

    public void setEstadoCotizacion(EstadoCotizacion estadoCotizacion) {
        this.estadoCotizacion = estadoCotizacion;
    }

    public BigDecimal getPrecioCotizado() {
        return precioCotizado;
    }

    public void setPrecioCotizado(BigDecimal precioCotizado) {
        this.precioCotizado = precioCotizado;
    }

    public String getObservacionesAdmin() {
        return observacionesAdmin;
    }

    public void setObservacionesAdmin(String observacionesAdmin) {
        this.observacionesAdmin = observacionesAdmin;
    }

    public Timestamp getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(Timestamp fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }
}
