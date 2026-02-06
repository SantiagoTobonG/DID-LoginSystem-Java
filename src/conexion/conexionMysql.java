/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import com.mysql.jdbc.Connection;
import java.sql.DriverManager;

/**
 *
 * @author santi
 */
public class conexionMysql {
    Connection cn;
    
        public Connection conectar(){
            try {
                Class.forName("com.mysql.jdbc.Driver");
                cn=(Connection) DriverManager.getConnection("jdbc:mysql://localhost/login_did","root","");
                        System.out.println("CONECTADO");
            } catch (Exception e) {
                System.out.println("ERROR DE CONEXION BD"+e);
            }
            return cn;
        }
    
}
