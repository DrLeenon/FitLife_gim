package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import model.ConexionGim;
import model.CifradoGim;

public class LoginServicioGim {

	//Componentes visuales de FXML
	@FXML
	private TextField txtUsername;

	@FXML
	private PasswordField txtpassword;

	@FXML
	private void manejoLogin(ActionEvent event) {
		String usuario = txtUsername.getText().trim();
		String contrasena = txtpassword.getText().trim();

		// Verifica campos vacíos
		if (usuario.isEmpty() || contrasena.isEmpty()) {
			mostrarAlerta("Campos Vacíos", "Por favor, ingresa tu usuario y contraseña.", AlertType.WARNING);
			return;
		}

		String tipoUsuario = verificarSesion(usuario, contrasena);

		if (tipoUsuario != null) {

			javafx.stage.Stage stageActual = (javafx.stage.Stage) txtUsername.getScene().getWindow();
			stageActual.close();

			java.awt.EventQueue.invokeLater(() -> {
				if (tipoUsuario.equalsIgnoreCase("admin")) {
					view.AdminVistaGim admin = new view.AdminVistaGim();
					admin.setVisible(true);
				} else if (tipoUsuario.equalsIgnoreCase("miembro")) {
					view.MiembroVistaGim miembro = new view.MiembroVistaGim(usuario);
					miembro.setVisible(true);
				} else if (tipoUsuario.equalsIgnoreCase("entrenador")) {
					view.EntrenadorVistaGim entrenador = new view.EntrenadorVistaGim(usuario);
					entrenador.setVisible(true);
				} else if (tipoUsuario.equalsIgnoreCase("vendedor")) {
					view.VendedorVistaGim vendedor = new view.VendedorVistaGim(usuario);
					vendedor.setVisible(true);
				}
			});
		} else {
			mostrarAlerta("Error de Autenticación", "Usuario o contraseña incorrectos.", AlertType.ERROR);
		}
	}

	@FXML
	private void cerrarVentana(ActionEvent event) {
		System.exit(0);
	}

	public String verificarSesion(String usuario, String contraseña) {
		String contraseñaCifrada = CifradoGim.cifrar(contraseña);
		Connection conecta = new ConexionGim().conectar();
		String sqlUsuario = "SELECT tipo_usuario FROM usuarios WHERE nom_usuario = ? AND contrasena = ?";

		try {
			PreparedStatement ps = conecta.prepareStatement(sqlUsuario);
			ps.setString(1, usuario);
			ps.setString(2, contraseñaCifrada);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				return rs.getString("tipo_usuario");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
			try {
				if (conecta != null) conecta.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return null;
	}

	// Método auxiliar para lanzar alertas visuales premium en JavaFX
	private void mostrarAlerta(String titulo, String mensaje, AlertType tipo) {
		Alert alerta = new Alert(tipo);
		alerta.setTitle(titulo);
		alerta.setHeaderText(null);
		alerta.setContentText(mensaje);
		alerta.showAndWait();
	}
}