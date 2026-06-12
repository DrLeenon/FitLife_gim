package pktvistaGim;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;

import pktLoginServicioGim.AdminServicioGim;

import java.awt.BorderLayout;
import javax.swing.JTabbedPane;
import java.awt.Color;
import javax.swing.UIManager;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;

public class AdminVistaGim extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tablaMiembros;
	private JTable tablaPaquetes;
	private JTable tablaMiembrosAsignacion;
	private JTable tablaAsignaciones;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminVistaGim frame = new AdminVistaGim();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public AdminVistaGim() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		setResizable(false);
		setLocationRelativeTo(null);
		
		contentPane = new JPanel();
		contentPane.setBackground(new Color(10, 20, 50));
		    
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout());			

		JTabbedPane tabbedPane = new JTabbedPane();
		contentPane.add(tabbedPane, BorderLayout.CENTER);

		JPanel panelMiembros = new JPanel();
		panelMiembros.setLayout(null);
		panelMiembros.setOpaque(false);
		tabbedPane.addTab("Usuarios", panelMiembros);
		
		JPanel panelPaquetes = new JPanel();
		panelPaquetes.setLayout(null);
		panelPaquetes.setOpaque(false);
		tabbedPane.addTab("Paquetes", panelPaquetes);
		
		// ── PANEL PAQUETES ──
		JLabel lblNombrePaquete = new JLabel("Nombre:");
		lblNombrePaquete.setForeground(new Color(255, 255, 255));
		lblNombrePaquete.setBounds(20, 20, 80, 14);
		panelPaquetes.add(lblNombrePaquete);

		JTextField txtNombrePaquete = new JTextField();
		txtNombrePaquete.setBounds(100, 17, 150, 20);
		panelPaquetes.add(txtNombrePaquete);

		JLabel lblPrecio = new JLabel("Precio:");
		lblPrecio.setForeground(new Color(255, 255, 255));
		lblPrecio.setBounds(270, 20, 80, 14);
		panelPaquetes.add(lblPrecio);

		JTextField txtPrecio = new JTextField();
		txtPrecio.setBounds(320, 17, 100, 20);
		panelPaquetes.add(txtPrecio);

		JButton btnAgregarPaquete = new JButton("AGREGAR PAQUETE");
		btnAgregarPaquete.setBounds(20, 50, 180, 25);
		panelPaquetes.add(btnAgregarPaquete);
		
		btnAgregarPaquete.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        String nombre = txtNombrePaquete.getText().trim();
		        String precio = txtPrecio.getText().trim();
		        if (nombre.isEmpty() || precio.isEmpty()) {
		            JOptionPane.showMessageDialog(null, "Completa nombre y precio");
		            return;
		        }
		        AdminServicioGim.agregarPaquete(nombre, precio);
		        refrescarTablaPaquetes();
		        txtNombrePaquete.setText("");
		        txtPrecio.setText("");
		        JOptionPane.showMessageDialog(null, "Paquete agregado correctamente");
		    }
		});

		// Botón ACTUALIZAR paquete
		JButton btnActualizarPaquete = new JButton("ACTUALIZAR PAQUETE");
		btnActualizarPaquete.setBounds(210, 50, 190, 25);
		panelPaquetes.add(btnActualizarPaquete);

		btnActualizarPaquete.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        int fila = tablaPaquetes.getSelectedRow();
		        if (fila == -1) {
		            JOptionPane.showMessageDialog(null, "Selecciona un paquete de la tabla primero");
		            return;
		        }
		        String nombre = txtNombrePaquete.getText().trim();
		        String precio = txtPrecio.getText().trim();
		        if (nombre.isEmpty() || precio.isEmpty()) {
		            JOptionPane.showMessageDialog(null, "Escribe el nuevo nombre y precio en los campos superiores");
		            return;
		        }
		        int idPaquete = (int) tablaPaquetes.getValueAt(fila, 0);
		        AdminServicioGim.actualizarPaquete(idPaquete, nombre, precio);
		        refrescarTablaPaquetes();
		        txtNombrePaquete.setText("");
		        txtPrecio.setText("");
		        JOptionPane.showMessageDialog(null, "Paquete actualizado correctamente");
		    }
		});

		// Botón ELIMINAR paquete
		JButton btnEliminarPaquete = new JButton("ELIMINAR PAQUETE");
		btnEliminarPaquete.setBounds(410, 50, 180, 25);
		panelPaquetes.add(btnEliminarPaquete);

		btnEliminarPaquete.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        int fila = tablaPaquetes.getSelectedRow();
		        if (fila == -1) {
		            JOptionPane.showMessageDialog(null, "Selecciona un paquete de la tabla primero");
		            return;
		        }
		        int idPaquete = (int) tablaPaquetes.getValueAt(fila, 0);
		        int confirm = JOptionPane.showConfirmDialog(null,
		            "¿Seguro que deseas eliminar este paquete?", "Confirmar", JOptionPane.YES_NO_OPTION);
		        if (confirm == JOptionPane.YES_OPTION) {
		            AdminServicioGim.eliminarPaquete(idPaquete);
		            refrescarTablaPaquetes();
		            JOptionPane.showMessageDialog(null, "Paquete eliminado correctamente");
		        }
		    }
		});

		String[] columnasPaquetes = {"ID", "Nombre", "Precio"};
		Object[][] datosPaquetes = AdminServicioGim.todosLosPaquetes();
		tablaPaquetes = new JTable(datosPaquetes, columnasPaquetes);
		JScrollPane scrollPaquetes = new JScrollPane(tablaPaquetes);
		scrollPaquetes.setBounds(20, 90, 740, 300);
		panelPaquetes.add(scrollPaquetes);

		// Hint label
		JLabel lblHintPaquete = new JLabel("Para actualizar/eliminar: selecciona fila en tabla, luego haz clic en el botón.");
		lblHintPaquete.setForeground(new Color(180, 180, 180));
		lblHintPaquete.setBounds(20, 400, 600, 14);
		panelPaquetes.add(lblHintPaquete);

		// ── PANEL REPORTES ──
		JPanel panelReportes = new JPanel();
		panelReportes.setLayout(null);
		panelReportes.setOpaque(false);
		tabbedPane.addTab("Reportes", panelReportes);
		
		//PANEL ASIGNACIONES
		JPanel panelAsignaciones = new JPanel();
		panelAsignaciones.setLayout(null);
		panelAsignaciones.setOpaque(false);
		tabbedPane.addTab("Asignaciones", panelAsignaciones);
		
		JLabel lblMiembrosAsignacion = new JLabel("Miembros registrados");
		lblMiembrosAsignacion.setForeground(Color.WHITE);
		lblMiembrosAsignacion.setBounds(20, 20, 200, 20);
		panelAsignaciones.add(lblMiembrosAsignacion);

		String[] columnasMiembrosAsignacion = {
		    "ID",
		    "Nombre"
		};

		Object[][] datosMiembrosAsignacion =
		        AdminServicioGim.todosLosMiembrosConId();

		tablaMiembrosAsignacion =
		        new JTable(datosMiembrosAsignacion,
		                   columnasMiembrosAsignacion);

		JScrollPane scrollMiembrosAsignacion =
		        new JScrollPane(tablaMiembrosAsignacion);

		scrollMiembrosAsignacion.setBounds(
		        20, 50, 300, 180);

		panelAsignaciones.add(scrollMiembrosAsignacion);
		
		JLabel lblEntrenador =
		        new JLabel("Entrenador:");

		lblEntrenador.setForeground(Color.WHITE);
		lblEntrenador.setBounds(350, 50, 100, 20);

		panelAsignaciones.add(lblEntrenador);

		JComboBox<String> cmbEntrenadores =
		        new JComboBox<>();

		cmbEntrenadores.setBounds(350, 80, 200, 25);

		panelAsignaciones.add(cmbEntrenadores);
		
		Object[][] entrenadores =
		        AdminServicioGim.todosLosEntrenadores();

		for(Object[] entrenador : entrenadores) {

		    cmbEntrenadores.addItem(
		        entrenador[0] + " - " +
		        entrenador[1]
		    );
		}
		
		JButton btnAsignar =
		        new JButton("ASIGNAR");

		btnAsignar.setBounds(
		        350, 120, 200, 30);

		panelAsignaciones.add(btnAsignar);
		
		btnAsignar.addActionListener(new ActionListener() {

		    public void actionPerformed(ActionEvent e) {

		        int fila =
		            tablaMiembrosAsignacion.getSelectedRow();

		        if(fila == -1) {

		            JOptionPane.showMessageDialog(
		                null,
		                "Selecciona un miembro");

		            return;
		        }

		        int idMiembro =
		            (int) tablaMiembrosAsignacion
		            .getValueAt(fila, 0);

		        String entrenadorSeleccionado =
		            cmbEntrenadores
		            .getSelectedItem()
		            .toString();

		        int idEntrenador =
		            Integer.parseInt(
		                entrenadorSeleccionado
		                .split(" - ")[0]);

		        AdminServicioGim
		            .asignarMiembroEntrenador(
		                idEntrenador,
		                idMiembro);

		        refrescarTablaAsignaciones();

		        JOptionPane.showMessageDialog(
		            null,
		            "Asignación realizada");
		    }
		});
		
		JLabel lblAsignaciones =
		        new JLabel("Asignaciones actuales");

		lblAsignaciones.setForeground(Color.WHITE);
		lblAsignaciones.setBounds(
		        20, 260, 200, 20);

		panelAsignaciones.add(lblAsignaciones);

		String[] columnasAsignaciones = {
		    "Entrenador",
		    "Miembro",
		    "ID Miembro"
		};

		Object[][] datosAsignaciones =
		        AdminServicioGim
		        .todasLasAsignaciones();

		tablaAsignaciones =
		        new JTable(
		            datosAsignaciones,
		            columnasAsignaciones);

		JScrollPane scrollAsignaciones =
		        new JScrollPane(tablaAsignaciones);

		scrollAsignaciones.setBounds(
		        20, 290, 500, 180);

		panelAsignaciones.add(
		        scrollAsignaciones);
		
		JButton btnQuitar =
		        new JButton(
		            "QUITAR ASIGNACIÓN");

		btnQuitar.setBounds(
		        550, 290, 180, 30);

		panelAsignaciones.add(btnQuitar);
		
		btnQuitar.addActionListener(
			    new ActionListener() {

			        public void actionPerformed(
			                ActionEvent e) {

			            int fila =
			                tablaAsignaciones
			                .getSelectedRow();

			            if(fila == -1) {

			                JOptionPane.showMessageDialog(
			                    null,
			                    "Selecciona una asignación");

			                return;
			            }

			            int idMiembro =
			                (int) tablaAsignaciones
			                .getValueAt(fila, 2);

			            AdminServicioGim
			                .quitarAsignacion(idMiembro);

			            refrescarTablaAsignaciones();
			        }
			});
		
		
		JLabel lblTotalMiembros = new JLabel("Total de miembros: " + AdminServicioGim.totalMiembros());
		lblTotalMiembros.setForeground(new Color(255, 255, 255));
		lblTotalMiembros.setBounds(20, 20, 200, 14);
		panelReportes.add(lblTotalMiembros);

		JLabel lblPagosPendientes = new JLabel("Pagos pendientes: " + AdminServicioGim.pagosPendientes());
		lblPagosPendientes.setForeground(new Color(255, 255, 255));
		lblPagosPendientes.setBounds(267, 20, 200, 14);
		panelReportes.add(lblPagosPendientes);

		JLabel lblPagosAlDia = new JLabel("Pagos al día: " + AdminServicioGim.pagosAlDia());
		lblPagosAlDia.setForeground(new Color(255, 255, 255));
		lblPagosAlDia.setBounds(521, 20, 200, 14);
		panelReportes.add(lblPagosAlDia);
		
		// ── PANEL USUARIOS ──
		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setForeground(new Color(255, 255, 255));
		lblNombre.setBounds(20, 20, 80, 14);
		panelMiembros.add(lblNombre);

		JTextField txtNombre = new JTextField();
		txtNombre.setBounds(100, 17, 150, 20);
		panelMiembros.add(txtNombre);

		JLabel lblUsuario = new JLabel("Usuario:");

		lblUsuario.setForeground(new Color(255, 255, 255));
		lblUsuario.setBounds(270, 20, 80, 14);
		panelMiembros.add(lblUsuario);

		JTextField txtUsuario = new JTextField();
		txtUsuario.setBounds(340, 17, 150, 20);
		panelMiembros.add(txtUsuario);

		JLabel lblContrasena = new JLabel("Contraseña:");
		lblContrasena.setForeground(new Color(255, 255, 255));
		lblContrasena.setBounds(20, 50, 80, 14);
		panelMiembros.add(lblContrasena);

		JPasswordField txtContrasena = new JPasswordField();
		txtContrasena.setBounds(100, 47, 150, 20);
		panelMiembros.add(txtContrasena);
		
		JComboBox<String> cmbRol = new JComboBox<>(new String[]{"miembro", "entrenador", "vendedor"});
		cmbRol.setBounds(510, 17, 150, 20);
		panelMiembros.add(cmbRol);

		JLabel lblRol = new JLabel("Rol:");
		lblRol.setForeground(new Color(255, 255, 255));
		lblRol.setBounds(460, 20, 50, 14);
		panelMiembros.add(lblRol);

		JButton btnRegistrar = new JButton("REGISTRAR USUARIO");
		btnRegistrar.setBounds(20, 96, 200, 25);
		panelMiembros.add(btnRegistrar);
		btnRegistrar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        String nombre = txtNombre.getText();
		        String usuario = txtUsuario.getText();
		        String contrasena = new String(txtContrasena.getPassword());
		        String rol = cmbRol.getSelectedItem().toString();
		        AdminServicioGim.Registrar(nombre, usuario, contrasena, rol);
		        refrescarTabla();
		        JOptionPane.showMessageDialog(null, "Usuario registrado correctamente");
		    }
		});
		
		String[] columnas = {"Usuario", "Rol"};
		Object[][] datos = AdminServicioGim.todosMiembros();
		tablaMiembros = new JTable(datos, columnas);	
		JScrollPane scrollPane = new JScrollPane(tablaMiembros);
		scrollPane.setBounds(20, 132, 740, 264);
		panelMiembros.add(scrollPane);
		
		JButton btnEliminar = new JButton("ELIMINAR MIEMBRO");
		btnEliminar.setBounds(20, 407, 180, 25);
		panelMiembros.add(btnEliminar);
		
		btnEliminar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        int fila = tablaMiembros.getSelectedRow();
		        if (fila == -1) {
		            JOptionPane.showMessageDialog(null, "Selecciona un miembro primero");
		        } else {
		        	String usuario = tablaMiembros.getValueAt(fila, 0).toString();
		            AdminServicioGim.eliminarMiembro(usuario);
		            refrescarTabla();
		            JOptionPane.showMessageDialog(null, "Miembro eliminado correctamente");
		        }
		    }
		});

		
		tabbedPane.setOpaque(false);
		tabbedPane.setBackground(new Color(10, 20, 50));
		tabbedPane.setForeground(new Color(255, 255, 255));
		
		UIManager.put("TabbedPane.contentAreaColor", new Color(10, 20, 50));
		UIManager.put("TabbedPane.selected", new Color(10, 20, 50));

	}
	
	private void refrescarTabla() {
	    String[] columnas = {"Usuario", "Rol"};
	    Object[][] datos = AdminServicioGim.todosMiembros();
	    tablaMiembros.setModel(new javax.swing.table.DefaultTableModel(datos, columnas));
	}

	private void refrescarTablaPaquetes() {
	    String[] columnas = {"ID", "Nombre", "Precio"};
	    Object[][] datos = AdminServicioGim.todosLosPaquetes();
	    tablaPaquetes.setModel(new javax.swing.table.DefaultTableModel(datos, columnas));
	}
	
	private void refrescarTablaAsignaciones() {

	    String[] columnas = {
	        "Entrenador",
	        "Miembro",
	        "ID Miembro"
	    };

	    Object[][] datos =
	        AdminServicioGim.todasLasAsignaciones();

	    tablaAsignaciones.setModel(
	        new javax.swing.table.DefaultTableModel(
	            datos,
	            columnas));
	}

}