package com.proarqui.entity;

/**
 * @author Wilson
 */
public class Personal {

    private Integer idPersonal;
    private String nombres;
    private String cargo;
    private String correo;
    private String telefono;
    private String fotoUrl;
    private String descripcion;
    private Boolean isActive;

    public Personal() {
    }

    public Personal(Integer idPersonal, String nombres, String cargo, String correo,
                    String telefono, String fotoUrl, String descripcion, Boolean isActive) {
        this.idPersonal = idPersonal;
        this.nombres = nombres;
        this.cargo = cargo;
        this.correo = correo;
        this.telefono = telefono;
        this.fotoUrl = fotoUrl;
        this.descripcion = descripcion;
        this.isActive = isActive;
    }

    public Integer getIdPersonal() {
        return idPersonal;
    }

    public void setIdPersonal(Integer idPersonal) {
        this.idPersonal = idPersonal;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getFotoUrl() {
        return fotoUrl;
    }

    public void setFotoUrl(String fotoUrl) {
        this.fotoUrl = fotoUrl;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }
}
