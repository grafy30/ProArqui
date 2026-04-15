package com.proarqui.dto;
import com.proarqui.entity.Cliente;
import com.proarqui.entity.Perfil;
import com.proarqui.entity.Usuario;
/**
 * @author Wilson
 */
public class AuthResult {

    private boolean success;
    private String message;
    private Usuario usuario;
    private Perfil perfil;
    private Cliente cliente;

    public AuthResult() {
    }

    public AuthResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public AuthResult(boolean success, String message, Usuario usuario, Perfil perfil, Cliente cliente) {
        this.success = success;
        this.message = message;
        this.usuario = usuario;
        this.perfil = perfil;
        this.cliente = cliente;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}