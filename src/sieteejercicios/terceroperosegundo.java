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
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class terceroperosegundo {

	private JFrame frmEjercicico;
	private JTextField textField;
	private JLabel etiTexto;
	private JButton btnVaciar;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					terceroperosegundo window = new terceroperosegundo();
					window.frmEjercicico.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public terceroperosegundo() {
		initialize();
	}

	private void initialize() {
		frmEjercicico = new JFrame();
		frmEjercicico.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\audel\\Downloads\\Anime Girl Red Eye Live Wallpaper.jpg"));
		frmEjercicico.setTitle("EJERCICIO 3");
		frmEjercicico.setBounds(100, 100, 591, 223);
        frmEjercicico.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmEjercicico.getContentPane().setLayout(null);

		textField = new JTextField();
		textField.setFont(new Font("Arial Black", Font.BOLD, 15));
		textField.setColumns(10);
		textField.setBounds(23, 43, 224, 37);
		frmEjercicico.getContentPane().add(textField);

		etiTexto = new JLabel("");
		etiTexto.setBorder(new LineBorder(new Color(0, 0, 0)));
		etiTexto.setFont(new Font("Arial Black", Font.BOLD, 18));
		etiTexto.setBounds(257, 30, 280, 71);
		frmEjercicico.getContentPane().add(etiTexto);

		btnVaciar = new JButton("Vaciar");
		btnVaciar.setForeground(Color.RED);
		btnVaciar.setFont(new Font("Arial Black", Font.BOLD, 15));
		btnVaciar.setBounds(40, 102, 169, 44);
		frmEjercicico.getContentPane().add(btnVaciar);

		textField.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				String texto = textField.getText();
				etiTexto.setText(texto);
			}
		});

		btnVaciar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textField.setText("");
				etiTexto.setText("");
			}
		});
	}
}
