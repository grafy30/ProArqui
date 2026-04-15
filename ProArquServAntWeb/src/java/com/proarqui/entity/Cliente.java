package com.proarqui.entity;
import com.proarqui.enums.TipoCliente;
import java.sql.Timestamp;
/**
 * @author Wilson
 */

public class Cliente {

    private Integer idUsuario;
    private String telefono;
    private String direccion;
    private String empresa;
    private TipoCliente tipoCliente;
    private Timestamp fechaRegistro;
    private String nombre;

    public Cliente() {
    }

    public Cliente(Integer idUsuario, String telefono, String direccion, String empresa,
                   TipoCliente tipoCliente, Timestamp fechaRegistro) {
        this.idUsuario = idUsuario;
        this.telefono = telefono;
        this.direccion = direccion;
        this.empresa = empresa;
        this.tipoCliente = tipoCliente;
        this.fechaRegistro = fechaRegistro;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public TipoCliente getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(TipoCliente tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public Timestamp getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Timestamp fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
}