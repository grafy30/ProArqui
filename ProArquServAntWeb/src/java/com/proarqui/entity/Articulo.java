package com.proarqui.entity;
import java.sql.Timestamp;
/**
 * @author Wilson
 */
public class Articulo {

    private Integer idArticulo;
    private String titulo;
    private String contenido;
    private String autor;
    private String imagenPortadaUrl;
    private Timestamp fechaPublicacion;
    private Boolean isActive;

    public Articulo() {
    }

    public Articulo(Integer idArticulo, String titulo, String contenido, String autor,
                    String imagenPortadaUrl, Timestamp fechaPublicacion, Boolean isActive) {
        this.idArticulo = idArticulo;
        this.titulo = titulo;
        this.contenido = contenido;
        this.autor = autor;
        this.imagenPortadaUrl = imagenPortadaUrl;
        this.fechaPublicacion = fechaPublicacion;
        this.isActive = isActive;
    }

    public Integer getIdArticulo() {
        return idArticulo;
    }

    public void setIdArticulo(Integer idArticulo) {
        this.idArticulo = idArticulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getImagenPortadaUrl() {
        return imagenPortadaUrl;
    }

    public void setImagenPortadaUrl(String imagenPortadaUrl) {
        this.imagenPortadaUrl = imagenPortadaUrl;
    }

    public Timestamp getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(Timestamp fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }
}
