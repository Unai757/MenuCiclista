package org.example;

import java.sql.*;

public class MostrarCiclistas {
    public static void mostrar() {

        String sql = "SELECT CICLISTA.ID_Ciclista AS ciclista_id,CICLISTA.NOMBRE as ciclista_nombre, CICLISTA.NACIONALIDAD AS nacionalidad, " +
                "CICLISTA.EDAD AS EDAD,EQUIPO.NOMBRE as equipo_nombre " +
                "FROM CICLISTA JOIN EQUIPO USING (ID_EQUIPO) ";

        try (Connection conn = DriverManager.getConnection(
                DBConfig.getUrl(),
                DBConfig.getUser(),
                DBConfig.getPassword());
             //Ponemos aqui el preparedstatement y resultset en el try with resources para que se cierren automaticamente


             PreparedStatement pstmt = conn.prepareStatement(sql)) {


            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("--- CICLISTAS ---");
                while (rs.next()) {
                    int id = rs.getInt("ciclista_id");
                    String ciclista = rs.getString("ciclista_nombre");
                    String nacionalidad = rs.getString("nacionalidad");
                    int edad = rs.getInt("edad");
                    String equipo = rs.getString("equipo_nombre");

                    System.out.println(id + " - " + ciclista + " - " + nacionalidad + " - " + edad + " - " + equipo);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
