package com.proarqui.entity;

/**
 * @author Wilson
 */
public class Perfil {

    private Integer idUsuario;
    private String nombres;
    private String nickname;
    private String fotoUrl;

    public Perfil() {
    }

    public Perfil(Integer idUsuario, String nombres, String nickname, String fotoUrl) {
        this.idUsuario = idUsuario;
        this.nombres = nombres;
        this.nickname = nickname;
        this.fotoUrl = fotoUrl;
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

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getFotoUrl() {
        return fotoUrl;
    }

    public void setFotoUrl(String fotoUrl) {
        this.fotoUrl = fotoUrl;
    }
}