
package Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Gabriel Bibiano
 */
public class Conexao {

    public static Connection getConexao() throws ClassNotFoundException, SQLException {
        
        String DRIVER = "com.mysql.cj.jdbc.Driver";
        String URL = "jdbc:mysql://localhost:3306/projetojava"; 
        String USERNAME = "root"; 
        String PASSWORD = "Bibian@21"; 
        
        Class.forName(DRIVER);
        
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

}
