package com.proarqui.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Wilson
 */
public class UserDashboardDTO {

    private String nombreCliente;
    private String tipoCliente;

    private int totalCotizaciones;
    private int cotizacionesPendientes;
    private int totalServicios;
    private int serviciosActivos;
    private int totalPagos;
    private int pagosPendientes;
    private BigDecimal totalPagado;

    private List<CotizacionVistaDTO> ultimasCotizaciones = new ArrayList<>();
    private List<PagoVistaDTO> ultimosPagos = new ArrayList<>();
    private List<ServicioClienteVistaDTO> ultimosServicios = new ArrayList<>();

    public UserDashboardDTO() {
        this.totalPagado = BigDecimal.ZERO;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public int getTotalCotizaciones() {
        return totalCotizaciones;
    }

    public void setTotalCotizaciones(int totalCotizaciones) {
        this.totalCotizaciones = totalCotizaciones;
    }

    public int getCotizacionesPendientes() {
        return cotizacionesPendientes;
    }

    public void setCotizacionesPendientes(int cotizacionesPendientes) {
        this.cotizacionesPendientes = cotizacionesPendientes;
    }

    public int getTotalServicios() {
        return totalServicios;
    }

    public void setTotalServicios(int totalServicios) {
        this.totalServicios = totalServicios;
    }

    public int getServiciosActivos() {
        return serviciosActivos;
    }

    public void setServiciosActivos(int serviciosActivos) {
        this.serviciosActivos = serviciosActivos;
    }

    public int getTotalPagos() {
        return totalPagos;
    }

    public void setTotalPagos(int totalPagos) {
        this.totalPagos = totalPagos;
    }

    public int getPagosPendientes() {
        return pagosPendientes;
    }

    public void setPagosPendientes(int pagosPendientes) {
        this.pagosPendientes = pagosPendientes;
    }

    public BigDecimal getTotalPagado() {
        return totalPagado;
    }

    public void setTotalPagado(BigDecimal totalPagado) {
        this.totalPagado = totalPagado;
    }

    public List<CotizacionVistaDTO> getUltimasCotizaciones() {
        return ultimasCotizaciones;
    }

    public void setUltimasCotizaciones(List<CotizacionVistaDTO> ultimasCotizaciones) {
        this.ultimasCotizaciones = ultimasCotizaciones;
    }

    public List<PagoVistaDTO> getUltimosPagos() {
        return ultimosPagos;
    }

    public void setUltimosPagos(List<PagoVistaDTO> ultimosPagos) {
        this.ultimosPagos = ultimosPagos;
    }

    public List<ServicioClienteVistaDTO> getUltimosServicios() {
        return ultimosServicios;
    }

    public void setUltimosServicios(List<ServicioClienteVistaDTO> ultimosServicios) {
        this.ultimosServicios = ultimosServicios;
    }
}
