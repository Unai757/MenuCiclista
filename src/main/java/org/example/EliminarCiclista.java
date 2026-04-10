package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EliminarCiclista {
    public static void eliminar(int id) {
        int filasBorradas;
        try (Connection conn = DriverManager.getConnection(
                DBConfig.getUrl(),
                DBConfig.getUser(),
                DBConfig.getPassword())) {

            conn.setAutoCommit(false);
            try {
                try (PreparedStatement ps = conn.prepareStatement("DELETE FROM PARTICIPACION WHERE ID_CICLISTA = ?")) {
                    ps.setInt(1, id);
                    ps.executeUpdate();
                }
                try (PreparedStatement psCiclista = conn.prepareStatement("DELETE FROM CICLISTA WHERE ID_CICLISTA = ?")) {
                    psCiclista.setInt(1, id);
                    filasBorradas = psCiclista.executeUpdate();
                }
                //Comprobamos que si se hay filasBorradas que no ha habido error y que se ha podido eliminar a los ciclistas
                if (filasBorradas > 0) {
                    System.out.println("Eliminando ciclista!");
                    conn.commit();
                    System.out.println("Ciclista eliminado!");
                    //Ponemos aquí que si no a eliminando ninguna fila ponemos que no se puede eliminar, ya que no existe y se hace rollback.
                } else {
                    System.out.println("No se puede eliminar ciclista, ya que no existe!");
                    conn.rollback();
                }

//Hacemos que haga otro catch por si acaso hay otros errores
            } catch (SQLException e) {
                conn.rollback();
                throw new RuntimeException(e);
            }
            //Ponemos que vuelva a hacer autocommit
            finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
