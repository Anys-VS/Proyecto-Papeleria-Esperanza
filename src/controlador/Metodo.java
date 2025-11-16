// CRUD 

package controlador;

import bd.Conexion;
import modelo.Insumo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import modelo.Cliente;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DxJtR
 */
public class Metodo {

    public boolean agregarInsumo(Insumo ins) {

        try {

            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            String query = "INSERT INTO insumo(nombre,precio,stock) VALUES(?,?,?)";

            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, ins.getNombre());
            stmt.setInt(2, ins.getPrecio());
            stmt.setInt(3, ins.getStock());

            System.out.println("Insumo agregado exitosamente!!");

            stmt.executeUpdate();
            stmt.close();
            cnx.close();

            return true;

        } catch (SQLException e) {

            System.out.println("Error al agregar el insumo, error tipo: " + e.getMessage());
            return false;
        }

    }

    public boolean agregarCliente(Cliente clt) {

        try {

            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            String query = "INSERT INTO cliente(rutCliente,nombre,apPaterno,fecNac,direccion,telefono) VALUES(?,?,?,?,?,?)";

            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, clt.getRutCliente());
            stmt.setString(2, clt.getNombre());
            stmt.setString(3, clt.getApPaterno());
            stmt.setDate(4, new java.sql.Date(clt.getFecNac().getTime()));
            stmt.setString(5, clt.getDireccion());
            stmt.setInt(6, clt.getTelefono());

            System.out.println("Cliente agregado exitosamente!!");

            stmt.executeUpdate();
            stmt.close();
            cnx.close();

            return true;

        } catch (SQLException e) {

            System.out.println("Error al agregar el cliente, error tipo: " + e.getMessage());
            return false;
        }

    }

    public boolean validarCliente(Cliente clt, String rutCliente) {

        try {

            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            String query = "SELECT * FROM cliente WHERE rutCliente = ?";

            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, rutCliente);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                System.out.println("El cliente con rut " + clt.getRutCliente() + " ya está registrado");
                
                rs.close();
                stmt.close();
                cnx.close();
                return false;
                
            } else {

                agregarCliente(clt);

            }

            rs.close();
            stmt.close();
            cnx.close();

            return true;

        } catch (SQLException e) {
            System.out.println("Error al registrar cliente: " + e.getMessage());

        }
        return false;
    }
    
    public boolean validarInsumo(Insumo ins) {

        try {

            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            String query = "SELECT * FROM insumo WHERE idInsumo = ?";

            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setInt(1, ins.getIdInsumo());

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                System.out.println("El insumo con su ID " + ins.getIdInsumo()+ " ya está registrado");

            } else {

                agregarInsumo(ins);

            }

            rs.close();
            stmt.close();
            cnx.close();

            return true;

        } catch (SQLException e) {
            System.out.println("Error al registrar insumo, error tipo: " + e.getMessage());

        }
        return false;
    }

    public boolean actualizarCliente(Cliente clt) {

        try {

            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            String query = "UPDATE cliente SET nombre = ?, apPaterno = ?, fecNac = ?, direccion = ?, telefono = ? WHERE rutCliente = ?";

            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, clt.getNombre());
            stmt.setString(2, clt.getApPaterno());
            stmt.setDate(3, new java.sql.Date(clt.getFecNac().getTime()));
            stmt.setString(4, clt.getDireccion());
            stmt.setInt(5, clt.getTelefono());
            stmt.setString(6, clt.getRutCliente());

            System.out.println("Cliente actualizado con exito!!");

            stmt.executeUpdate();
            stmt.close();
            cnx.close();

            return true;

        } catch (SQLException e) {

            System.out.println("Error al actualizar cliente, error tipo: " + e.getMessage());
            return false;
        }

    }
    
    public boolean actualizarInsumo(Insumo ins) {

        try {

            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            String query = "UPDATE insumo SET nombre = ?, precio = ?, stock = ? WHERE idInsumo = ?";

            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, ins.getNombre());
            stmt.setInt(2, ins.getPrecio());
            stmt.setInt(3, ins.getStock());
            stmt.setInt(4, ins.getIdInsumo());
            

            System.out.println("Insumo actualizado con exito!!");

            stmt.executeUpdate();
            stmt.close();
            cnx.close();

            return true;

        } catch (SQLException e) {

            System.out.println("Error al actualizar insumo, error tipo: " + e.getMessage());
            return false;
        }

    }
    
    

    public boolean eliminarCliente(String rut) {

        try {

            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            String query = "DELETE FROM cliente WHERE rutCliente = ?";

            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, rut);

            System.out.println("Cliente eliminado con exito!!");

            stmt.executeUpdate();
            stmt.close();
            cnx.close();

            return true;

        } catch (SQLException e) {

            System.out.println("Error al eliminar el cliente, error tipo: " + e.getMessage());
            return false;
        }

    }
    
    public boolean eliminarInsumo(int id) {

        try {

            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            String query = "DELETE FROM insumo WHERE idInsumo = ?";

            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setInt(1, id);

            System.out.println("Insumo eliminado con exito!!");

            stmt.executeUpdate();
            stmt.close();
            cnx.close();

            return true;

        } catch (SQLException e) {

            System.out.println("Error al eliminar el insumo, error tipo: " + e.getMessage());
            return false;
        }

    }

    public List<Cliente> listaClientes() {

        List<Cliente> lista = new ArrayList<>();

        try {

            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            String query = "SELECT * FROM cliente ORDER BY apPaterno";

            PreparedStatement stmt = cnx.prepareStatement(query);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Cliente clt = new Cliente();
                clt.setRutCliente(rs.getString("rutCliente"));
                clt.setNombre(rs.getString("nombre"));
                clt.setApPaterno(rs.getString("apPaterno"));
                clt.setFecNac(rs.getDate("fecNac"));
                clt.setDireccion(rs.getString("direccion"));
                clt.setTelefono(rs.getInt("telefono"));

                lista.add(clt);

            }

            rs.close();
            stmt.close();
            cnx.close();

        } catch (SQLException e) {

            System.out.println("Error al listar los clientes, error tipo: " + e.getMessage());

        }
        return lista;

    }
    
    public List<Insumo> listaInsumos() {

        List<Insumo> lista2 = new ArrayList<>();

        try {

            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            String query = "SELECT * FROM insumo";

            PreparedStatement stmt = cnx.prepareStatement(query);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Insumo ins = new Insumo();
                ins.setIdInsumo(rs.getInt("idInsumo"));
                ins.setNombre(rs.getString("nombre"));
                ins.setPrecio(rs.getInt("precio"));
                ins.setStock(rs.getInt("stock"));

                lista2.add(ins);

            }

            rs.close();
            stmt.close();
            cnx.close();

        } catch (SQLException e) {

            System.out.println("Error al listar los insumos, error tipo: " + e.getMessage());

        }
        return lista2;

    }

}
