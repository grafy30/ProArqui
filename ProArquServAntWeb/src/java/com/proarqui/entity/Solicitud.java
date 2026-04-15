package com.proarqui.entity;
import com.proarqui.enums.EstadoSolicitud;
import java.sql.Timestamp;
/**
 * @author Wilson
 */
public class Solicitud {

    private Integer idSolicitud;
    private Integer idUsuario;
    private Integer idCategoria;
    private String detalles;
    private EstadoSolicitud estado;
    private Timestamp fechaEnvio;
    private Timestamp fechaActualizacion;

    public Solicitud() {
    }

    public Solicitud(Integer idSolicitud, Integer idUsuario, Integer idCategoria,
                     String detalles, EstadoSolicitud estado,
                     Timestamp fechaEnvio, Timestamp fechaActualizacion) {
        this.idSolicitud = idSolicitud;
        this.idUsuario = idUsuario;
        this.idCategoria = idCategoria;
        this.detalles = detalles;
        this.estado = estado;
        this.fechaEnvio = fechaEnvio;
        this.fechaActualizacion = fechaActualizacion;
    }

    public Integer getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(Integer idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getDetalles() {
        return detalles;
    }

    public void setDetalles(String detalles) {
        this.detalles = detalles;
    }

    public EstadoSolicitud getEstado() {
        return estado;
    }

    public void setEstado(EstadoSolicitud estado) {
        this.estado = estado;
    }

    public Timestamp getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(Timestamp fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public Timestamp getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Timestamp fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
}
