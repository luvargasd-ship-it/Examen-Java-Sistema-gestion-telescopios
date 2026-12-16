package com.example.examenjavatelescopios.controller;

import com.example.examenjavatelescopios.model.*;
import com.example.examenjavatelescopios.repository.TelescopioRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;
import java.util.Optional;

public class TelescopiosController {

    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtModelo;
    @FXML private ComboBox<Marca> cmbMarca;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private TextField txtAbertura;
    @FXML private TextField txtFocal;
    @FXML private TextField txtOcular;
    @FXML private TextField txtPrecio;
    @FXML private CheckBox chkPrisma;
    @FXML private CheckBox chkTripode;
    @FXML private CheckBox chkLentes;

    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtCantOculares;
    @FXML private TextField txtPeso;
    @FXML private CheckBox chkSeguimiento;
    @FXML private TextField txtCapacidadCarga;

    @FXML private Label lblTotalCantidad;
    @FXML private Label lblValorTotal;
    @FXML private TextField txtBuscar;

    @FXML private TableView<Telescopio> tblTelescopios;
    @FXML private TableColumn<Telescopio, String> colCodigo;
    @FXML private TableColumn<Telescopio, String> colNombre;
    @FXML private TableColumn<Telescopio, String> colModelo;
    @FXML private TableColumn<Telescopio, String> colMarca;
    @FXML private TableColumn<Telescopio, String> colTipo;
    @FXML private TableColumn<Telescopio, String> colEstado;
    @FXML private TableColumn<Telescopio, String> colRelacionFocal;
    @FXML private TableColumn<Telescopio, String> colPrecioFinal;

    private final TelescopioRepository repository = new TelescopioRepository();
    private final ObservableList<Telescopio> listaObservable = FXCollections.observableArrayList();
    private FilteredList<Telescopio> listaFiltrada;

