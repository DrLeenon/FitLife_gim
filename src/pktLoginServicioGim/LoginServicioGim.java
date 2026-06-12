package pktLoginServicioGim ;

import java.sql.Connection ;
import java.sql.PreparedStatement ;
import java.sql.ResultSet ;

import conexionGim.ConexionGim;
import pktCifradoGim.CifradoGim;

public class LoginServicioGim {

	public static String verificarSesion(String usuario, String contraseña) {
		String contraseñaCifrada = CifradoGim.cifrar(contraseña);
		Connection conecta = new ConexionGim().conectar();
		
		String sqlUsuario = "SELECT tipo_usuario FROM usuarios WHERE nom_usuario = ? AND contrasena = ?" ;
		
		try {
		PreparedStatement ps = conecta.prepareStatement(sqlUsuario);
		ps.setString(1, usuario);
		ps.setString(2, contraseñaCifrada);
		
		ResultSet rs = ps.executeQuery();
		
		if (rs.next()) {
		    return rs.getString("tipo_usuario");
		} else {
		    return null;
		}
	}catch (Exception ex) {
		ex.printStackTrace();
	}
		return null;
	}
}