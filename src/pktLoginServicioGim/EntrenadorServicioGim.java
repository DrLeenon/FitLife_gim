package pktLoginServicioGim;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import conexionGim.ConexionGim;

public class EntrenadorServicioGim {
	
	public static Object [][] miembrosDeEntrenador (String usuario){
		Connection conecta = new ConexionGim().conectar();
		String sql = "SELECT m.nom_miembro, u.nom_usuario FROM MIEMBROS m INNER JOIN USUARIOS u ON m.id_usuario = u.id_usuario INNER JOIN ENTRENADOR_MIEMBRO em ON m.id_miembro = em.id_miembro WHERE em.id_entrenador = (SELECT id_usuario FROM USUARIOS WHERE nom_usuario = ?)";
		
		try {
		    PreparedStatement ps = conecta.prepareStatement(sql);
		    ps.setString(1, usuario);
		    ResultSet rs = ps.executeQuery();
		    
		    java.util.List<Object[]> lista = new java.util.ArrayList<>();
		    while (rs.next()) {
		        Object[] fila = {
		            rs.getString("nom_miembro"),
		            rs.getString("nom_usuario")
		        };
		        lista.add(fila);
		    }
		    System.out.println("Buscando miembros del entrenador: " + usuario);
		    System.out.println("Total encontrados: " + lista.size());
		    return lista.toArray(new Object[0][]);
		 
		    
		} catch (Exception ex) {
		    ex.printStackTrace();
		}
		return new Object[0][0];
	}
	
	public static void guardarRutina(String usuario, String rutina) {

	    Connection conecta = new ConexionGim().conectar();

	    try {

	        String verificar =
	        "SELECT id_miembro FROM rutinas " + "WHERE id_miembro = (" +
	        "SELECT id_miembro FROM miembros " +"WHERE id_usuario = (" +
	        "SELECT id_usuario FROM usuarios " + "WHERE nom_usuario = ?))";

	        PreparedStatement psVerificar = conecta.prepareStatement(verificar);

	        psVerificar.setString(1, usuario);

	        ResultSet rs = psVerificar.executeQuery();

	        if (rs.next()) {

	            String update =
	            "UPDATE rutinas SET rutina = ? " + "WHERE id_miembro = ?";

	            PreparedStatement psUpdate = conecta.prepareStatement(update);

	            psUpdate.setString(1, rutina);
	            psUpdate.setInt(2, rs.getInt("id_miembro"));

	            psUpdate.executeUpdate();

	        } else {

	            String insert =
	            "INSERT INTO rutinas (rutina, id_miembro) " + "VALUES (?, (" +
	            "SELECT id_miembro FROM miembros " + "WHERE id_usuario = (" +
	            "SELECT id_usuario FROM usuarios " + "WHERE nom_usuario = ?)))";

	            PreparedStatement psInsert = conecta.prepareStatement(insert);

	            psInsert.setString(1, rutina);
	            psInsert.setString(2, usuario);

	            psInsert.executeUpdate();
	        }

	    } catch (Exception ex) {

	        ex.printStackTrace();

	    }
	}
	
	public static void registrarAsistencia(String miembro) {

	    Connection conecta = new ConexionGim().conectar();

	    String sql =
	        "INSERT INTO asistencias (fecha, id_miembro) " +
	        "VALUES (CURDATE(), " +
	        "(SELECT id_miembro FROM miembros WHERE nom_miembro = ?))";

	    try {

	        PreparedStatement ps = conecta.prepareStatement(sql);

	        ps.setString(1, miembro);

	        ps.executeUpdate();

	    } catch (Exception ex) {

	        ex.printStackTrace();

	    }
	}
}