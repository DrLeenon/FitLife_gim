package pktvistaGim;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import pktLoginServicioGim.LoginServicioGim;

import java.awt.Graphics;
import javax.swing.ImageIcon;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;

public class LoginVistaGim extends JFrame {

    private static final long serialVersionUID = 1L;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    LoginVistaGim frame = new LoginVistaGim();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public LoginVistaGim() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 500);
        setResizable(false);
        setLocationRelativeTo(null);
        
        JPanel contentPane = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon img = new ImageIcon(getClass().getResource("/Imagenes/FondoFitLife.jpeg"));
                g.drawImage(img.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        JPanel panelLogin = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(15, 30, 60, 220));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
            }
        };
        panelLogin.setOpaque(false);
        panelLogin.setLayout(null);
        panelLogin.setBounds(250, 50, 300, 380);
        contentPane.add(panelLogin);
        
        ImageIcon iconOriginal = new ImageIcon(LoginVistaGim.class.getResource("/Imagenes/LogoFitLife.png"));
        Image imagenEscalada = iconOriginal.getImage().getScaledInstance(200, 150, Image.SCALE_SMOOTH);
        JLabel lblLogo = new JLabel(new ImageIcon(imagenEscalada));
        lblLogo.setBounds(50, 10, 200, 150);
        panelLogin.add(lblLogo);
        
        JLabel lblUsuario = new JLabel("USUARIO");
        lblUsuario.setForeground(new Color(255, 255, 255));
        lblUsuario.setBounds(30, 155, 80, 14);
        panelLogin.add(lblUsuario);
        
        JTextField txtUsuario = new JTextField();
        txtUsuario.setBounds(30, 172, 240, 22);
        panelLogin.add(txtUsuario);
        
        JLabel lblContraseña = new JLabel("CONTRASEÑA");
        lblContraseña.setForeground(new Color(255, 255, 255));
        lblContraseña.setBounds(30, 205, 100, 14);
        panelLogin.add(lblContraseña);

        JPasswordField txtContraseña = new JPasswordField();
        txtContraseña.setBounds(30, 222, 240, 22);
        panelLogin.add(txtContraseña);
        
        
        JButton btnIniciar = new JButton("INICIAR SESIÓN");
        btnIniciar.setBounds(30, 280, 240, 30);
        panelLogin.add(btnIniciar);
        
        btnIniciar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String usuario = txtUsuario.getText();
                String contrasena = new String(txtContraseña.getPassword());
                String tipo = LoginServicioGim.verificarSesion(usuario, contrasena);
                
                if (tipo == null) {
                    JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
                } else if (tipo.equals("admin")) {
                    AdminVistaGim adminVista = new AdminVistaGim();
                    adminVista.setVisible(true);
                    dispose();
                } else if (tipo.equals("miembro")) {
                    MiembroVistaGim miembroVista = new MiembroVistaGim(usuario);
                    miembroVista.setVisible(true);
                    dispose();
                } else if (tipo.equals("entrenador")) {
                    EntrenadorVistaGim entrenadorVista = new EntrenadorVistaGim(usuario);
                    entrenadorVista.setVisible(true);
                    dispose();
              
                    
                } else if (tipo.equals("vendedor")) {
                    VendedorVistaGim vendedorVista = new VendedorVistaGim(usuario);
                    vendedorVista.setVisible(true);
                    dispose();
                }
            }
        });
    }
}