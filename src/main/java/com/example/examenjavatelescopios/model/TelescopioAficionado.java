package com.example.examenjavatelescopios.model;

public class TelescopioAficionado extends Telescopio implements EquipoOptico{

    private int cantidadOculares;
    private double pesoKg;

    public TelescopioAficionado(String codigo, String nombreProducto, String modeloTipo, double aberturaMm, double longitudFocalMm, String ocular, double precioBase, boolean incluyePrisma, boolean incluyeTripode, boolean incluyeLentes, EstadoTelescopio estado, Marca marca, int cantidadOculares, double pesoKg) {
        super(codigo, nombreProducto, modeloTipo, aberturaMm, longitudFocalMm, ocular, precioBase, incluyePrisma, incluyeTripode, incluyeLentes, estado.toString(), marca);
        setCantidadOculares (cantidadOculares);
        setPesoKg (pesoKg);
        tipo = "AFICIONADO";
    }

    public int getCantidadOculares (){
        return cantidadOculares;
    }

    public final void setCantidadOculares (int cantidadOculares) {
        if (cantidadOculares < 1 || cantidadOculares > 5) {
            throw new IllegalArgumentException("Cantidad de oculares debe estar entre 1 y 5.");
        }
        this.cantidadOculares = cantidadOculares;
    }

    public double getPesoKg () {
        return pesoKg;
    }

    public final void setPesoKg (double pesoKg) {
        if (pesoKg < 1.0 || pesoKg > 40.0) {
            throw new IllegalArgumentException("El Peso debe estar entre 1.0 y 40.0 kg!.");
        }
        this.pesoKg = pesoKg;
    }



    @Override
    public double calcularPrecioFinal () {
        return getPrecioBase() + (cantidadOculares * 15000) + (isIncluyeTripode() ? 25000 : 0);
    }

    @Override
    public String obtenerResumen(){
        return "Aficionado" + getNombreProducto() + " (f/" + calcularRelacionFocal() + ")";
    }
}
