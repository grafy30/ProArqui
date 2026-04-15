package com.proarqui.service.impl;

import com.proarqui.config.DBConnection;
import com.proarqui.dto.ClienteNombreDTO;
import com.proarqui.service.ClienteRepositoryBridgeService;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Wilson
 */
public class ClienteRepositoryBridgeServiceImpl implements ClienteRepositoryBridgeService {

    @Override
    public List<ClienteNombreDTO> listarClientesConNombre() {
        List<ClienteNombreDTO> lista = new ArrayList<>();

        String sql = "SELECT c.id_usuario, p.nombres "
                + "FROM clientes c "
                + "INNER JOIN perfiles p ON c.id_usuario = p.id_usuario "
                + "ORDER BY p.nombres ASC";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new ClienteNombreDTO(
                        rs.getInt("id_usuario"),
                        rs.getString("nombres")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}
