package dulceria.dto;

import java.sql.Date;

/**
 *
 * @author LENOVO
 */
public class VentasDT {
    private int id_venta;
    private int id_cliente;
    private long folio;
    private char codigo_venta;
    private String producto;
    private int cantidad;
    private Date fecha_venta;
    private double total;

    public VentasDT() {
        
    }

    public int getId_venta() {
        return id_venta;
    }

    public void setId_venta(int id_venta) {
        this.id_venta = id_venta;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public long getFolio() {
        return folio;
    }

    public void setFolio(long folio) {
        this.folio = folio;
    }

    public char getCodigo_venta() {
        return codigo_venta;
    }

    public void setCodigo_venta(char codigo_venta) {
        this.codigo_venta = codigo_venta;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Date getFecha_venta() {
        return fecha_venta;
    }

    public void setFecha_venta(Date fecha_venta) {
        this.fecha_venta = fecha_venta;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
    
    
    
    
}
