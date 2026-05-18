package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ClienteDAO {

    public void insertar(String nombre, String correo) {

        String sql = "INSERT INTO cliente(nombre, correo) VALUES (?, ?)";

        try {
            Connection con = ConexionBD.conectar();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setString(2, correo);

            ps.executeUpdate();

            System.out.println("Cliente insertado");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void listar() {

        String sql = "SELECT * FROM cliente";

        try {
            Connection con = ConexionBD.conectar();
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Correo: " + rs.getString("correo"));
                System.out.println("-------------------");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void actualizar(int id, String nombre) {

        String sql = "UPDATE cliente SET nombre=? WHERE id=?";

        try {
            Connection con = ConexionBD.conectar();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Cliente actualizado");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void eliminar(int id) {

        String sql = "DELETE FROM cliente WHERE id=?";

        try {
            Connection con = ConexionBD.conectar();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Cliente eliminado");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}