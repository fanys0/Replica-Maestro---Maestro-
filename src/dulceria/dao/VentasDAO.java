package dulceria.dao;

import dulceria.dto.VentasDT;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author LENOVO
 */
public class VentasDAO extends ConexionBD{
    private final static String SQL_INSERT = "insert into Ventas(id_cliente,folio,codigo_venta,producto,cantidad,fecha_venta,total)values(?,?,?,?,?,?,?)";
    private final static String SQL_UPDATE = "update Ventas set id_cliente=?,folio=?,codigo_venta=?,producto=?,cantidad=?,fecha_venta=?,total=? where id_venta=?";
    private final static String SQL_DELETE = "delete from Ventas where id_venta=?";
    private final static String SQL_SELECT ="select * from Ventas where id_cliente=?";
    private final static String SQL_SELECTALL = "select * from Ventas";

    public VentasDAO() {
        super();
    }
    
    //Metodo para insertar
    public void crear(VentasDT dto)throws Exception{
        PreparedStatement ps = null;
        ps = conn.prepareStatement(SQL_INSERT);   
        ps.setInt(1,dto.getId_cliente());
        ps.setLong(2, dto.getFolio());
        ps.setString(3, String.valueOf(dto.getCodigo_venta()));
        ps.setString(4, dto.getProducto());
        ps.setInt(5, dto.getCantidad());
        ps.setDate(6, dto.getFecha_venta());
        ps.setDouble(7, dto.getTotal());
        ps.executeUpdate();
        cerrar(ps);
    }
    
    //Metodo para actualizar
    public void actualizar(VentasDT dto)throws Exception{
        PreparedStatement ps = null;
        ps = conn.prepareStatement(SQL_UPDATE);   
        ps.setInt(1,dto.getId_cliente());
        ps.setLong(2, dto.getFolio());
        ps.setString(3, String.valueOf(dto.getCodigo_venta()));
        ps.setString(4, dto.getProducto());
        ps.setInt(5, dto.getCantidad());
        ps.setDate(6, dto.getFecha_venta());
        ps.setDouble(7, dto.getTotal());
        ps.setInt(8, dto.getId_venta());
        ps.executeUpdate();
        cerrar(ps);
    }
    
    //Metodo eliminar 
    public void eliminar(VentasDT dto)throws Exception{
        PreparedStatement ps = null;
        ps = conn.prepareStatement(SQL_DELETE);   
        ps.setInt(1, dto.getId_venta());
        ps.executeUpdate();
        cerrar(ps);
    }
    
    
    // Metodo busqueda
    public VentasDT buscar(VentasDT dto)throws Exception{
        PreparedStatement ps = null;
        ResultSet rs = null;
        ps = conn.prepareStatement(SQL_SELECT);   
        ps.setInt(1, dto.getId_cliente());
        rs = ps.executeQuery();
        if(rs.next()){
            dto = new VentasDT();
            dto.setId_venta(rs.getInt("id_venta"));
            dto.setId_cliente(rs.getInt("id_cliente"));
            dto.setFolio(rs.getLong("folio"));
            dto.setCodigo_venta(rs.getString("codigo_venta").charAt(0));
            dto.setProducto(rs.getString("producto"));
            dto.setCantidad(rs.getInt("cantidad"));
            dto.setFecha_venta(rs.getDate("fecha_venta"));
            dto.setTotal(rs.getDouble("total"));
        }else
        return null;
       return dto;
    }
    
    //Metodo lista general
    public List listaGeneral() throws Exception{
        List lista = new ArrayList();
        PreparedStatement ps = null;
        ResultSet rs = null;
        VentasDT dto;
        ps = conn.prepareStatement(SQL_SELECTALL);
        rs = ps.executeQuery();
        while(rs.next()){
            dto = new VentasDT();
            dto.setId_venta(rs.getInt("id_venta"));
            dto.setId_cliente(rs.getInt("id_cliente"));
            dto.setFolio(rs.getLong("folio"));
            dto.setCodigo_venta(rs.getString("codigo_venta").charAt(0));
            dto.setProducto(rs.getString("producto"));
            dto.setCantidad(rs.getInt("cantidad"));
            dto.setFecha_venta(rs.getDate("fecha_venta"));
            dto.setTotal(rs.getDouble("total"));
            lista.add(dto);
        }
        return lista;  
    }
    
}
