package com.proarqui.entity;
import com.proarqui.enums.EstadoContacto;
import java.sql.Timestamp;

/**
 * @author Wilson
 */
public class Contacto {

    private Integer idContacto;
    private String nombre;
    private String correo;
    private String asunto;
    private String mensaje;
    private EstadoContacto estado;
    private String respuesta;
    private Timestamp fechaContacto;
    private Timestamp fechaRespuesta;

    public Contacto() {
    }

    public Contacto(Integer idContacto, String nombre, String correo, String asunto,
                    String mensaje, EstadoContacto estado, String respuesta,
                    Timestamp fechaContacto, Timestamp fechaRespuesta) {
        this.idContacto = idContacto;
        this.nombre = nombre;
        this.correo = correo;
        this.asunto = asunto;
        this.mensaje = mensaje;
        this.estado = estado;
        this.respuesta = respuesta;
        this.fechaContacto = fechaContacto;
        this.fechaRespuesta = fechaRespuesta;
    }

    public Integer getIdContacto() {
        return idContacto;
    }

    public void setIdContacto(Integer idContacto) {
        this.idContacto = idContacto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public EstadoContacto getEstado() {
        return estado;
    }

    public void setEstado(EstadoContacto estado) {
        this.estado = estado;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }

    public Timestamp getFechaContacto() {
        return fechaContacto;
    }

    public void setFechaContacto(Timestamp fechaContacto) {
        this.fechaContacto = fechaContacto;
    }

    public Timestamp getFechaRespuesta() {
        return fechaRespuesta;
    }

    public void setFechaRespuesta(Timestamp fechaRespuesta) {
        this.fechaRespuesta = fechaRespuesta;
    }
}