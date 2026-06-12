package pktLoginServicioGim;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import conexionGim.ConexionGim;

public class VendedorServicioGim {
	
	public static Object[][] miembrosConPaquete() {
	    Connection conecta = new ConexionGim().conectar();
	    String sql = "SELECT m.nom_miembro, u.nom_usuario, p.Estado_pago, pk.nombre_paquete FROM MIEMBROS m INNER JOIN USUARIOS u ON m.id_usuario = u.id_usuario LEFT JOIN PAGOS p ON m.id_miembro = p.id_miembro LEFT JOIN PAQUETES pk ON m.id_paquete = pk.id_paquete";
	    
	    try {
	        PreparedStatement ps = conecta.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        
	        java.util.List<Object[]> lista = new java.util.ArrayList<>();
	        while (rs.next()) {
	            Object[] fila = {
	                rs.getString("nom_miembro"),
	                rs.getString("nom_usuario"),
	                rs.getString("Estado_pago"),
	                rs.getString("nombre_paquete")
	            };
	            lista.add(fila);
	        }
	        return lista.toArray(new Object[0][]);
	        
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	    return new Object[0][0];
	}
	
	public static void registrarPago(String usuario) {

	    Connection conecta = new ConexionGim().conectar();

	    try {

	        String sql =
	        "SELECT id_miembro FROM pagos " +
	        "WHERE id_miembro = (" +
	        "SELECT id_miembro FROM miembros " +
	        "WHERE id_usuario = (" +
	        "SELECT id_usuario FROM usuarios " +
	        "WHERE nom_usuario = ?))";

	        PreparedStatement ps = conecta.prepareStatement(sql);
	        ps.setString(1, usuario);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            String update =
	            "UPDATE pagos SET Estado_pago='Pagado' " +
	            "WHERE id_miembro = ?";

	            PreparedStatement psUpdate =
	            conecta.prepareStatement(update);

	            psUpdate.setInt(1, rs.getInt("id_miembro"));
	            psUpdate.executeUpdate();

	        } else {

	            String insert =
	            "INSERT INTO pagos (Estado_pago, id_miembro) " +
	            "VALUES ('Pagado', (" +
	            "SELECT id_miembro FROM miembros " +
	            "WHERE id_usuario = (" +
	            "SELECT id_usuario FROM usuarios " +
	            "WHERE nom_usuario = ?)))";

	            PreparedStatement psInsert =
	            conecta.prepareStatement(insert);

	            psInsert.setString(1, usuario);
	            psInsert.executeUpdate();
	        }

	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	}

}
