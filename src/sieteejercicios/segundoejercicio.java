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
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class segundoejercicio {

	private JFrame frmE;
	private JTextField textField;
	private JButton btnTraspasa1;
	private JButton btnTraspasa2;
	private JLabel etiTexto1;
	private JLabel etiTexto2;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					segundoejercicio window = new segundoejercicio();
					window.frmE.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public segundoejercicio() {
		initialize();
	}

	private void initialize() {
		frmE = new JFrame();
		frmE.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\audel\\Downloads\\images.jpg"));
		frmE.setTitle("EJERCICIO 3");
		frmE.setBounds(100, 100, 685, 358);
        frmE.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmE.getContentPane().setLayout(null);

		textField = new JTextField();
		textField.setFont(new Font("Arial Black", Font.BOLD, 15));
		textField.setBounds(36, 30, 234, 34);
		frmE.getContentPane().add(textField);
		textField.setColumns(10);

		etiTexto1 = new JLabel("");
		etiTexto1.setBorder(new LineBorder(new Color(0, 0, 0)));
		etiTexto1.setFont(new Font("Arial", Font.BOLD, 15));
		etiTexto1.setBounds(330, 61, 234, 70);
		frmE.getContentPane().add(etiTexto1);

		etiTexto2 = new JLabel("");
		etiTexto2.setFont(new Font("Arial", Font.BOLD, 15));
		etiTexto2.setBorder(new LineBorder(new Color(0, 0, 0)));
		etiTexto2.setBounds(330, 157, 234, 75);
		frmE.getContentPane().add(etiTexto2);

		btnTraspasa1 = new JButton("Traspasa 1");
		btnTraspasa1.setFont(new Font("Arial Black", Font.BOLD, 15));
		btnTraspasa1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String texto = textField.getText();
				etiTexto1.setText(texto);
			}
		});
		btnTraspasa1.setBounds(50, 90, 180, 41);
		frmE.getContentPane().add(btnTraspasa1);

		btnTraspasa2 = new JButton("Traspasa 2");
		btnTraspasa2.setFont(new Font("Arial Black", Font.BOLD, 15));
		btnTraspasa2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String texto = textField.getText();
				etiTexto2.setText(texto);
			}
		});
		btnTraspasa2.setBounds(50, 166, 180, 41);
		frmE.getContentPane().add(btnTraspasa2);
	}
}
