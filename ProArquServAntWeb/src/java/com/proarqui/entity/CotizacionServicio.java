package com.proarqui.entity;
import com.proarqui.enums.EstadoCotizacion;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
/**
 * @author Wilson
 */
public class CotizacionServicio {

    private Integer idCotizacion;
    private Integer idCliente;
    private Integer idServicio;
    private String tituloProyecto;
    private String ubicacion;
    private BigDecimal presupuestoEstimado;
    private Date fechaInicioDeseada;
    private String descripcionProyecto;
    private BigDecimal areaAproximada;
    private Integer numeroAmbientes;
    private String serviciosAdicionales;
    private String telefonoContacto;
    private String horarioContacto;
    private String comentariosAdicionales;
    private EstadoCotizacion estadoCotizacion;
    private BigDecimal precioCotizado;
    private String observacionesAdmin;
    private Timestamp fechaSolicitud;
    private Timestamp fechaRespuesta;
    private Timestamp fechaActualizacion;

    public CotizacionServicio() {
    }

    public CotizacionServicio(Integer idCotizacion, Integer idCliente, Integer idServicio,
                              String tituloProyecto, String ubicacion, BigDecimal presupuestoEstimado,
                              Date fechaInicioDeseada, String descripcionProyecto,
                              BigDecimal areaAproximada, Integer numeroAmbientes,
                              String serviciosAdicionales, String telefonoContacto,
                              String horarioContacto, String comentariosAdicionales,
                              EstadoCotizacion estadoCotizacion, BigDecimal precioCotizado,
                              String observacionesAdmin, Timestamp fechaSolicitud,
                              Timestamp fechaRespuesta, Timestamp fechaActualizacion) {
        this.idCotizacion = idCotizacion;
        this.idCliente = idCliente;
        this.idServicio = idServicio;
        this.tituloProyecto = tituloProyecto;
        this.ubicacion = ubicacion;
        this.presupuestoEstimado = presupuestoEstimado;
        this.fechaInicioDeseada = fechaInicioDeseada;
        this.descripcionProyecto = descripcionProyecto;
        this.areaAproximada = areaAproximada;
        this.numeroAmbientes = numeroAmbientes;
        this.serviciosAdicionales = serviciosAdicionales;
        this.telefonoContacto = telefonoContacto;
        this.horarioContacto = horarioContacto;
        this.comentariosAdicionales = comentariosAdicionales;
        this.estadoCotizacion = estadoCotizacion;
        this.precioCotizado = precioCotizado;
        this.observacionesAdmin = observacionesAdmin;
        this.fechaSolicitud = fechaSolicitud;
        this.fechaRespuesta = fechaRespuesta;
        this.fechaActualizacion = fechaActualizacion;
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

    public BigDecimal getPresupuestoEstimado() {
        return presupuestoEstimado;
    }

    public void setPresupuestoEstimado(BigDecimal presupuestoEstimado) {
        this.presupuestoEstimado = presupuestoEstimado;
    }

    public Date getFechaInicioDeseada() {
        return fechaInicioDeseada;
    }

    public void setFechaInicioDeseada(Date fechaInicioDeseada) {
        this.fechaInicioDeseada = fechaInicioDeseada;
    }

    public String getDescripcionProyecto() {
        return descripcionProyecto;
    }

    public void setDescripcionProyecto(String descripcionProyecto) {
        this.descripcionProyecto = descripcionProyecto;
    }

    public BigDecimal getAreaAproximada() {
        return areaAproximada;
    }

    public void setAreaAproximada(BigDecimal areaAproximada) {
        this.areaAproximada = areaAproximada;
    }

    public Integer getNumeroAmbientes() {
        return numeroAmbientes;
    }

    public void setNumeroAmbientes(Integer numeroAmbientes) {
        this.numeroAmbientes = numeroAmbientes;
    }

    public String getServiciosAdicionales() {
        return serviciosAdicionales;
    }

    public void setServiciosAdicionales(String serviciosAdicionales) {
        this.serviciosAdicionales = serviciosAdicionales;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public String getHorarioContacto() {
        return horarioContacto;
    }

    public void setHorarioContacto(String horarioContacto) {
        this.horarioContacto = horarioContacto;
    }

    public String getComentariosAdicionales() {
        return comentariosAdicionales;
    }

    public void setComentariosAdicionales(String comentariosAdicionales) {
        this.comentariosAdicionales = comentariosAdicionales;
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

    public Timestamp getFechaRespuesta() {
        return fechaRespuesta;
    }

    public void setFechaRespuesta(Timestamp fechaRespuesta) {
        this.fechaRespuesta = fechaRespuesta;
    }

    public Timestamp getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Timestamp fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
}