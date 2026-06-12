package pktvistaGim;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import pktLoginServicioGim.MiembroServicioGim;
import pktLoginServicioGim.AdminServicioGim;

import java.awt.Color;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import javax.swing.JTabbedPane;
import javax.swing.UIManager;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
 class MiembroVistaGim extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MiembroVistaGim frame = new MiembroVistaGim("prueba");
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
	public MiembroVistaGim(String usuario) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		setResizable(false);
		setLocationRelativeTo(null);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
		contentPane.setBackground(new Color(10, 20, 50));
		contentPane.setLayout(new BorderLayout());
		setContentPane(contentPane);

		JTabbedPane tabbedPane = new JTabbedPane();
		contentPane.add(tabbedPane, BorderLayout.CENTER);

		// ── PESTAÑA: MI RUTINA ──
		JPanel panelRutina = new JPanel();
		panelRutina.setLayout(null);
		panelRutina.setOpaque(false);
		tabbedPane.addTab("Mi Rutina", panelRutina);

		// Estado de pago
		JLabel lblPago = new JLabel("Cargando estado de pago...");
		lblPago.setForeground(new Color(255, 255, 255));
		lblPago.setBounds(550, 10, 230, 20);
		panelRutina.add(lblPago);

		String estadoPago = MiembroServicioGim.CestadoPago(usuario);
		if (estadoPago != null && estadoPago.equals("Pagado")) {
		    lblPago.setText("✓ Pago al día");
		    lblPago.setForeground(new Color(0, 255, 0));
		} else {
		    lblPago.setText("✗ Pago pendiente");
		    lblPago.setForeground(new Color(255, 0, 0));
		}

		// Obtener rutina completa y parsear por día
		String rutinaCompleta = MiembroServicioGim.obtenerRutina(usuario);
		String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
		java.util.Map<String, String> rutinaMap = new java.util.LinkedHashMap<>();
		for (String dia : dias) rutinaMap.put(dia, "Sin rutina asignada");

		if (rutinaCompleta != null) {
		    // La rutina viene como "Lunes: ...\nMartes: ...\n..."
		    String[] lineas = rutinaCompleta.split("\n");
		    for (String linea : lineas) {
		        for (String dia : dias) {
		            if (linea.startsWith(dia + ":")) {
		                rutinaMap.put(dia, linea.substring((dia + ":").length()).trim());
		                break;
		            }
		        }
		    }
		}

		// Fila 1: Lunes, Martes, Miércoles
		int[] xPos = {20, 265, 510};
		String[] fila1 = {"Lunes", "Martes", "Miércoles"};
		for (int i = 0; i < fila1.length; i++) {
		    String dia = fila1[i];
		    JLabel lbl = new JLabel(dia);
		    lbl.setForeground(Color.WHITE);
		    lbl.setBounds(xPos[i], 40, 80, 14);
		    panelRutina.add(lbl);

		    JTextArea txt = new JTextArea(rutinaMap.get(dia));
		    txt.setEditable(false);
		    txt.setLineWrap(true);
		    txt.setBackground(new Color(20, 40, 80));
		    txt.setForeground(Color.WHITE);
		    JScrollPane scroll = new JScrollPane(txt);
		    scroll.setBounds(xPos[i], 57, 230, 120);
		    panelRutina.add(scroll);
		}

		// Fila 2: Jueves, Viernes, Sábado
		String[] fila2 = {"Jueves", "Viernes", "Sábado"};
		for (int i = 0; i < fila2.length; i++) {
		    String dia = fila2[i];
		    JLabel lbl = new JLabel(dia);
		    lbl.setForeground(Color.WHITE);
		    lbl.setBounds(xPos[i], 190, 80, 14);
		    panelRutina.add(lbl);

		    JTextArea txt = new JTextArea(rutinaMap.get(dia));
		    txt.setEditable(false);
		    txt.setLineWrap(true);
		    txt.setBackground(new Color(20, 40, 80));
		    txt.setForeground(Color.WHITE);
		    JScrollPane scroll = new JScrollPane(txt);
		    scroll.setBounds(xPos[i], 207, 230, 120);
		    panelRutina.add(scroll);
		}

		// Fila 3: Domingo
		JLabel lblDomingo = new JLabel("Domingo");
		lblDomingo.setForeground(Color.WHITE);
		lblDomingo.setBounds(20, 340, 80, 14);
		panelRutina.add(lblDomingo);

		JTextArea txtDomingo = new JTextArea(rutinaMap.get("Domingo"));
		txtDomingo.setEditable(false);
		txtDomingo.setLineWrap(true);
		txtDomingo.setBackground(new Color(20, 40, 80));
		txtDomingo.setForeground(Color.WHITE);
		JScrollPane scrollDomingo = new JScrollPane(txtDomingo);
		scrollDomingo.setBounds(20, 357, 230, 100);
		panelRutina.add(scrollDomingo);
		
		JLabel lblPaquete = new JLabel("Selecciona tu paquete:");
		lblPaquete.setForeground(Color.WHITE);
		lblPaquete.setBounds(499, 398, 180, 14);
		panelRutina.add(lblPaquete);
		
		JComboBox<String> cmbPaquetes = new JComboBox<String>();
		cmbPaquetes.setBounds(374, 454, 200, 22);
		panelRutina.add(cmbPaquetes);
		
		JButton btnPaquete = new JButton("ELEGIR PAQUETE");
		btnPaquete.setBounds(619, 454, 150, 22);
		panelRutina.add(btnPaquete);

		Object[][] paquetes = AdminServicioGim.todosLosPaquetes();
		for (Object[] fila : paquetes) {
		    cmbPaquetes.addItem(fila[1].toString() + " - $" + fila[2].toString());
		}
		btnPaquete.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        int indice = cmbPaquetes.getSelectedIndex();

		        if (indice == -1) {
		            JOptionPane.showMessageDialog(null, "Selecciona un paquete");
		            return;
		        }

		        int idPaquete = (int) paquetes[indice][0];

		        MiembroServicioGim.elegirPaquete(usuario, idPaquete);

		        JOptionPane.showMessageDialog(null,
		                "Paquete asignado correctamente");
		    }
		});

		tabbedPane.setOpaque(false);
		tabbedPane.setBackground(new Color(10, 20, 50));
		tabbedPane.setForeground(new Color(255, 255, 255));
		UIManager.put("TabbedPane.contentAreaColor", new Color(10, 20, 50));
		UIManager.put("TabbedPane.selected", new Color(10, 20, 50));
	}
}