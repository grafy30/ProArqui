package com.proarqui.dto;

/**
 * @author Wilson
 */
public class ClienteNombreDTO {

    private Integer idUsuario;
    private String nombres;

    public ClienteNombreDTO() {
    }

    public ClienteNombreDTO(Integer idUsuario, String nombres) {
        this.idUsuario = idUsuario;
        this.nombres = nombres;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
}
