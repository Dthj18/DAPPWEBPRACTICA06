package org.uv;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {

    public boolean insertar(Empleado emp) {
        String sql = "INSERT INTO empleados (nombre, direccion, telefono) VALUES (?, ?, ?)";
        try (Connection con = CDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getDireccion());
            ps.setString(3, emp.getTelefono());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al insertar empleado: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Empleado emp) {
        String sql = "UPDATE empleados SET nombre=?, direccion=?, telefono=? WHERE clave=?";
        try (Connection con = CDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getDireccion());
            ps.setString(3, emp.getTelefono());
            ps.setLong(4, emp.getClave());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al actualizar empleado: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(Long clave) {
        String sql = "DELETE FROM empleados WHERE clave=?";
        try (Connection con = CDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, clave);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al eliminar empleado: " + e.getMessage());
            return false;
        }
    }

    public Empleado buscarPorClave(Long clave) {
        String sql = "SELECT * FROM empleados WHERE clave=?";
        Empleado emp = null;
        try (Connection con = CDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, clave);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                emp = new Empleado();
                emp.setClave(rs.getLong("clave"));
                emp.setNombre(rs.getString("nombre"));
                emp.setDireccion(rs.getString("direccion"));
                emp.setTelefono(rs.getString("telefono"));
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar empleado: " + e.getMessage());
        }
        return emp;
    }

    public List<Empleado> listarTodos() {
        String sql = "SELECT * FROM empleados";
        List<Empleado> lista = new ArrayList<>();
        try (Connection con = CDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Empleado emp = new Empleado();
                emp.setClave(rs.getLong("clave"));
                emp.setNombre(rs.getString("nombre"));
                emp.setDireccion(rs.getString("direccion"));
                emp.setTelefono(rs.getString("telefono"));
                lista.add(emp);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar empleados: " + e.getMessage());
        }
        return lista;
    }
}
