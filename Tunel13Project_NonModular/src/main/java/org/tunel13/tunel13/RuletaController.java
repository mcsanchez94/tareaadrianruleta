package org.tunel13.tunel13;

import javafx.animation.Interpolator;
import javafx.animation.RotateTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.List;
import java.util.Random;

public class RuletaController {

    @FXML private Canvas canvas;
    @FXML private Button btnGirar;
    @FXML private Button btnVolver;           // <-- nuevo
    @FXML private Label lblResultado;
    @FXML private Label lblDetalle;
    @FXML private Label lblAlumno;
    @FXML private Label lblCurso;
    @FXML private Label lblAdvertencia;

    private final Random random = new Random();
    private double currentAngle = 0;

    private final List<String> TRATOS = List.of(
            "Te cambio un Sugus por un palote",
            "Te cambio una tortilla de patatas por un plato de jamón",
            "Te cambio un código por otro",
            "Te cambio un caramelo por un petardo"
    );

    private final List<String> TRUCOS = List.of(
            "Mira al espejo y di 3 veces (LA RULETA NO FUNCIONA)",
            "No subas 4 tareas por semana",
            "Sal a la calle y deja de hacer interfaces",
            "Sacar un diez en desarrollo de interfaces",
            "Subirme un punto en el trabajo"
    );

    @FXML
    private void initialize() {
        dibujarRuleta();
        lblResultado.setText("");
        lblDetalle.setText("");
        canvas.setRotate(0);
    }

    /** Recibe los datos desde la pantalla de entrada */
    public void setAlumno(String nombreCompleto, String curso) {
        lblAlumno.setText(nombreCompleto);
        lblCurso.setText(curso);
        if (lblAdvertencia != null) {
            lblAdvertencia.setText("Te dije que no entres, " + nombreCompleto + "…");
        }
    }

    private void dibujarRuleta() {
        GraphicsContext g = canvas.getGraphicsContext2D();
        double w = canvas.getWidth();
        double h = canvas.getHeight();

        g.clearRect(0, 0, w, h);

        g.setFill(Color.web("#222"));
        g.fillOval(0, 0, w, h);

        g.setFill(Color.web("#ff8c00")); // TRUCO (derecha)
        g.fillArc(0, 0, w, h, 270, 180, javafx.scene.shape.ArcType.ROUND);

        g.setFill(Color.web("#2ecc71")); // TRATO (izquierda)
        g.fillArc(0, 0, w, h, 90, 180, javafx.scene.shape.ArcType.ROUND);

        g.setStroke(Color.BLACK);
        g.setLineWidth(3);
        g.strokeOval(0, 0, w, h);

        g.setFill(Color.WHITE);
        g.setFont(javafx.scene.text.Font.font("Arial", 22));
        g.fillText("TRUCO", w * 0.65, h * 0.52);
        g.fillText("TRATO", w * 0.18, h * 0.52);
    }

    @FXML
    private void girar() {
        btnGirar.setDisable(true);
        lblResultado.setText("");
        lblDetalle.setText("");

        int vueltas = 3 + random.nextInt(3);
        double destino = currentAngle + vueltas * 360 + random.nextDouble() * 360.0;

        RotateTransition rt = new RotateTransition(Duration.millis(2200 + random.nextInt(600)), canvas);
        rt.setFromAngle(currentAngle);
        rt.setToAngle(destino);
        rt.setInterpolator(Interpolator.EASE_OUT);
        rt.setOnFinished(e -> {
            currentAngle = normaliza(destino);

            boolean caeEnTrato = (currentAngle >= 0 && currentAngle < 180);

            if (caeEnTrato) {
                lblResultado.setText("🍬 TRATO");
                lblDetalle.setText("TRATO: " + pickRandom(TRATOS));
            } else {
                lblResultado.setText("🎃 TRUCO");
                lblDetalle.setText("TRUCO: " + pickRandom(TRUCOS));
            }

            btnGirar.setDisable(false);
        });
        rt.play();
    }

    /** Botón volver al inicio */
    @FXML
    private void volverAlInicio(javafx.event.ActionEvent event) {
        try {
            var loader = new javafx.fxml.FXMLLoader(getClass().getResource("entrada.fxml"));
            var root = loader.load();
            var scene = new javafx.scene.Scene((Parent) root, 900, 600);

            // Ventana actual a partir del evento
            var stage = (javafx.stage.Stage)
                    ((javafx.scene.Node) event.getSource()).getScene().getWindow();

            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
            lblDetalle.setText("⚠ No se pudo volver al inicio.");
        }
    }


    private double normaliza(double angle) {
        double a = angle % 360.0;
        return (a < 0) ? a + 360.0 : a;
    }

    private String pickRandom(List<String> opciones) {
        return opciones.get(random.nextInt(opciones.size()));
    }
}
