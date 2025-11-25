package Herencia;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.*;
import java.awt.Color;

public class Carros {

	private JFrame frmCarrosRunRun;
	private JTextField txtModelo;
	private JTextField txtMotor;
	private JTextField txtTransmision;
	private JTextField txtColor;
	private JTextField txtVelocidadMax;
	private JTable tblCarro;
	private JTextField txtMarca;
	private JComboBox<String> cmbCombustible;
	DefaultTableModel model = new DefaultTableModel();
	private JButton btnAgregar;
	private JButton btnBorrar;
	private JButton btnActualizar;
	private JButton btnEliminar;

	String[][] carros = new String[100][7];
	int index = 0;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Carros window = new Carros();
					window.frmCarrosRunRun.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Carros() {
		initialize();
	}

	private void initialize() {
		frmCarrosRunRun = new JFrame();
		frmCarrosRunRun.setTitle("Carros Run Run");
		frmCarrosRunRun.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\alumno.SC2-PC12.001\\Documents\\signos\\libra.jpg"));
		frmCarrosRunRun.setBounds(100, 100, 1051, 320);
		frmCarrosRunRun.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmCarrosRunRun.setLocationRelativeTo(null);
		frmCarrosRunRun.getContentPane().setLayout(null);

		JLabel lblMarca = new JLabel("Marca");
		lblMarca.setForeground(Color.DARK_GRAY);
		lblMarca.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblMarca.setBounds(10, 11, 75, 14);
		frmCarrosRunRun.getContentPane().add(lblMarca);

		txtMarca = new JTextField();
		txtMarca.setForeground(Color.BLUE);
		txtMarca.setBounds(148, 11, 189, 20);
		frmCarrosRunRun.getContentPane().add(txtMarca);
		txtMarca.setColumns(10);

		JLabel lblModelo = new JLabel("Modelo");
		lblModelo.setForeground(Color.DARK_GRAY);
		lblModelo.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblModelo.setBounds(10, 36, 75, 14);
		frmCarrosRunRun.getContentPane().add(lblModelo);

		JLabel lblMotor = new JLabel("Motor");
		lblMotor.setForeground(Color.DARK_GRAY);
		lblMotor.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblMotor.setBounds(10, 61, 75, 14);
		frmCarrosRunRun.getContentPane().add(lblMotor);

		JLabel lblCombustible = new JLabel("Combustible");
		lblCombustible.setForeground(Color.DARK_GRAY);
		lblCombustible.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblCombustible.setBounds(10, 86, 120, 14);
		frmCarrosRunRun.getContentPane().add(lblCombustible);

		JLabel lblTransmision = new JLabel("Transmisión");
		lblTransmision.setForeground(Color.DARK_GRAY);
		lblTransmision.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblTransmision.setBounds(10, 111, 110, 14);
		frmCarrosRunRun.getContentPane().add(lblTransmision);

		JLabel lblColor = new JLabel("Color");
		lblColor.setForeground(Color.DARK_GRAY);
		lblColor.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblColor.setBounds(10, 136, 123, 14);
		frmCarrosRunRun.getContentPane().add(lblColor);

		JLabel lblVelocidadMax = new JLabel("Velocidad máx");
		lblVelocidadMax.setForeground(Color.DARK_GRAY);
		lblVelocidadMax.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblVelocidadMax.setBounds(10, 161, 150, 14);
		frmCarrosRunRun.getContentPane().add(lblVelocidadMax);

		txtModelo = new JTextField();
		txtModelo.setForeground(Color.BLUE);
		txtModelo.setColumns(10);
		txtModelo.setBounds(148, 36, 189, 20);
		frmCarrosRunRun.getContentPane().add(txtModelo);

		txtMotor = new JTextField();
		txtMotor.setForeground(Color.BLUE);
		txtMotor.setColumns(10);
		txtMotor.setBounds(148, 61, 189, 20);
		frmCarrosRunRun.getContentPane().add(txtMotor);

		txtTransmision = new JTextField();
		txtTransmision.setForeground(Color.BLUE);
		txtTransmision.setColumns(10);
		txtTransmision.setBounds(148, 111, 189, 20);
		frmCarrosRunRun.getContentPane().add(txtTransmision);

		txtColor = new JTextField();
		txtColor.setForeground(Color.BLUE);
		txtColor.setColumns(10);
		txtColor.setBounds(148, 136, 189, 20);
		frmCarrosRunRun.getContentPane().add(txtColor);

		txtVelocidadMax = new JTextField();
		txtVelocidadMax.setForeground(Color.BLUE);
		txtVelocidadMax.setColumns(10);
		txtVelocidadMax.setBounds(148, 161, 189, 20);
		frmCarrosRunRun.getContentPane().add(txtVelocidadMax);

		cmbCombustible = new JComboBox<>();
		cmbCombustible.setForeground(Color.BLUE);
		cmbCombustible.setModel(new DefaultComboBoxModel<>(new String[] { "Gasolina", "Diesel", "Híbrido", "Eléctrico", "Gas LP" }));
		cmbCombustible.setBounds(148, 85, 189, 22);
		frmCarrosRunRun.getContentPane().add(cmbCombustible);

		JScrollPane scrCarro = new JScrollPane();
		scrCarro.setBounds(375, 11, 650, 227);
		frmCarrosRunRun.getContentPane().add(scrCarro);

		tblCarro = new JTable();
		model.addColumn("INDEX");
		model.addColumn("Marca");
		model.addColumn("Modelo");
		model.addColumn("Motor");
		model.addColumn("Combustible");
		model.addColumn("Transmisión");
		model.addColumn("Color");
		model.addColumn("Velocidad Máx");
		tblCarro.setModel(model);
		scrCarro.setViewportView(tblCarro);


		tblCarro.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				int fila = tblCarro.getSelectedRow();
				if (fila >= 0) {
					txtMarca.setText(model.getValueAt(fila, 1).toString());
					txtModelo.setText(model.getValueAt(fila, 2).toString());
					txtMotor.setText(model.getValueAt(fila, 3).toString());
					cmbCombustible.setSelectedItem(model.getValueAt(fila, 4).toString());
					txtTransmision.setText(model.getValueAt(fila, 5).toString());
					txtColor.setText(model.getValueAt(fila, 6).toString());
					txtVelocidadMax.setText(model.getValueAt(fila, 7).toString());
				}
			}
		});

		btnAgregar = new JButton("Agregar");
		btnAgregar.setForeground(Color.RED);
		btnAgregar.setBounds(31, 204, 89, 23);
		frmCarrosRunRun.getContentPane().add(btnAgregar);

		btnBorrar = new JButton("Borrar");
		btnBorrar.setForeground(Color.RED);
		btnBorrar.setBounds(183, 204, 89, 23);
		frmCarrosRunRun.getContentPane().add(btnBorrar);

		btnActualizar = new JButton("Actualizar");
		btnActualizar.setForeground(Color.RED);
		btnActualizar.setBounds(183, 238, 110, 23);
		frmCarrosRunRun.getContentPane().add(btnActualizar);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.setForeground(Color.RED);
		btnEliminar.setBounds(31, 238, 89, 23);
		frmCarrosRunRun.getContentPane().add(btnEliminar);

		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String marca = txtMarca.getText();
				String modelo = txtModelo.getText();
				String motor = txtMotor.getText();
				String combustible = cmbCombustible.getSelectedItem().toString();
				String transmision = txtTransmision.getText();
				String color = txtColor.getText();
				String velocidad = txtVelocidadMax.getText();

				carros[index][0] = marca;
				carros[index][1] = modelo;
				carros[index][2] = motor;
				carros[index][3] = combustible;
				carros[index][4] = transmision;
				carros[index][5] = color;
				carros[index][6] = velocidad;

				model.addRow(new Object[] { index + 1, marca, modelo, motor, combustible, transmision, color, velocidad });

				index++;
				limpiarCampos();
			}
		});

		btnBorrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int fila = tblCarro.getSelectedRow();
				if (fila >= 0) {
					model.removeRow(fila);
					JOptionPane.showMessageDialog(null, "Carro eliminado correctamente.");
				} else {
					JOptionPane.showMessageDialog(null, "Selecciona una fila para borrar.");
				}
			}
		});

		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int fila = tblCarro.getSelectedRow();
				if (fila >= 0) {
					int confirm = JOptionPane.showConfirmDialog(null, "¿Seguro gafesitos , que deseas eliminar este carro?", "eliminado", JOptionPane.YES_NO_OPTION);
					if (confirm == JOptionPane.YES_OPTION) {
						model.removeRow(fila);
						limpiarCampos();
						JOptionPane.showMessageDialog(null, "consola  eliminada");
					}
				} else {
					JOptionPane.showMessageDialog(null, "Selecciona una fila para eliminar.");
				}
			}
		});

		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int fila = tblCarro.getSelectedRow();
				if (fila >= 0) {
					model.setValueAt(txtMarca.getText(), fila, 1);
					model.setValueAt(txtModelo.getText(), fila, 2);
					model.setValueAt(txtMotor.getText(), fila, 3);
					model.setValueAt(cmbCombustible.getSelectedItem().toString(), fila, 4);
					model.setValueAt(txtTransmision.getText(), fila, 5);
					model.setValueAt(txtColor.getText(), fila, 6);
					model.setValueAt(txtVelocidadMax.getText(), fila, 7);

					JOptionPane.showMessageDialog(null, "Carro actualizado correctamente.");
					limpiarCampos();
				} else {
					JOptionPane.showMessageDialog(null, "Selecciona una fila para actualizar.");
				}
			}
		});
	}

	private void limpiarCampos() {
		txtMarca.setText("");
		txtModelo.setText("");
		txtMotor.setText("");
		txtTransmision.setText("");
		txtColor.setText("");
		txtVelocidadMax.setText("");
		cmbCombustible.setSelectedIndex(0);
	}
}