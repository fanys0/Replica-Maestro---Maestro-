package dulceria.dao;

import dulceria.dto.ClientesDT;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author LENOVO
 */
public class ClientesDAO extends ConexionBD{
    private final static String SQL_INSERT = "insert into Clientes(sexo,curp,nombre,apePa,apeMa,telefono,fecha_registro,ingresos_mensuales)values(?,?,?,?,?,?,?,?)";
    private final static String SQL_UPDATE = "update Clientes set sexo=?,curp=?,nombre=?,apePa=?,apeMa=?,telefono=?,fecha_registro=?,ingresos_mensuales=? where id_cliente=?";
    private final static String SQL_DELETE = "delete from Clientes where id_cliente=?";
    private final static String SQL_SELECT ="select * from Clientes where curp=?";
    private final static String SQL_SELECTALL = "select * from Clientes";

    public ClientesDAO() {
        super();
    }
    
    //Metodo para insertar
    public void crear(ClientesDT dto)throws Exception{
        PreparedStatement ps = null;
        ps = conn.prepareStatement(SQL_INSERT); 
        ps.setString(1, String.valueOf(dto.getSexo()));
        ps.setString(2,dto.getCurp());
        ps.setString(3,dto.getNombre());
        ps.setString(4,dto.getApePa());
        ps.setString(5,dto.getApeMa());
        ps.setLong(6, dto.getTelefono());
        ps.setDate(7, dto.getFecha_registro());
        ps.setDouble(8, dto.getIngresos_mensuales());
        ps.executeUpdate();
        cerrar(ps);
    }
    
    //Metodo para actualizar
    public void actualizar(ClientesDT dto)throws Exception{
        PreparedStatement ps = null;
        ps = conn.prepareStatement(SQL_UPDATE); 
        ps.setString(1, String.valueOf(dto.getSexo()));
        ps.setString(2,dto.getCurp());
        ps.setString(3,dto.getNombre());
        ps.setString(4,dto.getApePa());
        ps.setString(5,dto.getApeMa());
        ps.setLong(6, dto.getTelefono());
        ps.setDate(7, dto.getFecha_registro());
        ps.setDouble(8, dto.getIngresos_mensuales());
        ps.setInt(9, dto.getId_cliente());
        ps.executeUpdate();
        cerrar(ps);
    }
    
    //Metodo eliminar 
    public void eliminar(ClientesDT dto)throws Exception{
        PreparedStatement ps = null;
        ps = conn.prepareStatement(SQL_DELETE);   
        ps.setInt(1, dto.getId_cliente());
        ps.executeUpdate();
        cerrar(ps);
    }
    
    // Metodo busqueda
    public ClientesDT buscar(ClientesDT dto)throws Exception{
        PreparedStatement ps = null;
        ResultSet rs = null;
        ps = conn.prepareStatement(SQL_SELECT);   
        ps.setString(1, dto.getCurp());
        rs = ps.executeQuery();
        if(rs.next()){
            dto = new ClientesDT();
            dto.setId_cliente(rs.getInt("id_cliente"));
            dto.setSexo(rs.getString("sexo").charAt(0));
            dto.setCurp(rs.getString("curp"));
            dto.setNombre(rs.getString("nombre"));
            dto.setApePa(rs.getString("apePa"));
            dto.setApeMa(rs.getString("apeMa"));
            dto.setTelefono(rs.getLong("telefono"));
            dto.setFecha_registro(rs.getDate("fecha_registro"));
            dto.setIngresos_mensuales(rs.getDouble("ingresos_mensuales"));
        }else
        return null;
       return dto;
    }
    
    //Metodo lista general
    public List listaGeneral() throws Exception{
        List lista = new ArrayList();
        PreparedStatement ps = null;
        ResultSet rs = null;
        ClientesDT dto;
        ps = conn.prepareStatement(SQL_SELECTALL);
        rs = ps.executeQuery();
        while(rs.next()){
            dto = new ClientesDT();
            dto.setId_cliente(rs.getInt("id_cliente"));
            dto.setSexo(rs.getString("sexo").charAt(0));
            dto.setCurp(rs.getString("curp"));
            dto.setNombre(rs.getString("nombre"));
            dto.setApePa(rs.getString("apePa"));
            dto.setApeMa(rs.getString("apeMa"));
            dto.setTelefono(rs.getLong("telefono"));
            dto.setFecha_registro(rs.getDate("fecha_registro"));
            dto.setIngresos_mensuales(rs.getDouble("ingresos_mensuales"));
            lista.add(dto);
        }
        return lista;
    }
   
}

    


