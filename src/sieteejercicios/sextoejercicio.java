package sieteejercicios;

import javax.swing.JFrame;
import java.awt.EventQueue;
import java.awt.Toolkit;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Color;
import javax.swing.border.LineBorder;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class sextoejercicio {

	private JFrame frmEjercicio;
	private JLabel lblElias;

	private int labelWidth = 122;
	private int labelHeight = 41;
	private int buttonWidth = 105;
	private int buttonHeight = 44;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					sextoejercicio window = new sextoejercicio();
					window.frmEjercicio.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public sextoejercicio() {
		initialize();
	}

	private void initialize() {
		frmEjercicio = new JFrame();
		frmEjercicio.setTitle("EJERCICIO 6");
		frmEjercicio.setIconImage(Toolkit.getDefaultToolkit().getImage(sextoejercicio.class.getResource("")));
		frmEjercicio.setBounds(100, 100, 720, 325);
		frmEjercicio.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmEjercicio.getContentPane().setLayout(null);

		lblElias = new JLabel("ARRIAGA");
		lblElias.setOpaque(true);
		lblElias.setHorizontalAlignment(SwingConstants.CENTER);
		lblElias.setForeground(Color.BLACK);
		lblElias.setFont(new Font("Arial", Font.BOLD, 27));
		lblElias.setBorder(new LineBorder(Color.BLACK));
		lblElias.setBackground(Color.RED);
		lblElias.setBounds(213, 98, 157, 41);
        frmEjercicio.getContentPane().add(lblElias);

		JButton btnEtiqueta = new JButton("Esquina");
		btnEtiqueta.setForeground(new Color(123, 104, 238));
		btnEtiqueta.setFont(new Font("Arial Black", Font.BOLD, 15));
		btnEtiqueta.setBounds(40, 215, buttonWidth, buttonHeight);
		frmEjercicio.getContentPane().add(btnEtiqueta);

		btnEtiqueta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lblElias.setLocation(0, 0);
			}
		});

		JButton btnCentro = new JButton("Centro");
		btnCentro.setForeground(new Color(123, 104, 238));
		btnCentro.setFont(new Font("Arial Black", Font.BOLD, 15));
		btnCentro.setBounds(155, 215, buttonWidth, buttonHeight);
		frmEjercicio.getContentPane().add(btnCentro);

		btnCentro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int frameWidth = frmEjercicio.getContentPane().getWidth();
				int frameHeight = frmEjercicio.getContentPane().getHeight();
				int x = (frameWidth - lblElias.getWidth()) / 2;
				int y = (frameHeight - lblElias.getHeight()) / 3;
				lblElias.setLocation(x, y);
			}
		});

		JButton btnGodzilla = new JButton("Chute");
		btnGodzilla.setForeground(new Color(123, 104, 238));
		btnGodzilla.setFont(new Font("Arial Black", Font.BOLD, 15));
		btnGodzilla.setBounds(270, 215, buttonWidth, buttonHeight);
		frmEjercicio.getContentPane().add(btnGodzilla);

		btnGodzilla.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int newWidth = lblElias.getWidth() + 20;
				int newHeight = lblElias.getHeight() + 10;
				lblElias.setSize(newWidth, newHeight);
			}
		});

		JButton btnAntman = new JButton("Guardianacional");
		btnAntman.setForeground(new Color(123, 104, 238));
		btnAntman.setFont(new Font("Arial Black", Font.BOLD, 15));
		btnAntman.setBounds(385, 215, 186, 44);
		frmEjercicio.getContentPane().add(btnAntman);

		btnAntman.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int newWidth = lblElias.getWidth() - 20;
				int newHeight = lblElias.getHeight() - 10;
				if (newWidth > 20 && newHeight > 10) {
					lblElias.setSize(newWidth, newHeight);
				}
			}
		});

		addMouseHoverEffect(btnEtiqueta);
		addMouseHoverEffect(btnCentro);
		addMouseHoverEffect(btnGodzilla);
		addMouseHoverEffect(btnAntman);
	}

	private void addMouseHoverEffect(JButton button) {
		button.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				button.setSize(button.getWidth() + 10, button.getHeight() + 5);
			}

			public void mouseExited(MouseEvent e) {
				button.setSize(buttonWidth, buttonHeight);
			}
		});
	}
}