    @FXML
    public void initialize() {
        configurarTabla();
        configurarFiltro();
        cargarCombos();
        cargarDatos();

        cmbTipo.setOnAction(evento -> actualizarCamposSegunTipo());

        tblTelescopios.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                mostrarEnFormulario(seleccionado);
            }
        });
    }

    private void configurarTabla() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombreProducto"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modeloTipo"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        colMarca.setCellValueFactory(celda ->
                new SimpleStringProperty(celda.getValue().getMarca().getNombre()));

        colTipo.setCellValueFactory(celda -> {
            if (celda.getValue() instanceof TelescopioAficionado) {
                return new SimpleStringProperty("Aficionado");
            }
            return new SimpleStringProperty("Profesional");
        });

        colRelacionFocal.setCellValueFactory(celda ->
                new SimpleStringProperty("f/" + celda.getValue().calcularRelacionFocal()));

        colPrecioFinal.setCellValueFactory(celda ->
                new SimpleStringProperty(String.format("$%.0f", celda.getValue().calcularPrecioFinal())));
    }

    private void configurarFiltro() {
        listaFiltrada = new FilteredList<>(listaObservable, t -> true);

        txtBuscar.textProperty().addListener((obs, anterior, nuevoTexto) -> {
            String filtro = (nuevoTexto == null) ? "" : nuevoTexto.trim().toLowerCase();

            listaFiltrada.setPredicate(t -> {
                if (filtro.isEmpty()) {
                    return true;
                }
                String tipo = (t instanceof TelescopioAficionado) ? "aficionado" : "profesional";
                String marca = (t.getMarca() != null && t.getMarca().getNombre() != null)
                        ? t.getMarca().getNombre().toLowerCase() : "";

                return (t.getCodigo() != null && t.getCodigo().toLowerCase().contains(filtro))
                        || (t.getNombreProducto() != null && t.getNombreProducto().toLowerCase().contains(filtro))
                        || (t.getModeloTipo() != null && t.getModeloTipo().toLowerCase().contains(filtro))
                        || marca.contains(filtro)
                        || tipo.contains(filtro)
                        || (t.getEstado() != null && t.getEstado().toLowerCase().contains(filtro));
            });
        });

        SortedList<Telescopio> listaOrdenada = new SortedList<>(listaFiltrada);
        listaOrdenada.comparatorProperty().bind(tblTelescopios.comparatorProperty());
        tblTelescopios.setItems(listaOrdenada);
    }

    private void cargarCombos() {
        cmbMarca.setItems(FXCollections.observableArrayList(repository.listarMarcas()));

        cmbEstado.setItems(FXCollections.observableArrayList(
                EstadoTelescopio.DISPONIBLE,
                EstadoTelescopio.RESERVADO,
                EstadoTelescopio.EN_REVISION,
                EstadoTelescopio.RETIRADO
        ));
        cmbEstado.getSelectionModel().selectFirst();

        cmbTipo.setItems(FXCollections.observableArrayList("AFICIONADO", "PROFESIONAL"));
        cmbTipo.getSelectionModel().selectFirst();
        actualizarCamposSegunTipo();
    }

    private void actualizarCamposSegunTipo() {
        boolean esAficionado = "AFICIONADO".equals(cmbTipo.getValue());

        txtCantOculares.setDisable(!esAficionado);
        txtPeso.setDisable(!esAficionado);

        chkSeguimiento.setDisable(esAficionado);
        txtCapacidadCarga.setDisable(esAficionado);
    }

    private void cargarDatos() {
        List<Telescopio> lista = repository.listarTelescopio();
        listaObservable.setAll(lista);

        lblTotalCantidad.setText("Total telescopios: " + lista.size());
        double valorTotal = repository.calcularValorTotal(lista);
        lblValorTotal.setText(String.format("Valor total inventario: $%.0f", valorTotal));
    }

    @FXML
    public void onAgregar() {
        try {
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            String modelo = txtModelo.getText().trim();
            Marca marca = cmbMarca.getValue();
            String estado = cmbEstado.getValue();

            if (codigo.isEmpty() || nombre.isEmpty() || modelo.isEmpty() || marca == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Campos incompletos", "Completa código, nombre, modelo y marca.");
                return;
            }

            double abertura = Double.parseDouble(txtAbertura.getText().trim());
            double focal = Double.parseDouble(txtFocal.getText().trim());
            String ocular = txtOcular.getText().trim();
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            boolean prisma = chkPrisma.isSelected();
            boolean tripode = chkTripode.isSelected();
            boolean lentes = chkLentes.isSelected();

            Telescopio nuevo;
            if ("AFICIONADO".equals(cmbTipo.getValue())) {
                int cantOculares = Integer.parseInt(txtCantOculares.getText().trim());
                double peso = Double.parseDouble(txtPeso.getText().trim());
                nuevo = new TelescopioAficionado(codigo, nombre, modelo, abertura, focal, ocular,
                        precio, prisma, tripode, lentes, estado, marca, cantOculares, peso);
            } else {
                boolean seguimiento = chkSeguimiento.isSelected();
                double carga = Double.parseDouble(txtCapacidadCarga.getText().trim());
                nuevo = new TelescopioProfesional(codigo, nombre, modelo, abertura, focal, ocular,
                        precio, prisma, tripode, lentes, estado, marca, seguimiento, carga);
            }

            repository.agregar(nuevo);
            cargarDatos();
            onLimpiar();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Telescopio agregado correctamente.");

        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Dato inválido", "Revisa que los campos numéricos tengan números válidos.");
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Regla de negocio", e.getMessage());
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    public void onActualizar() {
        Telescopio seleccionado = tblTelescopios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Sin selección", "Selecciona un telescopio de la tabla para actualizar.");
            return;
        }

        try {
            seleccionado.setNombreProducto(txtNombre.getText().trim());
            seleccionado.setModeloTipo(txtModelo.getText().trim());
            seleccionado.setMarca(cmbMarca.getValue());
            seleccionado.setEstado(cmbEstado.getValue());
            seleccionado.setAberturaMm(Double.parseDouble(txtAbertura.getText().trim()));
            seleccionado.setLongitudFocal(Double.parseDouble(txtFocal.getText().trim()));
            seleccionado.setOcular(txtOcular.getText().trim());
            seleccionado.setPrecioBase(Double.parseDouble(txtPrecio.getText().trim()));
            seleccionado.setIncluyePrisma(chkPrisma.isSelected());
            seleccionado.setIncluyeTripode(chkTripode.isSelected());
            seleccionado.setIncluyeLentes(chkLentes.isSelected());

            if (seleccionado instanceof TelescopioAficionado aficionado) {
                aficionado.setCantidadOculares(Integer.parseInt(txtCantOculares.getText().trim()));
                aficionado.setPesoKg(Double.parseDouble(txtPeso.getText().trim()));
            } else if (seleccionado instanceof TelescopioProfesional profesional) {
                profesional.setSistemaSeguimiento(chkSeguimiento.isSelected());
                profesional.setCapacidadCargaKg(Double.parseDouble(txtCapacidadCarga.getText().trim()));
            }

            repository.actualizar(seleccionado);
            cargarDatos();
            onLimpiar();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Actualizado", "Telescopio actualizado correctamente.");
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Dato inválido", "Revisa que los campos numéricos tengan números válidos.");
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Dato inválido", e.getMessage());
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    public void onEliminar() {
        Telescopio seleccionado = tblTelescopios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Sin selección", "Selecciona un telescopio de la tabla para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Seguro que deseas eliminar el telescopio "
                + seleccionado.getCodigo() + " (" + seleccionado.getNombreProducto() + ")?");

        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isEmpty() || resultado.get() != ButtonType.OK) {
            return;
        }

        try {
            repository.eliminar(seleccionado.getCodigo());
            cargarDatos();
            onLimpiar();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Eliminado", "Telescopio eliminado correctamente.");
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    public void onLimpiar() {
        txtCodigo.clear();
        txtCodigo.setDisable(false);
        cmbTipo.setDisable(false);
        txtNombre.clear();
        txtModelo.clear();
        txtAbertura.clear();
        txtFocal.clear();
        txtOcular.clear();
        txtPrecio.clear();
        chkPrisma.setSelected(false);
        chkTripode.setSelected(false);
        chkLentes.setSelected(false);
        txtCantOculares.clear();
        txtPeso.clear();
        chkSeguimiento.setSelected(false);
        txtCapacidadCarga.clear();
        actualizarCamposSegunTipo();
        tblTelescopios.getSelectionModel().clearSelection();
    }

    private void mostrarEnFormulario(Telescopio item) {
        txtCodigo.setText(item.getCodigo());
        txtCodigo.setDisable(true);
        cmbTipo.setDisable(true);
        txtNombre.setText(item.getNombreProducto());
        txtModelo.setText(item.getModeloTipo());
        cmbMarca.setValue(item.getMarca());
        cmbEstado.setValue(item.getEstado());
        txtAbertura.setText(String.valueOf(item.getAberturaMm()));
        txtFocal.setText(String.valueOf(item.getLongitudFocalMm()));
        txtOcular.setText(item.getOcular());
        txtPrecio.setText(String.valueOf(item.getPrecioBase()));
        chkPrisma.setSelected(item.isIncluyePrisma());
        chkTripode.setSelected(item.isIncluyeTripode());
        chkLentes.setSelected(item.isIncluyeLentes());

        if (item instanceof TelescopioAficionado aficionado) {
            cmbTipo.setValue("AFICIONADO");
            actualizarCamposSegunTipo();
            txtCantOculares.setText(String.valueOf(aficionado.getCantidadOculares()));
            txtPeso.setText(String.valueOf(aficionado.getPesoKg()));
        } else if (item instanceof TelescopioProfesional profesional) {
            cmbTipo.setValue("PROFESIONAL");
            actualizarCamposSegunTipo();
            chkSeguimiento.setSelected(profesional.isSistemaSeguimiento());
            txtCapacidadCarga.setText(String.valueOf(profesional.getCapacidadCargaKg()));
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}