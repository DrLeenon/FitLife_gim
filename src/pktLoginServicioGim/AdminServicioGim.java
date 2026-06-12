package pktLoginServicioGim;

import java.sql.Connection ;
import java.sql.PreparedStatement ;
import java.sql.ResultSet;
import java.sql.Statement;

import conexionGim.ConexionGim ;
import pktCifradoGim.CifradoGim ;

public class AdminServicioGim {
	
	public static void Registrar (String nombre, String usuario, String contraseña, String rol) {
		String contraseñaCifrada = CifradoGim.cifrar(contraseña);
		Connection conecta = new ConexionGim().conectar();
		
		String sqlUsuario = "INSERT INTO usuarios (nom_usuario, tipo_usuario, contrasena) VALUES (?, ?, ?)";
		String sqlMiembro = "INSERT INTO miembros (nom_miembro, id_usuario) VALUES (?, ?)";
		try {
			PreparedStatement ps = conecta.prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, usuario);
		    ps.setString(2, rol);
		    ps.setString(3, contraseñaCifrada);
		    ps.executeUpdate();

		    ResultSet generatedKeys = ps.getGeneratedKeys();
		    int idUsuario = 0;
		    if (generatedKeys.next()) {
		        idUsuario = generatedKeys.getInt(1);
		    }

		    if (rol.equals("miembro")) {
		        PreparedStatement ps2 = conecta.prepareStatement(sqlMiembro);
		        ps2.setString(1, nombre);
		        ps2.setInt(2, idUsuario);
		        ps2.executeUpdate();
		    }

		} catch (Exception ex) {
		    ex.printStackTrace();
		}
}
	
	public static Object[][] todosMiembros() {
	    Connection conecta = new ConexionGim().conectar();
	    String sql = "SELECT u.nom_usuario, u.tipo_usuario FROM USUARIOS u";
	    
	    try {
	        PreparedStatement ps = conecta.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        
	        java.util.List<Object[]> lista = new java.util.ArrayList<>();
	        while (rs.next()) {
	            Object[] fila = {
	                rs.getString("nom_usuario"),
	                rs.getString("tipo_usuario")
	            };
	            lista.add(fila);
	        }
	        return lista.toArray(new Object[0][]);
	        
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	    return new Object[0][0];
	}
	
	public static void eliminarMiembro(String usuario) {
	    Connection conecta = new ConexionGim().conectar();
	    
	    try {
	        // Obtener id_usuario y tipo
	        String sqlGetId = "SELECT id_usuario, tipo_usuario FROM usuarios WHERE nom_usuario = ?";
	        PreparedStatement psGetId = conecta.prepareStatement(sqlGetId);
	        psGetId.setString(1, usuario);
	        ResultSet rs = psGetId.executeQuery();
	        
	        if (rs.next()) {
	            String tipo = rs.getString("tipo_usuario");
	            int idUsuario = rs.getInt("id_usuario");
	            
	            if (tipo.equals("miembro")) {
	                // Obtener id_miembro
	                PreparedStatement psGetMiembro = conecta.prepareStatement(
	                    "SELECT id_miembro FROM miembros WHERE id_usuario = ?");
	                psGetMiembro.setInt(1, idUsuario);
	                ResultSet rsMiembro = psGetMiembro.executeQuery();
	                
	                if (rsMiembro.next()) {
	                    int idMiembro = rsMiembro.getInt("id_miembro");
	                    
	                    // Borrar en orden correcto
	                    String[] borrar = {
	                        "DELETE FROM rutinas WHERE id_miembro = ?",
	                        "DELETE FROM pagos WHERE id_miembro = ?",
	                        "DELETE FROM asistencias WHERE id_miembro = ?",
	                        "DELETE FROM entrenador_miembro WHERE id_miembro = ?"
	                    };
	                    for (String sql : borrar) {
	                        PreparedStatement ps = conecta.prepareStatement(sql);
	                        ps.setInt(1, idMiembro);
	                        ps.executeUpdate();
	                    }
	                    
	                    // Borrar de miembros
	                    PreparedStatement psMiembro = conecta.prepareStatement(
	                        "DELETE FROM miembros WHERE id_miembro = ?");
	                    psMiembro.setInt(1, idMiembro);
	                    psMiembro.executeUpdate();
	                }
	            }
	        }
	        
	        // Finalmente borrar de usuarios
	        PreparedStatement ps2 = conecta.prepareStatement(
	            "DELETE FROM usuarios WHERE nom_usuario = ?");
	        ps2.setString(1, usuario);
	        ps2.executeUpdate();
	        
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	}
	
	
	public static Object[][] todosLosPaquetes() {
	    Connection conecta = new ConexionGim().conectar();
	    String sql = "SELECT id_paquete, nombre_paquete, precio FROM PAQUETES";
	    
	    try {
	        PreparedStatement ps = conecta.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        
	        java.util.List<Object[]> lista = new java.util.ArrayList<>();
	        while (rs.next()) {
	            Object[] fila = {
	                rs.getInt("id_paquete"),
	                rs.getString("nombre_paquete"),
	                rs.getDouble("precio")
	            };
	            lista.add(fila);
	        }
	        return lista.toArray(new Object[0][]);
	        
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	    return new Object[0][0];
	}
	
	public static void agregarPaquete(String nombre, String precio) {
	    Connection conecta = new ConexionGim().conectar();
	    String sql = "INSERT INTO PAQUETES (nombre_paquete, precio) VALUES (?, ?)";
	    
	    try {
	        PreparedStatement ps = conecta.prepareStatement(sql);
	        ps.setString(1, nombre);
	        ps.setDouble(2, Double.parseDouble(precio));
	        ps.executeUpdate();
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	}

	public static void actualizarPaquete(int idPaquete, String nombre, String precio) {
	    Connection conecta = new ConexionGim().conectar();
	    String sql = "UPDATE PAQUETES SET nombre_paquete = ?, precio = ? WHERE id_paquete = ?";
	    try {
	        PreparedStatement ps = conecta.prepareStatement(sql);
	        ps.setString(1, nombre);
	        ps.setDouble(2, Double.parseDouble(precio));
	        ps.setInt(3, idPaquete);
	        ps.executeUpdate();
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	}

	public static void eliminarPaquete(int idPaquete) {
	    Connection conecta = new ConexionGim().conectar();
	    // Desasociar miembros que usan este paquete antes de borrar
	    String sqlDesasociar = "UPDATE miembros SET id_paquete = NULL WHERE id_paquete = ?";
	    String sqlEliminar = "DELETE FROM PAQUETES WHERE id_paquete = ?";
	    try {
	        PreparedStatement ps1 = conecta.prepareStatement(sqlDesasociar);
	        ps1.setInt(1, idPaquete);
	        ps1.executeUpdate();

	        PreparedStatement ps2 = conecta.prepareStatement(sqlEliminar);
	        ps2.setInt(1, idPaquete);
	        ps2.executeUpdate();
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	}

	
	public static int totalMiembros() {
	    Connection conecta = new ConexionGim().conectar();
	    String sql = "SELECT COUNT(*) FROM MIEMBROS";
	    try {
	        PreparedStatement ps = conecta.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) return rs.getInt(1);
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	    return 0;
	}

	//solo cuenta pagos de usuarios con rol 'miembro'
	public static int pagosPendientes() {
	    Connection conecta = new ConexionGim().conectar();

	    String sql =
	        "SELECT COUNT(*) " + "FROM miembros m " + "WHERE m.id_miembro NOT IN (" + "SELECT DISTINCT id_miembro FROM pagos" +")";

	    try {
	        PreparedStatement ps = conecta.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            return rs.getInt(1);
	        }
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	    return 0;
	}

		// solo cuenta pagos de usuarios con rol 'miembro'
		public static int pagosAlDia() {
		    Connection conecta = new ConexionGim().conectar();
		    String sql = "SELECT COUNT(*) FROM PAGOS p " +
		                 "INNER JOIN MIEMBROS m ON p.id_miembro = m.id_miembro " +
		                 "INNER JOIN USUARIOS u ON m.id_usuario = u.id_usuario " +
		                 "WHERE p.Estado_pago = 'Pagado' AND u.tipo_usuario = 'miembro'";
		    try {
		        PreparedStatement ps = conecta.prepareStatement(sql);
		        ResultSet rs = ps.executeQuery();
		        if (rs.next()) return rs.getInt(1);
		    } catch (Exception ex) {
		        ex.printStackTrace();
		    }
		    return 0;
		}
		
		public static Object[][] todosLosEntrenadores() {
		    Connection conecta = new ConexionGim().conectar();

		    String sql =
		        "SELECT id_usuario, nom_usuario " +
		        "FROM usuarios " +
		        "WHERE tipo_usuario='entrenador'";

		    try {
		        PreparedStatement ps = conecta.prepareStatement(sql);
		        ResultSet rs = ps.executeQuery();

		        java.util.List<Object[]> lista = new java.util.ArrayList<>();

		        while(rs.next()) {
		            lista.add(new Object[] {
		                rs.getInt("id_usuario"),
		                rs.getString("nom_usuario")
		            });
		        }

		        return lista.toArray(new Object[0][]);

		    } catch(Exception ex) {
		        ex.printStackTrace();
		    }

		    return new Object[0][0];
		}
		
		public static Object[][] todosLosMiembrosConId() {

		    Connection conecta = new ConexionGim().conectar();

		    String sql =
		        "SELECT id_miembro, nom_miembro " +
		        "FROM miembros";

		    try {

		        PreparedStatement ps = conecta.prepareStatement(sql);
		        ResultSet rs = ps.executeQuery();

		        java.util.List<Object[]> lista =
		                new java.util.ArrayList<>();

		        while(rs.next()) {

		            lista.add(new Object[] {
		                rs.getInt("id_miembro"),
		                rs.getString("nom_miembro")
		            });
		        }

		        return lista.toArray(new Object[0][]);

		    } catch(Exception ex) {
		        ex.printStackTrace();
		    }

		    return new Object[0][0];
		}
		
		public static void asignarMiembroEntrenador(
		        int idEntrenador,
		        int idMiembro) {

		    Connection conecta = new ConexionGim().conectar();

		    try {

		        PreparedStatement borrar =
		            conecta.prepareStatement(
		                "DELETE FROM entrenador_miembro " +
		                "WHERE id_miembro=?");

		        borrar.setInt(1, idMiembro);
		        borrar.executeUpdate();

		        PreparedStatement insertar =
		            conecta.prepareStatement(
		                "INSERT INTO entrenador_miembro" +
		                "(id_entrenador,id_miembro) " +
		                "VALUES (?,?)");

		        insertar.setInt(1, idEntrenador);
		        insertar.setInt(2, idMiembro);

		        insertar.executeUpdate();

		    } catch(Exception ex) {
		        ex.printStackTrace();
		    }
		}
		
		public static Object[][] todasLasAsignaciones() {

		    Connection conecta = new ConexionGim().conectar();

		    String sql =
		        "SELECT u.nom_usuario AS entrenador, " +
		        "m.nom_miembro AS miembro, " +
		        "m.id_miembro " +
		        "FROM entrenador_miembro em " +
		        "INNER JOIN usuarios u " +
		        "ON em.id_entrenador=u.id_usuario " +
		        "INNER JOIN miembros m " +
		        "ON em.id_miembro=m.id_miembro";

		    try {

		        PreparedStatement ps =
		                conecta.prepareStatement(sql);

		        ResultSet rs = ps.executeQuery();

		        java.util.List<Object[]> lista =
		                new java.util.ArrayList<>();

		        while(rs.next()) {

		            lista.add(new Object[] {
		                rs.getString("entrenador"),
		                rs.getString("miembro"),
		                rs.getInt("id_miembro")
		            });
		        }

		        return lista.toArray(new Object[0][]);

		    } catch(Exception ex) {
		        ex.printStackTrace();
		    }

		    return new Object[0][0];
		}
		
		public static void quitarAsignacion(
		        int idMiembro) {

		    Connection conecta = new ConexionGim().conectar();

		    try {

		        PreparedStatement ps =
		            conecta.prepareStatement(
		                "DELETE FROM entrenador_miembro " +
		                "WHERE id_miembro=?");

		        ps.setInt(1, idMiembro);

		        ps.executeUpdate();

		    } catch(Exception ex) {
		        ex.printStackTrace();
		    }
		}
	}