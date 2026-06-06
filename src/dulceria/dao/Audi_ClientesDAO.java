package dulceria.dao;

import dulceria.dto.Audi_ClientesDT;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Alumno
 */
public class Audi_ClientesDAO extends ConexionBD{
    private final static String SQL_SELECTALL = "select * from Audi_Clientes";

    public Audi_ClientesDAO() {
        super();
    }
    
    //Metodo lista general
    public List listaGeneral() throws Exception{
        List lista = new ArrayList();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Audi_ClientesDT dto;
        ps = conn.prepareStatement(SQL_SELECTALL);
        rs = ps.executeQuery();
        while(rs.next()){
            dto = new Audi_ClientesDT();
            dto.setId_audi(rs.getInt("id_audi"));
            dto.setSexoAnt(rs.getString("sexoAnt") == null? ' ': rs.getString("sexoAnt").charAt(0));
            //dto.setSexoAnt(rs.getString("sexoAnt").charAt(0));
            dto.setCurpAnt(rs.getString("curpAnt"));
            dto.setNomAnt(rs.getString("nomAnt"));
            dto.setApePaAnt(rs.getString("apePaAnt"));
            dto.setApeMaAnt(rs.getString("apeMaAnt"));
            dto.setTelAnt(rs.getLong("telAnt"));
            dto.setFechaRegAnt(rs.getDate("fechaRegAnt"));
            dto.setIngresoAnt(rs.getDouble("ingresoAnt"));
            dto.setSexoNue(rs.getString("sexoNue") == null? ' ': rs.getString("sexoNue").charAt(0));
            //dto.setSexoNue(rs.getString("sexoNue").charAt(0));
            dto.setCurpNue(rs.getString("curpNue"));
            dto.setNomNue(rs.getString("nomNue"));
            dto.setApePaNue(rs.getString("apePaNue"));
            dto.setApeMaNue(rs.getString("apeMaNue"));
            dto.setTelNue(rs.getLong("telNue"));
            dto.setFechaRegNue(rs.getDate("fechaRegNue"));
            dto.setIngresoNue(rs.getDouble("ingresoNue"));
            dto.setUsuario(rs.getString("usuario"));
            dto.setModificado(rs.getTimestamp("modificado").toLocalDateTime());
            dto.setAccion(rs.getString("accion"));
            dto.setId_cliente(rs.getInt("id_cliente"));
            lista.add(dto);
        }
        return lista;
    }
    
    
}
