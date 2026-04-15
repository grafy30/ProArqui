package com.proarqui.entity;
import java.sql.Timestamp;
/**
 * @author Wilson
 */
public class RespuestaAdmin {

    private Integer idRespuesta;
    private Integer idSolicitud;
    private Integer idAdmin;
    private String mensaje;
    private Timestamp fechaRespuesta;

    public RespuestaAdmin() {
    }

    public RespuestaAdmin(Integer idRespuesta, Integer idSolicitud, Integer idAdmin,
                          String mensaje, Timestamp fechaRespuesta) {
        this.idRespuesta = idRespuesta;
        this.idSolicitud = idSolicitud;
        this.idAdmin = idAdmin;
        this.mensaje = mensaje;
        this.fechaRespuesta = fechaRespuesta;
    }

    public Integer getIdRespuesta() {
        return idRespuesta;
    }

    public void setIdRespuesta(Integer idRespuesta) {
        this.idRespuesta = idRespuesta;
    }

    public Integer getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(Integer idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public Integer getIdAdmin() {
        return idAdmin;
    }

    public void setIdAdmin(Integer idAdmin) {
        this.idAdmin = idAdmin;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Timestamp getFechaRespuesta() {
        return fechaRespuesta;
    }

    public void setFechaRespuesta(Timestamp fechaRespuesta) {
        this.fechaRespuesta = fechaRespuesta;
    }
}