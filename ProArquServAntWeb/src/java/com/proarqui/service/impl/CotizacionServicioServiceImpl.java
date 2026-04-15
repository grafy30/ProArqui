package com.proarqui.service.impl;

import com.proarqui.entity.CotizacionServicio;
import com.proarqui.repository.CotizacionServicioRepository;
import com.proarqui.repository.impl.CotizacionServicioRepositoryImpl;
import com.proarqui.service.CotizacionServicioService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.proarqui.config.DBConnection;
import com.proarqui.entity.ServicioCliente;
import com.proarqui.enums.EstadoServicioCliente;
import com.proarqui.enums.EstadoCotizacion;
import com.proarqui.repository.ServicioClienteRepository;
import com.proarqui.repository.impl.ServicioClienteRepositoryImpl;
import java.sql.Connection;

/**
 * @author Wilson
 */
public class CotizacionServicioServiceImpl implements CotizacionServicioService {

    private final CotizacionServicioRepository cotizacionRepository;
    private final ServicioClienteRepository servicioClienteRepository;

    public CotizacionServicioServiceImpl() {
        this.cotizacionRepository = new CotizacionServicioRepositoryImpl();
        this.servicioClienteRepository = new ServicioClienteRepositoryImpl();
    }

    public CotizacionServicioServiceImpl(CotizacionServicioRepository cotizacionRepository) {
        this.cotizacionRepository = cotizacionRepository;
        this.servicioClienteRepository = new ServicioClienteRepositoryImpl();
    }

    @Override
    public boolean guardar(CotizacionServicio cotizacion) {
        try {
            if (!validar(cotizacion)) {
                return false;
            }
            return cotizacionRepository.save(cotizacion);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Optional<CotizacionServicio> buscarPorId(Integer idCotizacion) {
        try {
            return cotizacionRepository.findById(idCotizacion);
        } catch (SQLException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public List<CotizacionServicio> listarPorCliente(Integer idCliente) {
        try {
            return cotizacionRepository.findByCliente(idCliente);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<CotizacionServicio> listarTodas() {
        try {
            return cotizacionRepository.findAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public boolean responderCotizacion(CotizacionServicio cotizacion) {
        try {
            if (cotizacion == null || cotizacion.getIdCotizacion() == null || cotizacion.getEstadoCotizacion() == null) {
                return false;
            }
            return cotizacionRepository.updateRespuestaAdmin(cotizacion);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean responderYGenerarContratacion(CotizacionServicio cotizacion) {
        Connection conn = null;

        try {
            if (cotizacion == null || cotizacion.getIdCotizacion() == null || cotizacion.getEstadoCotizacion() == null) {
                return false;
            }

            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            boolean actualizada = cotizacionRepository.updateRespuestaAdmin(conn, cotizacion);

            if (!actualizada) {
                conn.rollback();
                return false;
            }

            if (cotizacion.getEstadoCotizacion() == EstadoCotizacion.Aceptada) {
                boolean yaExiste = servicioClienteRepository.existsByIdCotizacion(cotizacion.getIdCotizacion());

                if (!yaExiste) {
                    Optional<CotizacionServicio> cotizacionOriginalOpt = cotizacionRepository.findById(cotizacion.getIdCotizacion());

                    if (!cotizacionOriginalOpt.isPresent()) {
                        conn.rollback();
                        return false;
                    }

                    CotizacionServicio original = cotizacionOriginalOpt.get();

                    ServicioCliente sc = new ServicioCliente();
                    sc.setIdCliente(original.getIdCliente());
                    sc.setIdServicio(original.getIdServicio());
                    sc.setIdPersonalAsignado(null);
                    sc.setIdVenta(null);
                    sc.setIdCotizacion(original.getIdCotizacion());
                    sc.setFechaInicio(original.getFechaInicioDeseada());
                    sc.setFechaFin(null);
                    sc.setEstado(EstadoServicioCliente.Contratado);
                    sc.setPrecioFinal(
                            cotizacion.getPrecioCotizado() != null
                            ? cotizacion.getPrecioCotizado()
                            : original.getPrecioCotizado()
                    );
                    sc.setDetalles(original.getDescripcionProyecto());
                    sc.setCalificacion(null);
                    sc.setComentarios(null);

                    boolean creada = guardarServicioClienteTransaccional(conn, sc);

                    if (!creada) {
                        conn.rollback();
                        return false;
                    }
                }
            }

            conn.commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            return false;
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private boolean validar(CotizacionServicio c) {
        if (c == null) {
            return false;
        }
        if (c.getIdCliente() == null) {
            return false;
        }
        if (c.getIdServicio() == null) {
            return false;
        }
        if (c.getTituloProyecto() == null || c.getTituloProyecto().trim().isEmpty()) {
            return false;
        }
        if (c.getUbicacion() == null || c.getUbicacion().trim().isEmpty()) {
            return false;
        }
        if (c.getDescripcionProyecto() == null || c.getDescripcionProyecto().trim().isEmpty()) {
            return false;
        }
        if (c.getTelefonoContacto() == null || c.getTelefonoContacto().trim().isEmpty()) {
            return false;
        }
        return true;
    }

    private boolean guardarServicioClienteTransaccional(Connection conn, ServicioCliente sc) throws Exception {
        String sql = "INSERT INTO servicios_cliente ("
                + "id_cliente, id_servicio, id_personal_asignado, id_venta, id_cotizacion, fecha_inicio, fecha_fin, estado, "
                + "precio_final, detalles, calificacion, comentarios) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (java.sql.PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, sc.getIdCliente());
            ps.setInt(2, sc.getIdServicio());

            if (sc.getIdPersonalAsignado() != null) {
                ps.setInt(3, sc.getIdPersonalAsignado());
            } else {
                ps.setNull(3, java.sql.Types.INTEGER);
            }

            if (sc.getIdVenta() != null) {
                ps.setInt(4, sc.getIdVenta());
            } else {
                ps.setNull(4, java.sql.Types.INTEGER);
            }

            if (sc.getIdCotizacion() != null) {
                ps.setInt(5, sc.getIdCotizacion());
            } else {
                ps.setNull(5, java.sql.Types.INTEGER);
            }

            if (sc.getFechaInicio() != null) {
                ps.setDate(6, sc.getFechaInicio());
            } else {
                ps.setNull(6, java.sql.Types.DATE);
            }

            if (sc.getFechaFin() != null) {
                ps.setDate(7, sc.getFechaFin());
            } else {
                ps.setNull(7, java.sql.Types.DATE);
            }

            ps.setString(8, sc.getEstado().name());

            if (sc.getPrecioFinal() != null) {
                ps.setBigDecimal(9, sc.getPrecioFinal());
            } else {
                ps.setNull(9, java.sql.Types.DECIMAL);
            }

            ps.setString(10, sc.getDetalles());
            ps.setNull(11, java.sql.Types.INTEGER);
            ps.setNull(12, java.sql.Types.VARCHAR);

            return ps.executeUpdate() > 0;
        }
    }
}
