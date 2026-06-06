package dulceria.dto;

import java.sql.Date;
import java.time.LocalDateTime;

/**
 *
 * @author Alumno
 */
public class Audi_ClientesDT {
    private int id_audi;
    private char sexoAnt;
    private String curpAnt;
    private String nomAnt;
    private String apePaAnt;
    private String apeMaAnt;
    private long telAnt;
    private Date fechaRegAnt;
    private double ingresoAnt;
    private char sexoNue;
    private String curpNue;
    private String nomNue;
    private String apePaNue;
    private String apeMaNue;
    private long telNue;
    private Date fechaRegNue;
    private double ingresoNue;
    private String usuario;
    private LocalDateTime modificado;
    private String accion;
    private int id_cliente;
    
    public Audi_ClientesDT(){

}

    public int getId_audi() {
        return id_audi;
    }

    public void setId_audi(int id_audi) {
        this.id_audi = id_audi;
    }

    public char getSexoAnt() {
        return sexoAnt;
    }

    public void setSexoAnt(char sexoAnt) {
        this.sexoAnt = sexoAnt;
    }

    public String getCurpAnt() {
        return curpAnt;
    }

    public void setCurpAnt(String curpAnt) {
        this.curpAnt = curpAnt;
    }

    public String getNomAnt() {
        return nomAnt;
    }

    public void setNomAnt(String nombreAnt) {
        this.nomAnt = nomAnt;
    }

    public String getApePaAnt() {
        return apePaAnt;
    }

    public void setApePaAnt(String apePaAnt) {
        this.apePaAnt = apePaAnt;
    }

    public String getApeMaAnt() {
        return apeMaAnt;
    }

    public void setApeMaAnt(String apeMaAnt) {
        this.apeMaAnt = apeMaAnt;
    }

    public long getTelAnt() {
        return telAnt;
    }

    public void setTelAnt(long telAnt) {
        this.telAnt = telAnt;
    }

    public Date getFechaRegAnt() {
        return fechaRegAnt;
    }

    public void setFechaRegAnt(Date fechaRegAnt) {
        this.fechaRegAnt = fechaRegAnt;
    }

    public double getIngresoAnt() {
        return ingresoAnt;
    }

    public void setIngresoAnt(double ingresoAnt) {
        this.ingresoAnt = ingresoAnt;
    }

    public char getSexoNue() {
        return sexoNue;
    }

    public void setSexoNue(char sexoNue) {
        this.sexoNue = sexoNue;
    }

    public String getCurpNue() {
        return curpNue;
    }

    public void setCurpNue(String curpNue) {
        this.curpNue = curpNue;
    }

    public String getNomNue() {
        return nomNue;
    }

    public void setNomNue(String nombreNue) {
        this.nomNue = nomNue;
    }

    public String getApePaNue() {
        return apePaNue;
    }

    public void setApePaNue(String apePaNue) {
        this.apePaNue = apePaNue;
    }

    public String getApeMaNue() {
        return apeMaNue;
    }

    public void setApeMaNue(String apeMaNue) {
        this.apeMaNue = apeMaNue;
    }

    public long getTelNue() {
        return telNue;
    }

    public void setTelNue(long telNue) {
        this.telNue = telNue;
    }

    public Date getFechaRegNue() {
        return fechaRegNue;
    }

    public void setFechaRegNue(Date fechaRegNue) {
        this.fechaRegNue = fechaRegNue;
    }

    public double getIngresoNue() {
        return ingresoNue;
    }

    public void setIngresoNue(double ingresoNue) {
        this.ingresoNue = ingresoNue;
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

    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }
    
    
}


