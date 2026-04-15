package com.proarqui.entity;

/**
 * @author Wilson
 */
public class CategoriaServicio {

    private Integer idCategoria;
    private String nombre;
    private String descripcion;
    private String imagenUrl;
    private String colorHex;
    private Integer ordenVisual;
    private Boolean isActive;

    public CategoriaServicio() {
    }

    public CategoriaServicio(Integer idCategoria, String nombre, String descripcion,
                             String imagenUrl, String colorHex, Integer ordenVisual, Boolean isActive) {
        this.idCategoria = idCategoria;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagenUrl = imagenUrl;
        this.colorHex = colorHex;
        this.ordenVisual = ordenVisual;
        this.isActive = isActive;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public String getColorHex() {
        return colorHex;
    }

    public void setColorHex(String colorHex) {
        this.colorHex = colorHex;
    }

    public Integer getOrdenVisual() {
        return ordenVisual;
    }

    public void setOrdenVisual(Integer ordenVisual) {
        this.ordenVisual = ordenVisual;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }
}