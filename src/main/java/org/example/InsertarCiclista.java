package org.example;

import java.sql.*;

public class InsertarCiclista {
    public static void insertar(String nombre, String nacionalidad, int edad, int id_equipo ){
        String sql = "SELECT MAX(ID_CICLISTA) AS max_id FROM ciclista";
        int id=0;
        try (Connection conn = DriverManager.getConnection(
                DBConfig.getUrl(),
                DBConfig.getUser(),
                DBConfig.getPassword())) {
            try(ResultSet rs = conn.createStatement().executeQuery(sql)){
                //Ponemos esto para que ponga el id maximo +1 al ciclista que queramos insertar automáticamente
                if (rs.next()) {
                    id = rs.getInt("max_id")+1;
                }
            }
            //Creamos el sql para insertar el ciclista con todos sus datos y el id

            String insertarsql = "INSERT INTO ciclista (ID_CICLISTA, NOMBRE, NACIONALIDAD,EDAD,ID_EQUIPO) VALUES (?,?,?,?,?)";
            try(PreparedStatement ps = conn.prepareStatement(insertarsql)) {
                ps.setInt(1, id);
                ps.setString(2, nombre);
                ps.setString(3, nacionalidad);
                ps.setInt(4, edad);
                ps.setInt(5, id_equipo);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
