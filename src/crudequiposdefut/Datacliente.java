package crudequiposdefut;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Toolkit;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;

public class Datacliente {

	private JFrame frmClienteExamen;
	private JTextField txtCliente;
	private JTextField txtEmail;
	private JTextField txtNombre;
	private JTextField txtTelefono;
	private JTextField txtFecha;
	private JLabel lblIdclientes;
	private JLabel lblEmail;
	private JLabel lblNombre;
	private JLabel lblTelefono;
	private JLabel lblFecha;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Datacliente window = new Datacliente();
					window.frmClienteExamen.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Datacliente() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmClienteExamen = new JFrame();
		frmClienteExamen.getContentPane().setForeground(Color.BLUE);
		frmClienteExamen.setTitle("Cliente examen ");
		frmClienteExamen.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\audel\\Downloads\\images.jpg"));
		frmClienteExamen.setBounds(100, 100, 590, 356);
		frmClienteExamen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmClienteExamen.getContentPane().setLayout(null);
		
		lblIdclientes = new JLabel("Id cliente");
		lblIdclientes.setForeground(Color.BLUE);
		lblIdclientes.setBounds(30, 30, 76, 12);
		frmClienteExamen.getContentPane().add(lblIdclientes);
		
		lblEmail = new JLabel("Email");
		lblEmail.setForeground(Color.BLUE);
		lblEmail.setBounds(30, 63, 42, 12);
		frmClienteExamen.getContentPane().add(lblEmail);
		
		lblNombre = new JLabel("Nombre");
		lblNombre.setForeground(Color.BLUE);
		lblNombre.setBounds(30, 96, 42, 12);
		frmClienteExamen.getContentPane().add(lblNombre);
		
		lblTelefono = new JLabel("Telefono");
		lblTelefono.setForeground(Color.BLUE);
		lblTelefono.setBounds(30, 128, 76, 12);
		frmClienteExamen.getContentPane().add(lblTelefono);
		
		lblFecha = new JLabel("Fecha");
		lblFecha.setFont(new Font("Tahoma", Font.PLAIN, 10));
		lblFecha.setForeground(Color.BLUE);
		lblFecha.setBounds(30, 162, 42, 12);
		frmClienteExamen.getContentPane().add(lblFecha);
		
		txtCliente = new JTextField();
		txtCliente.setBounds(102, 27, 186, 18);
		frmClienteExamen.getContentPane().add(txtCliente);
		txtCliente.setColumns(10);
		
		txtEmail = new JTextField();
		txtEmail.setColumns(10);
		txtEmail.setBounds(102, 60, 186, 18);
		frmClienteExamen.getContentPane().add(txtEmail);
		
		txtNombre = new JTextField();
		txtNombre.setColumns(10);
		txtNombre.setBounds(102, 93, 186, 18);
		frmClienteExamen.getContentPane().add(txtNombre);
		
		txtTelefono = new JTextField();
		txtTelefono.setColumns(10);
		txtTelefono.setBounds(102, 125, 186, 18);
		frmClienteExamen.getContentPane().add(txtTelefono);
		
		txtFecha = new JTextField();
		txtFecha.setColumns(10);
		txtFecha.setBounds(102, 159, 186, 18);
		frmClienteExamen.getContentPane().add(txtFecha);
		
		JButton btnInsertar = new JButton("Insertar");
		btnInsertar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					JLabel txtCodigoDataCliente2;
					JLabel txtCodigoDatacliente = null;
					DataCliente2 DataCliente2 = new DataCliente2();
					
				} catch (Exception e2) {
					JOptionPane.showMessageDialog(null, "ERROR AL INSERTAR ");
				}
			}
		});
		btnInsertar.setBounds(22, 206, 84, 20);
		frmClienteExamen.getContentPane().add(btnInsertar);
		
		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.setBounds(155, 206, 84, 20);
		frmClienteExamen.getContentPane().add(btnActualizar);
		
		JButton btnCargar = new JButton("Cargar");
		btnCargar.setBounds(22, 254, 84, 20);
		frmClienteExamen.getContentPane().add(btnCargar);
		
		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(155, 254, 84, 20);
		frmClienteExamen.getContentPane().add(btnEliminar);
	}
}
