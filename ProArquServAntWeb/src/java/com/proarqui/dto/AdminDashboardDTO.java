package com.proarqui.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Wilson
 */
public class AdminDashboardDTO {

    private int totalCotizaciones;
    private int cotizacionesPendientes;
    private int totalContrataciones;
    private int contratacionesActivas;
    private int totalPagos;
    private int pagosCompletados;
    private BigDecimal ingresosTotales;

    private List<CotizacionVistaDTO> ultimasCotizaciones = new ArrayList<>();
    private List<PagoVistaDTO> ultimosPagos = new ArrayList<>();
    private List<ServicioClienteVistaDTO> ultimasContrataciones = new ArrayList<>();

    public AdminDashboardDTO() {
        this.ingresosTotales = BigDecimal.ZERO;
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

    public int getTotalContrataciones() {
        return totalContrataciones;
    }

    public void setTotalContrataciones(int totalContrataciones) {
        this.totalContrataciones = totalContrataciones;
    }

    public int getContratacionesActivas() {
        return contratacionesActivas;
    }

    public void setContratacionesActivas(int contratacionesActivas) {
        this.contratacionesActivas = contratacionesActivas;
    }

    public int getTotalPagos() {
        return totalPagos;
    }

    public void setTotalPagos(int totalPagos) {
        this.totalPagos = totalPagos;
    }

    public int getPagosCompletados() {
        return pagosCompletados;
    }

    public void setPagosCompletados(int pagosCompletados) {
        this.pagosCompletados = pagosCompletados;
    }

    public BigDecimal getIngresosTotales() {
        return ingresosTotales;
    }

    public void setIngresosTotales(BigDecimal ingresosTotales) {
        this.ingresosTotales = ingresosTotales;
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

    public List<ServicioClienteVistaDTO> getUltimasContrataciones() {
        return ultimasContrataciones;
    }

    public void setUltimasContrataciones(List<ServicioClienteVistaDTO> ultimasContrataciones) {
        this.ultimasContrataciones = ultimasContrataciones;
    }
}
