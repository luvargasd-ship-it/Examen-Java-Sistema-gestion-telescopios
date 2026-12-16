package com.example.examenjavatelescopios.model;

public abstract class Telescopio implements EquipoOptico {

    private final String codigo;
    private String nombreProducto;
    private String modeloTipo;
    private double aberturaMm;
    private double longitudFocalMm;
    private String ocular;
    private double precioBase;
    private boolean incluyePrisma;
    private boolean incluyeTripode;
    private boolean incluyeLentes;
    private String estado;
    private Marca marca;
    protected String tipo;

    public Telescopio(String codigo, String nombreProducto, String modeloTipo, double aberturaMm, double longitudFocalMm, String ocular, double precioBase, boolean incluyePrisma, boolean incluyeTripode, boolean incluyeLentes, String estado, Marca marca) {
        if (codigo == null || !codigo.matches("TEL-\\d{4}")) {
            throw new IllegalArgumentException("El código debe tener formato TEL-0000!.");
        }
        this.codigo = codigo;
        setNombreProducto(nombreProducto);
        setModeloTipo(modeloTipo);
        setAberturaMm(aberturaMm);
        setLongitudFocal(longitudFocalMm);
        setOcular(ocular);
        setPrecioBase(precioBase);
        this.incluyePrisma = incluyePrisma;
        this.incluyeTripode = incluyeTripode;
        this.incluyeLentes = incluyeLentes;
        this.estado = (estado == null) ? EstadoTelescopio.DISPONIBLE : estado;
        setMarca(marca);
    }

    @Override
    public double calcularRelacionFocal() {
        return Math.round((longitudFocalMm / aberturaMm) * 100.0) / 100.0;
    }

    public String getTipo() {
        return tipo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public String getModeloTipo() {
        return modeloTipo;
    }

    public double getAberturaMm() {
        return aberturaMm;
    }

    public double getLongitudFocalMm() {
        return longitudFocalMm;
    }

    public String getOcular() {
        return ocular;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public boolean isIncluyePrisma() {
        return incluyePrisma;
    }

    public boolean isIncluyeTripode() {
        return incluyeTripode;
    }

    public boolean isIncluyeLentes() {
        return incluyeLentes;
    }

    public String getEstado() {
        return estado;
    }

    public Marca getMarca() {
        return marca;
    }

    public final void setNombreProducto(String nombreProducto) {
        if (nombreProducto == null || nombreProducto.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacio.");
        }
        this.nombreProducto = nombreProducto;
    }

    public final void setModeloTipo(String modeloTipo) {
        if (modeloTipo == null || modeloTipo.isBlank()) {
            throw new IllegalArgumentException("Modelo no puede estar vacio.");
        }
        this.modeloTipo = modeloTipo;
    }

    public final void setAberturaMm(double aberturaMm) {
        if (aberturaMm <= 0) {
            throw new IllegalArgumentException("La abertura debe ser mayor a cero!.");
        }
        this.aberturaMm = aberturaMm;
    }

    public void setLongitudFocal (double longitudFocalMm) {
        if (longitudFocalMm <= 0) {
            throw new IllegalArgumentException("La longitud focal debe ser mayor a cero!");
        }
        this.longitudFocalMm = longitudFocalMm;
    }

    public void setOcular (String ocular) {
        if (ocular == null || ocular.isBlank()) {
            throw new IllegalArgumentException("Ocular no puede estar vacío!");
        }
        this.ocular = ocular;
    }

    public void setPrecioBase (double precioBase) {
        if (precioBase <= 0) {
            throw new IllegalArgumentException("El precio base debe ser mayor a cero!.");
        }
        this.precioBase = precioBase;
    }

    public final void setMarca (Marca marca) {
        if (marca == null) {
            throw new IllegalArgumentException("Debe seleccionar una marca!.");
        }
        this.marca = marca;
    }

    public void setIncluyePrisma(boolean IncluyePrisma) {
        this.incluyePrisma = incluyePrisma; }

    public void setIncluyeTripode(boolean incluyeTripode) {
        this.incluyeTripode = incluyeTripode;
    }

    public void setIncluyeLentes(boolean incluyeLentes) {
        this.incluyeLentes = incluyeLentes;
    }

    public final void setEstado(String estado) {
        if (estado == null || estado.isBlank()) {
        this.estado = EstadoTelescopio.DISPONIBLE;
        return;
    }
        if (!EstadoTelescopio.esValido(estado)){
            throw new IllegalArgumentException("Estado no válido");
        }
        this.estado = estado;
    }
    public void avanzarEstado() {
        this.estado = EstadoTelescopio.obtenerSiguiente(this.estado);
    }
}