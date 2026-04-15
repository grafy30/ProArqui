package com.proarqui.entity;
import java.math.BigDecimal;
import java.sql.Timestamp;
/**
 * @author Wilson
 */
public class Servicio {

    private Integer idServicio;
    private Integer idCategoria;
    private String nombre;
    private String descripcion;
    private BigDecimal precioBase;
    private Integer duracionEstimadaDias;
    private String imagenUrl;
    private Boolean isActive;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public Servicio() {
    }

    public Servicio(Integer idServicio, Integer idCategoria, String nombre, String descripcion,
                    BigDecimal precioBase, Integer duracionEstimadaDias, String imagenUrl,
                    Boolean isActive, Timestamp createdAt, Timestamp updatedAt) {
        this.idServicio = idServicio;
        this.idCategoria = idCategoria;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioBase = precioBase;
        this.duracionEstimadaDias = duracionEstimadaDias;
        this.imagenUrl = imagenUrl;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Integer getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(Integer idServicio) {
        this.idServicio = idServicio;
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

    public BigDecimal getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(BigDecimal precioBase) {
        this.precioBase = precioBase;
    }

    public Integer getDuracionEstimadaDias() {
        return duracionEstimadaDias;
    }

    public void setDuracionEstimadaDias(Integer duracionEstimadaDias) {
        this.duracionEstimadaDias = duracionEstimadaDias;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }
}