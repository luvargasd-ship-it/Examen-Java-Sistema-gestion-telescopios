package com.example.examenjavatelescopios.model;

public class TelescopioProfesional extends Telescopio implements EquipoOptico{

    private boolean sistemaSeguimiento;
    private double capacidadCargaKg;

    public TelescopioProfesional(String codigo, String nombreProducto, String modeloTipo, double aberturaMm, double longitudFocalMm, String ocular, double precioBase, boolean incluyePrisma, boolean incluyeTripode, boolean incluyeLentes, EstadoTelescopio estado, Marca marca, boolean sistemaSeguimiento, double capacidadCargaKg) {
        super(codigo, nombreProducto, modeloTipo, aberturaMm, longitudFocalMm, ocular, precioBase, incluyePrisma, incluyeTripode, incluyeLentes, estado.toString(), marca);
        this.sistemaSeguimiento = sistemaSeguimiento;
        setCapacidadCargaKg (capacidadCargaKg);
        tipo = "PROFESIONAL";
    }

    public boolean isSistemaSeguimiento() {
         return sistemaSeguimiento;
    }
    public void setSistemaSeguimiento(boolean sistemaSeguimiento){
        this.sistemaSeguimiento = sistemaSeguimiento;
    }

    public double getCapacidadCargaKg(){
        return capacidadCargaKg;
    }

    public final void setCapacidadCargaKg(double capacidadCargaKg) {
        if (capacidadCargaKg < 10.0 || capacidadCargaKg > 200.0) {
            throw new IllegalArgumentException("Capacidad de carga debe estar entre 10.0 y 200.0 kg!");
        }
        this.capacidadCargaKg = capacidadCargaKg;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() + (sistemaSeguimiento ? 150000 : 0) + (capacidadCargaKg * 2000);
    }

    @Override
    public String obtenerResumen() {
        return "Profesional" + getNombreProducto() + "(f/" + calcularRelacionFocal() + ")";
    }
}
