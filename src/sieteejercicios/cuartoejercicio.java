package sieteejercicios;

import java.awt.EventQueue;
import javax.swing.JFrame;
import java.awt.Toolkit;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.border.LineBorder;
import java.awt.Color;
import javax.swing.JButton;

public class cuartoejercicio {

	private JFrame frmEjercicio;
	private JTextField txtNombre;
	private JTextField txtCiudad;
	private JLabel etiFrase;
	private JButton btnAceptar;
	private JButton btnDescartar;
	private JButton btnActivar;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					cuartoejercicio window = new cuartoejercicio();
					window.frmEjercicio.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public cuartoejercicio() {
		initialize();
	}

	private void initialize() {
		frmEjercicio = new JFrame();
		frmEjercicio.setTitle("EJERCICIO 4");
		frmEjercicio.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\audel\\Downloads\\Popular Wallpaper for Destop 4k quality.jpg"));
		frmEjercicio.setBounds(100, 100, 711, 321);
		frmEjercicio.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmEjercicio.getContentPane().setLayout(null);

		txtNombre = new JTextField();
		txtNombre.setFont(new Font("Arial Black", Font.BOLD, 15));
		txtNombre.setBounds(10, 26, 202, 33);
		frmEjercicio.getContentPane().add(txtNombre);
		txtNombre.setColumns(10);

		txtCiudad = new JTextField();
		txtCiudad.setFont(new Font("Arial Black", Font.BOLD, 15));
		txtCiudad.setColumns(10);
		txtCiudad.setBounds(10, 79, 202, 33);
		frmEjercicio.getContentPane().add(txtCiudad);

		etiFrase = new JLabel("");
		etiFrase.setBorder(new LineBorder(new Color(0, 0, 0)));
		etiFrase.setFont(new Font("Arial", Font.BOLD, 15));
		etiFrase.setBounds(266, 10, 347, 102);
		frmEjercicio.getContentPane().add(etiFrase);

		btnAceptar = new JButton("Aceptar");
		btnAceptar.setForeground(Color.RED);
		btnAceptar.setFont(new Font("Arial Black", Font.BOLD, 15));
		btnAceptar.setBounds(10, 130, 202, 41);
		frmEjercicio.getContentPane().add(btnAceptar);

		btnDescartar = new JButton("Activar");
		btnDescartar.setForeground(Color.RED);
		btnDescartar.setFont(new Font("Arial Black", Font.BOLD, 15));
		btnDescartar.setBounds(222, 133, 202, 34);
		frmEjercicio.getContentPane().add(btnDescartar);

		btnActivar = new JButton("Descartar");
		btnActivar.setForeground(Color.RED);
		btnActivar.setFont(new Font("Arial Black", Font.BOLD, 15));
		btnActivar.setBounds(434, 134, 202, 32);
		frmEjercicio.getContentPane().add(btnActivar);

		btnAceptar.addActionListener(e -> {
			String nombre = txtNombre.getText();
			String ciudad = txtCiudad.getText();
			String frase = "Usted se llama " + nombre + " y vive en " + ciudad + ".";
			etiFrase.setText(frase);
		});

		btnDescartar.addActionListener(e -> {
			txtNombre.setEnabled(false);
			txtCiudad.setEnabled(false);
			etiFrase.setText("");
		});

		btnActivar.addActionListener(e -> {
			txtNombre.setEnabled(true);
			txtCiudad.setEnabled(true);
			txtNombre.setText("");
			txtCiudad.setText("");
			etiFrase.setText("");
		});
	}
}
