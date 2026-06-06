/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dulceria.dao;

import dulceria.dto.Audi_VentasDT;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author SALA4
 */
public class Audi_VentasDAO extends ConexionBD {
    private final static String SQL_SELECTALL = "select * from Audi_Ventas";

    public Audi_VentasDAO() {
        super();
    }
    
    //Metodo lista general
    public List listaGeneral() throws Exception{
        List lista = new ArrayList();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Audi_VentasDT dto;
        ps = conn.prepareStatement(SQL_SELECTALL);
        rs = ps.executeQuery();
        while(rs.next()){
            dto = new Audi_VentasDT();
            dto.setId_audiV(rs.getInt("id_audiV"));
            dto.setId_clienteAnt(rs.getInt("id_clienteAnt"));
            dto.setFolioAnt(rs.getLong("folioAnt"));
            dto.setCodAnt(rs.getString("codAnt") == null? ' ': rs.getString("codAnt").charAt(0));
            dto.setProAnt(rs.getString("proAnt"));
            dto.setCantAnt(rs.getInt("cantAnt"));
            dto.setFechaVeAnt(rs.getDate("fechaVeAnt"));
            dto.setTotalAnt(rs.getDouble("totalAnt"));
            dto.setId_clienteNue(rs.getInt("id_clienteNue"));
            dto.setFolioNue(rs.getLong("folioNue"));
            dto.setCodNue(rs.getString("codNue") == null? ' ': rs.getString("codNue").charAt(0));
            dto.setProNue(rs.getString("proNue"));
            dto.setCantNue(rs.getInt("cantNue"));
            dto.setFechaVeNue(rs.getDate("fechaVeNue"));
            dto.setTotalNue(rs.getDouble("totalNue"));
            dto.setUsuario(rs.getString("usuario"));
            dto.setModificado(rs.getTimestamp("modificado").toLocalDateTime());
            dto.setAccion(rs.getString("accion"));
            dto.setId_venta(rs.getInt("id_venta"));
            lista.add(dto);
        }
        return lista;
    }
    
    
}

    
    
    

