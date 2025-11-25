package sieteejercicios;

import java.awt.EventQueue;
import java.awt.Toolkit;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class quintoejercicio {

	private JFrame frmEjercicio;
	private JLabel etiPal1, etiPal2, etiPal3, etiPal4;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					quintoejercicio window = new quintoejercicio();
					window.frmEjercicio.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public quintoejercicio() {
		initialize();
	}

	private void initialize() {
		frmEjercicio = new JFrame();
        frmEjercicio.setTitle("EJERCICIO 5");
		frmEjercicio.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\audel\\Downloads\\PinDown.io_@truong_dl_1762479860.jpg"));
		frmEjercicio.setBounds(100, 100, 450, 300);
		frmEjercicio.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmEjercicio.getContentPane().setLayout(null);

		etiPal1 = new JLabel("Que onda");
		etiPal1.setFont(new Font("Arial Black", Font.BOLD, 17));
		etiPal1.setBounds(86, 49, 91, 18);
		frmEjercicio.getContentPane().add(etiPal1);

		etiPal2 = new JLabel("Como esta");
		etiPal2.setFont(new Font("Arial Black", Font.BOLD, 17));
		etiPal2.setBounds(89, 77, 122, 20);
		frmEjercicio.getContentPane().add(etiPal2);

		etiPal3 = new JLabel("profe");
		etiPal3.setFont(new Font("Arial Black", Font.BOLD, 17));
		etiPal3.setBounds(187, 48, 66, 18);
		frmEjercicio.getContentPane().add(etiPal3);

		etiPal4 = new JLabel("Todo bien!!");
		etiPal4.setFont(new Font("Arial Black", Font.BOLD, 17));
		etiPal4.setBounds(211, 77, 181, 20);
		frmEjercicio.getContentPane().add(etiPal4);

		JLabel etiOcultar = new JLabel("Ocultar");
		etiOcultar.setForeground(Color.WHITE);
		etiOcultar.setBackground(Color.RED);
		etiOcultar.setOpaque(true);
		etiOcultar.setHorizontalAlignment(SwingConstants.CENTER);
		etiOcultar.setFont(new Font("Arial", Font.BOLD, 27));
		etiOcultar.setBorder(new LineBorder(Color.BLACK));
		etiOcultar.setBounds(110, 131, 181, 57);
		frmEjercicio.getContentPane().add(etiOcultar);

		etiOcultar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				etiPal1.setVisible(false);
				etiPal2.setVisible(false);
				etiPal3.setVisible(false);
				etiPal4.setVisible(false);
			}

			@Override
			public void mouseExited(MouseEvent e) {
				etiPal1.setVisible(true);
				etiPal2.setVisible(true);
				etiPal3.setVisible(true);
				etiPal4.setVisible(true);
			}
		});
	}
}
