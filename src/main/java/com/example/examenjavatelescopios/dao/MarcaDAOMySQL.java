package com.example.examenjavatelescopios.dao;

import com.example.examenjavatelescopios.model.Marca;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MarcaDAOMySQL implements MarcaDAO {

    @Override
    public List<Marca> listar() {
        List<Marca> marcas = new ArrayList<>();
        String sql = "SELECT id_marca, nombre, pais FROM marca ORDER BY nombre";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                marcas.add(new Marca(
                        rs.getInt("id_marca"),
                        rs.getString("nombre"),
                        rs.getString("pais")
                ));
            }
        } catch (Exception e) {
            System.out.println("Error al listar marcas: " + e);
        }
        return marcas;
    }}
