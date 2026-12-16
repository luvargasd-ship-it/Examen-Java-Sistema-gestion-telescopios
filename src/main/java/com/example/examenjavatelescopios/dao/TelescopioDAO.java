package com.example.examenjavatelescopios.dao;

import com.example.examenjavatelescopios.model.Telescopio;

import java.util.List;

public interface TelescopioDAO {
    List<Telescopio> listar();
    boolean agregar(Telescopio nuevo);
    boolean actualizar(Telescopio telescopio);
    boolean eliminar(String codigo);
    int contarPorMarca(int idMarca);
}
