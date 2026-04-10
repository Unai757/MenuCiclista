package org.example;

import java.sql.*;

public class ActualizarCiclista {
    public static void actualizar(int idCiclista, int edad, int idEquipo) {
        try (Connection conn = DriverManager.getConnection(DBConfig.getUrl(), DBConfig.getUser(), DBConfig.getPassword())) {
            String sql = "SELECT id_ciclista FROM ciclista WHERE id_ciclista = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, idCiclista);

//Utilizamos return para que salga del if y continue, para asi no poner demasiados ifs y elses
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        System.out.println("No existe ciclista con el ID: " + idCiclista);
                        return;
                    }
                }
            }

            String sqlEquipo = "SELECT id_equipo FROM equipo WHERE id_equipo = ?";
            try (PreparedStatement psequipo = conn.prepareStatement(sqlEquipo)) {

                psequipo.setInt(1, idEquipo);


                try (ResultSet rs = psequipo.executeQuery()) {
                    if (!rs.next()) {
                        System.out.println("No existe ciclista con el ID: " + idEquipo);
                        return;
                    }
                }
            }
            //Hacemos la consulta para actualizar el ciclista
            String sqlupdate = "UPDATE ciclista SET edad = ?, id_equipo = ? WHERE id_ciclista = ?";

            //Creamos el preparedstatement para que actualice los datos del ciclista

            try (PreparedStatement psUpdate = conn.prepareStatement(sqlupdate)) {
                psUpdate.setInt(1, edad);
                psUpdate.setInt(2, idEquipo);
                psUpdate.setInt(3, idCiclista);
                psUpdate.executeUpdate();
                System.out.println("Ciclista actualizado!");
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
