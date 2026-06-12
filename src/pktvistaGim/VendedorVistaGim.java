package pktvistaGim;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.table.DefaultTableModel;

import pktLoginServicioGim.VendedorServicioGim;

public class VendedorVistaGim extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VendedorVistaGim frame = new VendedorVistaGim("prueba");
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
	public VendedorVistaGim(String usuario) {
	    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    setBounds(100, 100, 800, 600);
	    setResizable(false);
	    setLocationRelativeTo(null);
	    
	    contentPane = new JPanel();
	    contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
	    contentPane.setBackground(new Color(10, 20, 50));
	    contentPane.setLayout(null);
	    setContentPane(contentPane);
	    
	    JLabel lblMiembros = new JLabel("Lista de Miembros:");
        lblMiembros.setForeground(new Color(255, 255, 255));
        lblMiembros.setBounds(20, 20, 150, 14);
        contentPane.add(lblMiembros);

        String[] columnas = {"Nombre", "Usuario", "Estado Pago", "Paquete"};
        Object[][] datos = VendedorServicioGim.miembrosConPaquete();
        JTable tablaMiembros = new JTable(datos, columnas);
        JScrollPane scrollPane = new JScrollPane(tablaMiembros);
        scrollPane.setBounds(20, 40, 740, 300);
        contentPane.add(scrollPane);

        JButton btnPago = new JButton("MARCAR PAGO");
        btnPago.setBounds(20, 360, 200, 30);
        contentPane.add(btnPago);

        btnPago.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int fila = tablaMiembros.getSelectedRow();
                if (fila == -1) {
                    JOptionPane.showMessageDialog(null, "Selecciona un miembro primero");
                } else {
                    String miembro = tablaMiembros.getValueAt(fila, 1).toString();
                    VendedorServicioGim.registrarPago(miembro);
                    
                    Object[][] datosActualizados =
                            VendedorServicioGim.miembrosConPaquete();

                        tablaMiembros.setModel(new DefaultTableModel(datosActualizados,columnas)
                        );
                    JOptionPane.showMessageDialog(null, "Pago registrado correctamente");
                }
            }
        });
    }
}	

