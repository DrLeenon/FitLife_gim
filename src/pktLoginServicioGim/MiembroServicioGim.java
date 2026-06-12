package pktLoginServicioGim;

import java.sql.Connection ;
import java.sql.PreparedStatement ;
import java.sql.ResultSet ;
import conexionGim.ConexionGim ;

public class MiembroServicioGim {
	
	public static String obtenerRutina(String usuario) {
	    Connection conecta = new ConexionGim().conectar();
	    String sql = "SELECT rutina FROM rutinas WHERE id_miembro = (SELECT id_miembro FROM miembros WHERE id_usuario = (SELECT id_usuario FROM usuarios WHERE nom_usuario = ?))";
	    
	    try {
	        PreparedStatement ps = conecta.prepareStatement(sql);
	        ps.setString(1, usuario);
	        ResultSet rs = ps.executeQuery();
	        StringBuilder sb = new StringBuilder();
	        while (rs.next()) {
	            if (sb.length() > 0) sb.append("\n");
	            sb.append(rs.getString("rutina"));
	        }
	        if (sb.length() > 0) return sb.toString();
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	    return null;
	}

	
	
	public static String CestadoPago(String usuario) {
		Connection conecta = new ConexionGim().conectar(); String sql = "SELECT estado_pago FROM pagos WHERE id_miembro = (SELECT id_miembro FROM miembros WHERE id_usuario = (SELECT id_usuario FROM usuarios WHERE nom_usuario = ?))";
		
		    try {
		        PreparedStatement ps = conecta.prepareStatement(sql);
		        ps.setString(1, usuario);
		        ResultSet rs = ps.executeQuery();
		        if (rs.next()) {
		            return rs.getString("Estado_pago");
		        }
		    } catch (Exception ex) {
		        ex.printStackTrace();
		    }
		    return null;
	}	

	
	public static void elegirPaquete(String usuario, int idPaquete) {
	    Connection conecta = new ConexionGim().conectar();
	    String sql = "UPDATE miembros SET id_paquete = ? WHERE id_usuario = (SELECT id_usuario FROM usuarios WHERE nom_usuario = ?)";
	    
	    try {
	        PreparedStatement ps = conecta.prepareStatement(sql);
	        ps.setInt(1, idPaquete);
	        ps.setString(2, usuario);
	        ps.executeUpdate();
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	}
} 


