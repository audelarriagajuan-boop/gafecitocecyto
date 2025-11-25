package sieteejercicios;

import java.awt.EventQueue;
import javax.swing.JFrame;
import java.awt.Toolkit;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;

public class primerejercicio {

	private JFrame frmEjerciccio;
	private JButton btnOcultarNombre;
	private JButton btnVisuNombre;
	private JButton btnOcultarCiudad;
	private JButton btnVisuCiudad;

	private JLabel etiNombre;
	private JLabel etiCiudad;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					primerejercicio window = new primerejercicio();
					window.frmEjerciccio.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public primerejercicio() {
		initialize();
	}

	private void initialize() {
		frmEjerciccio = new JFrame();
		frmEjerciccio.setIconImage(Toolkit.getDefaultToolkit().getImage(
				primerejercicio.class.getResource("")));
		frmEjerciccio.setTitle("EJERCICIO 1");
		frmEjerciccio.setBounds(100, 100, 337, 374);
		frmEjerciccio.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmEjerciccio.getContentPane().setLayout(null);

		etiNombre = new JLabel("ARRIAGA");
		etiNombre.setHorizontalAlignment(SwingConstants.CENTER);
		etiNombre.setFont(new Font("Arial Black", Font.BOLD, 18));
		etiNombre.setBounds(106, 23, 122, 18);
		frmEjerciccio.getContentPane().add(etiNombre);

		etiCiudad = new JLabel("Tecamac");
		etiCiudad.setHorizontalAlignment(SwingConstants.CENTER);
		etiCiudad.setFont(new Font("Arial Black", Font.BOLD, 18));
		etiCiudad.setBounds(106, 51, 122, 26);
        frmEjerciccio.getContentPane().add(etiCiudad);

		btnOcultarNombre = new JButton("Ocultar Nombre");
		btnOcultarNombre.setFont(new Font("Arial Black", Font.BOLD, 16));
		btnOcultarNombre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				etiNombre.setVisible(false);
			}
		});
		btnOcultarNombre.setBounds(47, 88, 240, 42);
		frmEjerciccio.getContentPane().add(btnOcultarNombre);

		btnVisuNombre = new JButton("Visualizar Nombre");
		btnVisuNombre.setFont(new Font("Arial Black", Font.BOLD, 16));
		btnVisuNombre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				etiNombre.setVisible(true);
			}
		});
		btnVisuNombre.setBounds(47, 147, 240, 42);
		frmEjerciccio.getContentPane().add(btnVisuNombre);

		btnOcultarCiudad = new JButton("Ocultar Ciudad");
		btnOcultarCiudad.setFont(new Font("Arial Black", Font.BOLD, 16));
		btnOcultarCiudad.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				etiCiudad.setVisible(false);
			}
		});
		btnOcultarCiudad.setBounds(47, 200, 240, 50);
		frmEjerciccio.getContentPane().add(btnOcultarCiudad);

		btnVisuCiudad = new JButton("Visualizar Ciudad");
		btnVisuCiudad.setFont(new Font("Arial Black", Font.BOLD, 16));
		btnVisuCiudad.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				etiCiudad.setVisible(true);
			}
		});
		btnVisuCiudad.setBounds(47, 261, 240, 42);
		frmEjerciccio.getContentPane().add(btnVisuCiudad);
	}
}
