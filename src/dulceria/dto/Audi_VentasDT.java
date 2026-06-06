package dulceria.dto;

import java.sql.Date;
import java.time.LocalDateTime;

/**
 *
 * @author SALA4
 */
public class Audi_VentasDT {
    private int id_audiV;
    private int id_clienteAnt;
    private long folioAnt;
    private char codAnt;
    private String proAnt;
    private int cantAnt;
    private Date fechaVeAnt;
    private double totalAnt;
    private int id_clienteNue;
    private long folioNue;
    private char codNue;
    private String proNue;
    private int cantNue;
    private Date fechaVeNue;
    private double totalNue;
    private String usuario;
    private LocalDateTime modificado;
    private String accion;
    private int id_venta;
    
    public Audi_VentasDT() {
        
    }

    public int getId_audiV() {
        return id_audiV;
    }

    public void setId_audiV(int id_audiV) {
        this.id_audiV = id_audiV;
    }

    public int getId_clienteAnt() {
        return id_clienteAnt;
    }

    public void setId_clienteAnt(int id_clienteAnt) {
        this.id_clienteAnt = id_clienteAnt;
    }

    public long getFolioAnt() {
        return folioAnt;
    }

    public void setFolioAnt(long folioAnt) {
        this.folioAnt = folioAnt;
    }

    public char getCodAnt() {
        return codAnt;
    }

    public void setCodAnt(char codAnt) {
        this.codAnt = codAnt;
    }

    public String getProAnt() {
        return proAnt;
    }

    public void setProAnt(String proAnt) {
        this.proAnt = proAnt;
    }

    public int getCantAnt() {
        return cantAnt;
    }

    public void setCantAnt(int cantAnt) {
        this.cantAnt = cantAnt;
    }

    public Date getFechaVeAnt() {
        return fechaVeAnt;
    }

    public void setFechaVeAnt(Date fechaVeAnt) {
        this.fechaVeAnt = fechaVeAnt;
    }

    public double getTotalAnt() {
        return totalAnt;
    }

    public void setTotalAnt(double totalAnt) {
        this.totalAnt = totalAnt;
    }

    public int getId_clienteNue() {
        return id_clienteNue;
    }

    public void setId_clienteNue(int id_clienteNue) {
        this.id_clienteNue = id_clienteNue;
    }

    public long getFolioNue() {
        return folioNue;
    }

    public void setFolioNue(long folioNue) {
        this.folioNue = folioNue;
    }

    public char getCodNue() {
        return codNue;
    }

    public void setCodNue(char codNue) {
        this.codNue = codNue;
    }

    public String getProNue() {
        return proNue;
    }

    public void setProNue(String proNue) {
        this.proNue = proNue;
    }

    public int getCantNue() {
        return cantNue;
    }

    public void setCantNue(int cantNue) {
        this.cantNue = cantNue;
    }

    public Date getFechaVeNue() {
        return fechaVeNue;
    }

    public void setFechaVeNue(Date fechaVeNue) {
        this.fechaVeNue = fechaVeNue;
    }

    public double getTotalNue() {
        return totalNue;
    }

    public void setTotalNue(double totalNue) {
        this.totalNue = totalNue;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public LocalDateTime getModificado() {
        return modificado;
    }

    public void setModificado(LocalDateTime modificado) {
        this.modificado = modificado;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public int getId_venta() {
        return id_venta;
    }

    public void setId_venta(int id_venta) {
        this.id_venta = id_venta;
    }
    
    
    
    
    
}
