package com.example.examenjavatelescopios.repository;

import com.example.examenjavatelescopios.dao.MarcaDAO;
import com.example.examenjavatelescopios.dao.MarcaDAOMySQL;
import com.example.examenjavatelescopios.dao.TelescopioDAO;
import com.example.examenjavatelescopios.dao.TelescopioDaoMySQL;
import com.example.examenjavatelescopios.model.Marca;
import com.example.examenjavatelescopios.model.Telescopio;

import java.util.List;

public class TelescopioRepository {

    private TelescopioDAO telescopioDAO;
    private MarcaDAO marcaDAO;

    public TelescopioRepository() {
        this.telescopioDAO = new TelescopioDaoMySQL();
        this.marcaDAO = new MarcaDAOMySQL();
        }

        public List<Telescopio> listarTelescopio() {
        return telescopioDAO.listar();
    }

    public List<Marca> listarMarcas() {
        return marcaDAO.listar();
    }

    public boolean agregar (Telescopio nuevo) {
        if (nuevo == null || nuevo.getMarca() == null) {
            throw new IllegalArgumentException("Debes seleccionar una marca para el telescopio.");
        }
        int cantidadPorMarca = telescopioDAO.contarPorMarca(nuevo.getMarca().getId());
        if (cantidadPorMarca >= 5) {
            throw new IllegalArgumentException("La marca " + nuevo.getMarca().getNombre() + "ya tiene el máximo permitido de 5 telescopios.");
        }

        return telescopioDAO.agregar(nuevo);
    }

    public boolean actualizar(Telescopio telescopio) {
        return telescopioDAO.actualizar(telescopio);
    }

    public boolean eliminar(String codigo) {
        return telescopioDAO.eliminar(codigo);
    }

    public double calcularValorTotal (List<Telescopio> lista){
        double total = 0;
        for (Telescopio item : lista) {
            total = total + item.calcularPrecioFinal();
        }
        return total;
    }
}


