package org.tunel13.tunel13;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class EntradaController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtApellidos;
    @FXML private ComboBox<String> cbCurso;
    @FXML private Label lblError;

    @FXML
    private void initialize() {
        cbCurso.getItems().setAll("DAM1", "DAM2", "DAW1", "DAW2", "SMR1", "SMR2");
        // Relleno por defecto
        txtNombre.setText("");
        txtApellidos.setText("");
        lblError.setVisible(false);
    }

    @FXML
    private void entrar(ActionEvent event) {
        String nombre = txtNombre.getText() == null ? "" : txtNombre.getText().trim();
        String apellidos = txtApellidos.getText() == null ? "" : txtApellidos.getText().trim();
        String curso = cbCurso.getValue();

        if (nombre.isEmpty() || apellidos.isEmpty() || curso == null) {
            lblError.setText("Falta nombre, apellidos y curso.");
            lblError.setVisible(true);
            return;
        }
        lblError.setVisible(false);

        String nombreCompleto = capitalizar(nombre) + " " + capitalizar(apellidos);

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ruleta.fxml"));
            Scene scene = new Scene(loader.load()); // sin tamaño fijo: lo decide el FXML

            RuletaController ctrl = loader.getController();
            ctrl.setAlumno(nombreCompleto, curso);

            Stage stage = (Stage) txtNombre.getScene().getWindow();
            stage.setScene(scene);
            stage.sizeToScene();
            stage.setResizable(false);
        } catch (Exception e) {
            e.printStackTrace();
            lblError.setText("No se pudo abrir la ruleta.");
            lblError.setVisible(true);
        }
    }

    private String capitalizar(String s) {
        if (s.isEmpty()) return s;
        String[] partes = s.toLowerCase().split("\\s+");
        StringBuilder out = new StringBuilder();
        for (String p : partes) {
            if (p.isEmpty()) continue;
            out.append(Character.toUpperCase(p.charAt(0))).append(p.substring(1)).append(" ");
        }
        return out.toString().trim();
    }
}
