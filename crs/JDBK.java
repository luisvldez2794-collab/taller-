
package crs;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
public class JDBK {

    public static void main(String[] args) {

        // Datos de conexión
        String usuario = "root";
        String password = "";
        String url = "jdbc:mysql://localhost:3306/interpro";

        // Objetos JDBC
        Connection conexion = null;
        Statement statement = null;
        ResultSet rs = null;

        try {
            // Cargar Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Conectar a MySQL
            conexion = DriverManager.getConnection(url, usuario, password);

            System.out.println("Conexion exitosa");

            // Crear statement
            statement = conexion.createStatement();
            // INSERTAR DATOS
            String insertar = "INSERT INTO `usuario`(`id`, `noombre`, `correo`, `contraseña`, `rol`)"
                           + "VALUES (null,'mariacamila', 'mcamila@gmail.com', 'M655', 'auxiliar')";

            statement.executeUpdate(insertar);
            System.out.println("Registro insertado correctamente");

            String insertar2 = "INSERT INTO `usuario`(`id`, `noombre`, `correo`, `contraseña`, `rol`)"
                           + "VALUES (null,'maria elvira', 'melvira@gmail.com', 'E898', 'social')";

            statement.executeUpdate(insertar2);
            System.out.println("Registro insertado correctamente");

            // CONSULTAR DATOS
            String consulta = "SELECT * FROM usuario";
            rs = statement.executeQuery(consulta);
            System.out.println("Datos de la tabla usuario:");

            while (rs.next()) {

                int id = rs.getInt("id");
                String noombre = rs.getString("noombre");
                String correo = rs.getString("correo");
                String contraseña = rs. getString("contraseña");
                String rol = rs.getString("rol");

                System.out.println("id:  "+  id +"| Noombre: "+ noombre +"| correo:" + correo + " | contraseña:"+ contraseña +" | rol:"+ rol);

            }
        } catch (ClassNotFoundException ex) {

            Logger.getLogger(JDBK.class.getName())
                    .log(Level.SEVERE, null, ex);

        } catch (SQLException ex) {

            Logger.getLogger(JDBK.class.getName())
                    .log(Level.SEVERE, null, ex);
        } finally {

            // Cerrar ResultSet
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            // Cerrar Statement
            try {
                if (statement != null) {
                    statement.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            // Cerrar Conexion
            try {
                if (conexion != null) {
                    conexion.close();
                    System.out.println("Conexion cerrada");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}

