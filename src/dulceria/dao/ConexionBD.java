package dulceria.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author LENOVO
 */
public class ConexionBD {
    protected Connection conn;
    
    protected void cerrar(PreparedStatement stm)throws Exception{
        stm.close(); 
    }
    
    protected void cerrar(ResultSet rst)throws Exception{
        rst.close(); 
    }

    public ConexionBD() {
        String driver = "org.mariadb.jdbc.Driver";//driver mariadb versiones 10.10 en adelante
        String user ="Estephany";
        String pwd="1234";//contraseña del mariadb
        String bd = "Dulceria1";//Base de datos a la que me conecto
        String url = "jdbc:mariadb://localhost:3306/Dulceria1";
        //String driver ="com.mysql.jdbc.Driver";
        //"org.mariadb.jdbc.Driver";
        //String url = "jdbc:mysql://localhost:3306/"+bd;
        //"jdbc:mariadb://localhost:3306/"+bd;
        try {
            Class.forName(driver);
            conn = DriverManager.getConnection(url, user, pwd);
            System.out.println("Conexión exitosa");
        } catch(SQLException e){
            System.out.println(e);
        } catch(ClassNotFoundException e){
            System.out.println(e);            
        }
    } 
    
    //metodo para generar numeros en fechas
    public Object[] numeros(int inicio, int fin){
        Object[] num = new Object[(fin - inicio + 1)];
        int y = 0;
        for(int x = inicio; x <= fin; x++){
            num[y] = x;
            y++;
        }
        return num;
    }
}
