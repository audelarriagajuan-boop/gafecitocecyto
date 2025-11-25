package Herencia;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.*;
import java.awt.Color;

public class Aviones {

	private JFrame frmAvionesFlyHigh;
	private JTextField txtModelo;
	private JTextField txtMotor;
	private JTextField txtTipo;
	private JTextField txtAerolinea;
	private JTextField txtVelocidadMax;
	private JTable tblAvion;
	private JTextField txtMarca;
	private JComboBox<String> cmbCombustible;
	DefaultTableModel model = new DefaultTableModel();
	private JButton btnAgregar;
	private JButton btnBorrar;
	private JButton btnActualizar;
	private JButton btnEliminar;

	String[][] aviones = new String[100][7];
	int index = 0;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Aviones window = new Aviones();
					window.frmAvionesFlyHigh.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Aviones() {
		initialize();
	}

	private void initialize() {
		frmAvionesFlyHigh = new JFrame();
		frmAvionesFlyHigh.setTitle("Aviones los Hermanos");
		frmAvionesFlyHigh.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\audel\\Downloads\\images.jpg"));
		frmAvionesFlyHigh.setBounds(100, 100, 1051, 320);
		frmAvionesFlyHigh.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmAvionesFlyHigh.setLocationRelativeTo(null);
		frmAvionesFlyHigh.getContentPane().setLayout(null);

		JLabel lblMarca = new JLabel("Fabricante");
		lblMarca.setForeground(Color.DARK_GRAY);
		lblMarca.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblMarca.setBounds(10, 11, 120, 14);
		frmAvionesFlyHigh.getContentPane().add(lblMarca);

		txtMarca = new JTextField();
		txtMarca.setForeground(Color.BLUE);
		txtMarca.setBounds(148, 11, 189, 20);
		frmAvionesFlyHigh.getContentPane().add(txtMarca);
		txtMarca.setColumns(10);

		JLabel lblModelo = new JLabel("Modelo");
		lblModelo.setForeground(Color.DARK_GRAY);
		lblModelo.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblModelo.setBounds(10, 36, 75, 14);
		frmAvionesFlyHigh.getContentPane().add(lblModelo);

		JLabel lblMotor = new JLabel("Motor");
		lblMotor.setForeground(Color.DARK_GRAY);
		lblMotor.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblMotor.setBounds(10, 61, 75, 14);
		frmAvionesFlyHigh.getContentPane().add(lblMotor);

		JLabel lblCombustible = new JLabel("Combustible");
		lblCombustible.setForeground(Color.DARK_GRAY);
		lblCombustible.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblCombustible.setBounds(10, 86, 120, 14);
		frmAvionesFlyHigh.getContentPane().add(lblCombustible);

		JLabel lblTipo = new JLabel("Tipo de avión");
		lblTipo.setForeground(Color.DARK_GRAY);
		lblTipo.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblTipo.setBounds(10, 111, 140, 14);
		frmAvionesFlyHigh.getContentPane().add(lblTipo);

		JLabel lblAerolinea = new JLabel("Aerolínea");
		lblAerolinea.setForeground(Color.DARK_GRAY);
		lblAerolinea.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblAerolinea.setBounds(10, 136, 123, 14);
		frmAvionesFlyHigh.getContentPane().add(lblAerolinea);

		JLabel lblVelocidadMax = new JLabel("Velocidad máx");
		lblVelocidadMax.setForeground(Color.DARK_GRAY);
		lblVelocidadMax.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblVelocidadMax.setBounds(10, 161, 150, 14);
		frmAvionesFlyHigh.getContentPane().add(lblVelocidadMax);

		txtModelo = new JTextField();
		txtModelo.setForeground(Color.BLUE);
		txtModelo.setColumns(10);
		txtModelo.setBounds(148, 36, 189, 20);
		frmAvionesFlyHigh.getContentPane().add(txtModelo);

		txtMotor = new JTextField();
		txtMotor.setForeground(Color.BLUE);
		txtMotor.setColumns(10);
		txtMotor.setBounds(148, 61, 189, 20);
		frmAvionesFlyHigh.getContentPane().add(txtMotor);

		txtTipo = new JTextField();
		txtTipo.setForeground(Color.BLUE);
		txtTipo.setColumns(10);
		txtTipo.setBounds(148, 111, 189, 20);
		frmAvionesFlyHigh.getContentPane().add(txtTipo);

		txtAerolinea = new JTextField();
		txtAerolinea.setForeground(Color.BLUE);
		txtAerolinea.setColumns(10);
		txtAerolinea.setBounds(148, 136, 189, 20);
		frmAvionesFlyHigh.getContentPane().add(txtAerolinea);

		txtVelocidadMax = new JTextField();
		txtVelocidadMax.setForeground(Color.BLUE);
		txtVelocidadMax.setColumns(10);
		txtVelocidadMax.setBounds(148, 161, 189, 20);
		frmAvionesFlyHigh.getContentPane().add(txtVelocidadMax);

		cmbCombustible = new JComboBox<>();
		cmbCombustible.setForeground(new Color(0, 128, 0));
		cmbCombustible.setModel(new DefaultComboBoxModel<>(new String[] { "Jet A", "Jet A-1", "AvGas", "Biofuel", "Eléctrico" }));
		cmbCombustible.setBounds(148, 85, 189, 22);
		frmAvionesFlyHigh.getContentPane().add(cmbCombustible);

		JScrollPane scrAvion = new JScrollPane();
		scrAvion.setBounds(375, 11, 650, 227);
		frmAvionesFlyHigh.getContentPane().add(scrAvion);

		tblAvion = new JTable();
		model.addColumn("INDEX");
		model.addColumn("Fabricante");
		model.addColumn("Modelo");
		model.addColumn("Motor");
		model.addColumn("Combustible");
		model.addColumn("Tipo");
		model.addColumn("Aerolínea");
		model.addColumn("Velocidad Máx");
		tblAvion.setModel(model);
		scrAvion.setViewportView(tblAvion);

		tblAvion.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				int fila = tblAvion.getSelectedRow();
				if (fila >= 0) {
					txtMarca.setText(model.getValueAt(fila, 1).toString());
					txtModelo.setText(model.getValueAt(fila, 2).toString());
					txtMotor.setText(model.getValueAt(fila, 3).toString());
					cmbCombustible.setSelectedItem(model.getValueAt(fila, 4).toString());
					txtTipo.setText(model.getValueAt(fila, 5).toString());
					txtAerolinea.setText(model.getValueAt(fila, 6).toString());
					txtVelocidadMax.setText(model.getValueAt(fila, 7).toString());
				}
			}
		});

		btnAgregar = new JButton("Agregar");
		btnAgregar.setFont(new Font("Yu Gothic UI Semilight", Font.PLAIN, 14));
		btnAgregar.setForeground(new Color(0, 128, 0));
		btnAgregar.setBounds(31, 204, 89, 23);
		frmAvionesFlyHigh.getContentPane().add(btnAgregar);

		btnBorrar = new JButton("Borrar");
		btnBorrar.setFont(new Font("Yu Gothic UI Semilight", Font.PLAIN, 14));
		btnBorrar.setForeground(new Color(0, 128, 0));
		btnBorrar.setBounds(183, 204, 89, 23);
		frmAvionesFlyHigh.getContentPane().add(btnBorrar);

		btnActualizar = new JButton("Actualizar");
		btnActualizar.setFont(new Font("Yu Gothic UI Semilight", Font.PLAIN, 14));
		btnActualizar.setForeground(new Color(0, 128, 0));
		btnActualizar.setBounds(183, 238, 110, 23);
		frmAvionesFlyHigh.getContentPane().add(btnActualizar);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.setFont(new Font("Yu Gothic UI Semilight", Font.PLAIN, 14));
		btnEliminar.setForeground(new Color(0, 128, 0));
		btnEliminar.setBounds(31, 238, 89, 23);
		frmAvionesFlyHigh.getContentPane().add(btnEliminar);

		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String marca = txtMarca.getText();
				String modelo = txtModelo.getText();
				String motor = txtMotor.getText();
				String combustible = cmbCombustible.getSelectedItem().toString();
				String tipo = txtTipo.getText();
				String aerolinea = txtAerolinea.getText();
				String velocidad = txtVelocidadMax.getText();

				aviones[index][0] = marca;
				aviones[index][1] = modelo;
				aviones[index][2] = motor;
				aviones[index][3] = combustible;
				aviones[index][4] = tipo;
				aviones[index][5] = aerolinea;
				aviones[index][6] = velocidad;

				model.addRow(new Object[] { index + 1, marca, modelo, motor, combustible, tipo, aerolinea, velocidad });

				index++;
				limpiarCampos();
			}
		});

		btnBorrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int fila = tblAvion.getSelectedRow();
				if (fila >= 0) {
					model.removeRow(fila);
					JOptionPane.showMessageDialog(null, "Avión eliminado correctamente.");
				} else {
					JOptionPane.showMessageDialog(null, "Selecciona una fila para borrar.");
				}
			}
		});

		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int fila = tblAvion.getSelectedRow();
				if (fila >= 0) {
					int confirm = JOptionPane.showConfirmDialog(null, "¿Seguro que deseas eliminar este avión?", "Eliminado", JOptionPane.YES_NO_OPTION);
					if (confirm == JOptionPane.YES_OPTION) {
						model.removeRow(fila);
						limpiarCampos();
						JOptionPane.showMessageDialog(null, "Avión eliminado exitosamente.");
					}
				} else {
					JOptionPane.showMessageDialog(null, "Selecciona una fila para eliminar.");
				}
			}
		});

		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int fila = tblAvion.getSelectedRow();
				if (fila >= 0) {
					model.setValueAt(txtMarca.getText(), fila, 1);
					model.setValueAt(txtModelo.getText(), fila, 2);
					model.setValueAt(txtMotor.getText(), fila, 3);
					model.setValueAt(cmbCombustible.getSelectedItem().toString(), fila, 4);
					model.setValueAt(txtTipo.getText(), fila, 5);
					model.setValueAt(txtAerolinea.getText(), fila, 6);
					model.setValueAt(txtVelocidadMax.getText(), fila, 7);
					JOptionPane.showMessageDialog(null, "Avión actualizado correctamente.");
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
		txtTipo.setText("");
		txtAerolinea.setText("");
		txtVelocidadMax.setText("");
		cmbCombustible.setSelectedIndex(0);
	}
}