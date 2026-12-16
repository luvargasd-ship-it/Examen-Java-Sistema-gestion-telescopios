package com.example.examenjavatelescopios.dao;

import com.example.examenjavatelescopios.model.Marca;
import com.example.examenjavatelescopios.model.Telescopio;
import com.example.examenjavatelescopios.model.TelescopioAficionado;
import com.example.examenjavatelescopios.model.TelescopioProfesional;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TelescopioDaoMySQL implements TelescopioDAO {

    @Override
    public List<Telescopio> listar() {
        List<Telescopio> telescopios = new ArrayList<>();
        String sql = "SELECT * FROM telescopio";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int idMarca = rs.getInt("id_marca");
                Marca marca = buscarMarcaPorId(idMarca);

                String codigo = rs.getString("codigo");
                String nombre = rs.getString("nombre_producto");
                String modelo = rs.getString("modelo_tipo");
                double abertura = rs.getDouble("abertura_mm");
                double focal = rs.getDouble("longitud_focal_mm");
                String ocular = rs.getString("ocular");
                double precio = rs.getDouble("precio_base");
                boolean prisma = rs.getBoolean("incluye_prisma");
                boolean tripode = rs.getBoolean("incluye_tripode");
                boolean lentes = rs.getBoolean("incluye_lentes");
                String estado = rs.getString("estado");
                String tipo = rs.getString("tipo_telescopio");

                if (tipo.equalsIgnoreCase("AFICIONADO")) {
                    int cantOculares = rs.getInt("cantidad_oculares");
                    double peso = rs.getDouble("peso_kg");
                    telescopios.add(new TelescopioAficionado(
                            codigo, nombre, modelo, abertura, focal, ocular,
                            precio, prisma, tripode, lentes, estado, marca,
                            cantOculares, peso
                    ));
                } else {
                    boolean seguimiento = rs.getBoolean("sistema_seguimiento");
                    double carga = rs.getDouble("capacidad_carga_kg");
                    telescopios.add(new TelescopioProfesional(
                            codigo, nombre, modelo, abertura, focal, ocular,
                            precio, prisma, tripode, lentes, estado, marca,
                            seguimiento, carga
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al listar telescopios: " + e.getMessage());
        }

        return telescopios;
    }

    @Override
    public boolean agregar(Telescopio nuevo) {
        String sql = "INSERT INTO telescopio (codigo, nombre_producto, modelo_tipo, abertura_mm, longitud_focal_mm, "
                + "ocular, precio_base, incluye_prisma, incluye_tripode, incluye_lentes, estado, id_marca, "
                + "tipo_telescopio, cantidad_oculares, peso_kg, sistema_seguimiento, capacidad_carga_kg) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevo.getCodigo());
            ps.setString(2, nuevo.getNombreProducto());
            ps.setString(3, nuevo.getModeloTipo());
            ps.setDouble(4, nuevo.getAberturaMm());
            ps.setDouble(5, nuevo.getLongitudFocalMm());
            ps.setString(6, nuevo.getOcular());
            ps.setDouble(7, nuevo.getPrecioBase());
            ps.setBoolean(8, nuevo.isIncluyePrisma());
            ps.setBoolean(9, nuevo.isIncluyeTripode());
            ps.setBoolean(10, nuevo.isIncluyeLentes());
            ps.setString(11, nuevo.getEstado());
            ps.setInt(12, nuevo.getMarca().getId());

            if (nuevo instanceof TelescopioAficionado) {
                TelescopioAficionado aficionado = (TelescopioAficionado) nuevo;
                ps.setString(13, "AFICIONADO");
                ps.setInt(14, aficionado.getCantidadOculares());
                ps.setDouble(15, aficionado.getPesoKg());
                ps.setObject(16, null);
                ps.setObject(17, null);
            } else {
                TelescopioProfesional profesional = (TelescopioProfesional) nuevo;
                ps.setString(13, "PROFESIONAL");
                ps.setObject(14, null);
                ps.setObject(15, null);
                ps.setBoolean(16, profesional.isSistemaSeguimiento());
                ps.setDouble(17, profesional.getCapacidadCargaKg());
            }

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (Exception e) {
            throw new RuntimeException("Error al agregar telescopio: " + e.getMessage());
        }
    }

    @Override
    public boolean actualizar(Telescopio telescopio) {
        String sql = "UPDATE telescopio SET nombre_producto=?, modelo_tipo=?, estado=? WHERE codigo=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, telescopio.getNombreProducto());
            ps.setString(2, telescopio.getModeloTipo());
            ps.setString(3, telescopio.getEstado());
            ps.setString(4, telescopio.getCodigo());

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar telescopio: " + e.getMessage());
        }
    }

    @Override
    public boolean eliminar(String codigo) {
        String sql = "DELETE FROM telescopio WHERE codigo = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar telescopio: " + e.getMessage());
        }
    }

    @Override
    public int contarPorMarca(int idMarca) {
        String sql = "SELECT COUNT(*) FROM telescopio WHERE id_marca = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idMarca);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Error al contar por marca: " + e.getMessage());
        }

        return 0;
    }

    private Marca buscarMarcaPorId(int idMarca) {
        String sql = "SELECT * FROM marca WHERE id_marca = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idMarca);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String nombre = rs.getString("nombre");
                String pais = rs.getString("pais");
                return new Marca(idMarca, nombre, pais);
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar marca: " + e.getMessage());
        }

        return null;
    }
}