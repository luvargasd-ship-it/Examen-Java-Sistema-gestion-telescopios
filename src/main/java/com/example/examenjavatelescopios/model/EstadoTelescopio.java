package com.example.examenjavatelescopios.model;

public class EstadoTelescopio {

    public static final String DISPONIBLE = "Disponible";
    public static final String RESERVADO = "Reservado";
    public static final String EN_REVISION = "En revisión";
    public static final String RETIRADO = "Retirado";

    public static boolean esValido(String estado) {
        if (estado == null) {
            return false;
        }
        return estado.equals(DISPONIBLE) || estado.equals(RESERVADO) || estado.equals(EN_REVISION) || estado.equals(RETIRADO);
    }

    public static String obtenerSiguiente (String estadoActual) {
        if (DISPONIBLE.equals(estadoActual)) {
            return RESERVADO;
        }else if (RESERVADO.equals(estadoActual)) {
            return EN_REVISION;
        }else if (EN_REVISION.equals(estadoActual)){
            return RETIRADO;
        }
        return RETIRADO;
    }

}
