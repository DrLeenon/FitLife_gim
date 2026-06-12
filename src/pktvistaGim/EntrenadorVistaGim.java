package pktvistaGim;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

import pktLoginServicioGim.EntrenadorServicioGim;

import java.awt.Color;
import java.awt.BorderLayout;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.UIManager;

public class EntrenadorVistaGim extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EntrenadorVistaGim frame = new EntrenadorVistaGim("prueba");
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public EntrenadorVistaGim(String usuario) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		setResizable(false);
		setLocationRelativeTo(null);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
		contentPane.setBackground(new Color(10, 20, 50));
		contentPane.setLayout(null);
		setContentPane(contentPane);
		
		contentPane.setLayout(new BorderLayout());

		JTabbedPane tabbedPane = new JTabbedPane();
		contentPane.add(tabbedPane, BorderLayout.CENTER);

		// ── PESTAÑA: MIS MIEMBROS ──
		JPanel panelMiembros = new JPanel();
		panelMiembros.setLayout(null);
		panelMiembros.setOpaque(false);
		tabbedPane.addTab("Mis Miembros", panelMiembros);
		
		String[] columnas = {"Nombre", "Usuario"};
		Object[][] datos = EntrenadorServicioGim.miembrosDeEntrenador(usuario);
		JTable tablaMiembros = new JTable(datos, columnas);
		JScrollPane scrollPane = new JScrollPane(tablaMiembros);
		scrollPane.setBounds(20, 20, 740, 400);
		panelMiembros.add(scrollPane);

		// ── PESTAÑA: RUTINAS ──
		JPanel panelRutinas = new JPanel();
		panelRutinas.setLayout(null);
		panelRutinas.setOpaque(false);
		tabbedPane.addTab("Rutinas", panelRutinas);
		
		JLabel lblSeleccionar = new JLabel("Seleccionar miembro:");
		lblSeleccionar.setForeground(new Color(255, 255, 255));
		lblSeleccionar.setBounds(20, 20, 150, 14);
		panelRutinas.add(lblSeleccionar);

		JComboBox<String> cmbMiembros = new JComboBox<>();
		cmbMiembros.setBounds(170, 17, 200, 22);
		panelRutinas.add(cmbMiembros);
		Object[][] miembros = EntrenadorServicioGim.miembrosDeEntrenador(usuario);
		for (Object[] fila : miembros) {
		    cmbMiembros.addItem(fila[1].toString());
		}

		// Fila 1: Lunes, Martes, Miércoles
		JLabel lblLunes = new JLabel("Lunes");
		lblLunes.setForeground(Color.WHITE);
		lblLunes.setBounds(20, 50, 80, 14);
		panelRutinas.add(lblLunes);
		JTextArea txtLunes = new JTextArea();
		txtLunes.setLineWrap(true);
		JScrollPane scrollLunes = new JScrollPane(txtLunes);
		scrollLunes.setBounds(20, 67, 230, 120);
		panelRutinas.add(scrollLunes);

		JLabel lblMartes = new JLabel("Martes");
		lblMartes.setForeground(Color.WHITE);
		lblMartes.setBounds(265, 50, 80, 14);
		panelRutinas.add(lblMartes);
		JTextArea txtMartes = new JTextArea();        // FIX: ahora tiene JTextArea
		txtMartes.setLineWrap(true);
		JScrollPane scrollMartes = new JScrollPane(txtMartes);
		scrollMartes.setBounds(265, 67, 230, 120);
		panelRutinas.add(scrollMartes);

		JLabel lblMiercoles = new JLabel("Miércoles");
		lblMiercoles.setForeground(Color.WHITE);
		lblMiercoles.setBounds(510, 50, 80, 14);
		panelRutinas.add(lblMiercoles);
		JTextArea txtMiercoles = new JTextArea();     // FIX: ahora tiene JTextArea
		txtMiercoles.setLineWrap(true);
		JScrollPane scrollMiercoles = new JScrollPane(txtMiercoles);
		scrollMiercoles.setBounds(510, 67, 230, 120);
		panelRutinas.add(scrollMiercoles);

		// Fila 2: Jueves, Viernes, Sábado
		JLabel lblJueves = new JLabel("Jueves");
		lblJueves.setForeground(Color.WHITE);
		lblJueves.setBounds(20, 200, 80, 14);
		panelRutinas.add(lblJueves);
		JTextArea txtJueves = new JTextArea();        // FIX: ahora tiene JTextArea
		txtJueves.setLineWrap(true);
		JScrollPane scrollJueves = new JScrollPane(txtJueves);
		scrollJueves.setBounds(20, 217, 230, 120);
		panelRutinas.add(scrollJueves);

		JLabel lblViernes = new JLabel("Viernes");
		lblViernes.setForeground(Color.WHITE);
		lblViernes.setBounds(265, 200, 80, 14);
		panelRutinas.add(lblViernes);
		JTextArea txtViernes = new JTextArea();
		txtViernes.setLineWrap(true);
		JScrollPane scrollViernes = new JScrollPane(txtViernes);
		scrollViernes.setBounds(265, 217, 230, 120);
		panelRutinas.add(scrollViernes);

		JLabel lblSabado = new JLabel("Sábado");
		lblSabado.setForeground(Color.WHITE);
		lblSabado.setBounds(510, 200, 80, 14);
		panelRutinas.add(lblSabado);
		JTextArea txtSabado = new JTextArea();
		txtSabado.setLineWrap(true);
		JScrollPane scrollSabado = new JScrollPane(txtSabado);
		scrollSabado.setBounds(510, 217, 230, 120);
		panelRutinas.add(scrollSabado);

		// Fila 3: Domingo
		JLabel lblDomingo = new JLabel("Domingo");
		lblDomingo.setForeground(Color.WHITE);
		lblDomingo.setBounds(20, 350, 80, 14);
		panelRutinas.add(lblDomingo);
		JTextArea txtDomingo = new JTextArea();       // FIX: ahora tiene JTextArea
		txtDomingo.setLineWrap(true);
		JScrollPane scrollDomingo = new JScrollPane(txtDomingo);
		scrollDomingo.setBounds(20, 367, 230, 100);
		panelRutinas.add(scrollDomingo);

		// Botón guardar
		JButton btnGuardarRutina = new JButton("GUARDAR RUTINA");
		btnGuardarRutina.setBounds(510, 390, 230, 30);
		panelRutinas.add(btnGuardarRutina);
		
		btnGuardarRutina.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        if (cmbMiembros.getSelectedItem() == null) {
		            JOptionPane.showMessageDialog(
		                null,
		                "No tienes miembros asignados."
		            );
		            return;
		        }

		        String miembro = cmbMiembros.getSelectedItem().toString();

		        String rutina = "Lunes: " + txtLunes.getText() + "\n" +
		                       "Martes: " + txtMartes.getText() + "\n" +
		                       "Miércoles: " + txtMiercoles.getText() + "\n" +
		                       "Jueves: " + txtJueves.getText() + "\n" +
		                       "Viernes: " + txtViernes.getText() + "\n" +
		                       "Sábado: " + txtSabado.getText() + "\n" +
		                       "Domingo: " + txtDomingo.getText();

		        EntrenadorServicioGim.guardarRutina(miembro, rutina);

		        JOptionPane.showMessageDialog(
		            null,
		            "Rutina guardada correctamente"
		        );
		    }
		});

		// ── PESTAÑA: ASISTENCIAS ──
		JPanel panelAsistencias = new JPanel();
		panelAsistencias.setLayout(null);
		panelAsistencias.setOpaque(false);
		tabbedPane.addTab("Asistencias", panelAsistencias);
		
		JLabel lblSeleccionarAsistencia = new JLabel("Seleccionar miembro:");
		lblSeleccionarAsistencia.setForeground(new Color(255, 255, 255));
		lblSeleccionarAsistencia.setBounds(20, 20, 150, 14);
		panelAsistencias.add(lblSeleccionarAsistencia);

		JComboBox<String> cmbMiembrosAsistencia = new JComboBox<>();
		cmbMiembrosAsistencia.setBounds(170, 17, 200, 22);
		panelAsistencias.add(cmbMiembrosAsistencia);
		Object[][] miembrosAsistencia = EntrenadorServicioGim.miembrosDeEntrenador(usuario);
		for (Object[] fila : miembrosAsistencia) {
		    cmbMiembrosAsistencia.addItem(fila[1].toString());
		}

		JButton btnRegistrarAsistencia = new JButton("REGISTRAR ASISTENCIA");
		btnRegistrarAsistencia.setBounds(20, 60, 200, 30);
		panelAsistencias.add(btnRegistrarAsistencia);

		btnRegistrarAsistencia.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        if (cmbMiembrosAsistencia.getSelectedItem() == null) {
		            JOptionPane.showMessageDialog(
		                null,
		                "No tienes miembros asignados."
		            );
		            return;
		        }

		        String miembro =
		            cmbMiembrosAsistencia.getSelectedItem().toString();

		        EntrenadorServicioGim.registrarAsistencia(miembro);

		        JOptionPane.showMessageDialog(
		            null,
		            "Asistencia registrada correctamente"
		        );
		    }
		});
		tabbedPane.setOpaque(false);
		tabbedPane.setBackground(new Color(10, 20, 50));
		tabbedPane.setForeground(new Color(255, 255, 255));
		UIManager.put("TabbedPane.contentAreaColor", new Color(10, 20, 50));
		UIManager.put("TabbedPane.selected", new Color(10, 20, 50));
	}
}