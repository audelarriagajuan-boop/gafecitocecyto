package crudequiposdefut;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class PantallaEquipo<DataEquipo> {

    private JFrame frmEquipos;
    private JTextField txtNombre;
    private JTextField txtPais;
    private JTextField txtEstadio;
    private JTextField txtFundacion;
    private JTextField txtTitulos;
    private JTable tblEquipos;
    private DefaultTableModel model;

    private DataEquipo data = new DataEquipo();

    public static void main(String[] args) {
        PantallaEquipo window = new PantallaEquipo();
        window.frmEquipos.setVisible(true);
    }

    public PantallaEquipo() {

        frmEquipos = new JFrame();
        frmEquipos.setIconImage(Toolkit.getDefaultToolkit().getImage(PantallaEquipo.class.getResource("/crud/equipo.png")));
        frmEquipos.setTitle("EQUIPOS DE FÚTBOL");
        frmEquipos.setBounds(100, 100, 911, 395);
        frmEquipos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmEquipos.getContentPane().setLayout(null);

        if (data.conectarBD() != null) {
            JOptionPane.showMessageDialog(null, "Conexión a MySQL exitosa");
        } else {
            JOptionPane.showMessageDialog(null, "ERROR: No se pudo conectar a la base de datos");
        }

        JLabel lblNombre = new JLabel("Nombre");
        lblNombre.setFont(new Font("Arial", Font.BOLD, 16));
        lblNombre.setBounds(29, 14, 100, 20);
        frmEquipos.getContentPane().add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(140, 11, 206, 28);
        frmEquipos.getContentPane().add(txtNombre);

        JLabel lblPais = new JLabel("País");
        lblPais.setFont(new Font("Arial", Font.BOLD, 16));
        lblPais.setBounds(29, 53, 73, 20);
        frmEquipos.getContentPane().add(lblPais);

        txtPais = new JTextField();
        txtPais.setBounds(140, 50, 206, 28);
        frmEquipos.getContentPane().add(txtPais);

        JLabel lblEstadio = new JLabel("Estadio");
        lblEstadio.setFont(new Font("Arial", Font.BOLD, 16));
        lblEstadio.setBounds(29, 92, 100, 20);
        frmEquipos.getContentPane().add(lblEstadio);

        txtEstadio = new JTextField();
        txtEstadio.setBounds(140, 89, 206, 28);
        frmEquipos.getContentPane().add(txtEstadio);

        JLabel lblFundacion = new JLabel("Fundación");
        lblFundacion.setFont(new Font("Arial", Font.BOLD, 16));
        lblFundacion.setBounds(29, 127, 100, 20);
        frmEquipos.getContentPane().add(lblFundacion);

        txtFundacion = new JTextField();
        txtFundacion.setBounds(140, 124, 206, 28);
        frmEquipos.getContentPane().add(txtFundacion);

        JLabel lblTitulos = new JLabel("Títulos");
        lblTitulos.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulos.setBounds(29, 168, 73, 20);
        frmEquipos.getContentPane().add(lblTitulos);

        txtTitulos = new JTextField();
        txtTitulos.setBounds(140, 165, 206, 28);
        frmEquipos.getContentPane().add(txtTitulos);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.setFont(new Font("Arial", Font.BOLD, 17));
        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (txtNombre.getText().isEmpty() || txtPais.getText().isEmpty() ||
                    txtEstadio.getText().isEmpty() || txtFundacion.getText().isEmpty() ||
                    txtTitulos.getText().isEmpty()) {

                    JOptionPane.showMessageDialog(null,"Faltan datos por llenar","Advertencia",JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Equipo eq = new Equipo();
                eq.setNombre(txtNombre.getText());
                eq.setPais(txtPais.getText());
                eq.setEstadio(txtEstadio.getText());
                eq.setFundacion(Integer.parseInt(txtFundacion.getText()));
                eq.setTitulos(Integer.parseInt(txtTitulos.getText()));

                if (data.insertarEquipo(eq)) {
                    JOptionPane.showMessageDialog(null, "Equipo registrado con éxito");
                    cargarTabla();
                    limpiarCampos();
                } else {
                    JOptionPane.showMessageDialog(null, "Error al registrar el equipo");
                }
            }
        });

        btnAgregar.setBounds(27, 218, 101, 28);
        frmEquipos.getContentPane().add(btnAgregar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setFont(new Font("Arial", Font.BOLD, 17));
        btnEliminar.setBounds(138, 218, 101, 28);
        frmEquipos.getContentPane().add(btnEliminar);

        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int fila = tblEquipos.getSelectedRow();

                if (fila < 0) {
                    JOptionPane.showMessageDialog(null, "Selecciona un registro", "Advertencia", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(model.getValueAt(fila, 0).toString());
                int confirm = JOptionPane.showConfirmDialog(null,"¿Deseas eliminar este equipo?","Confirmar",JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    if (data.eliminarEquipo(id)) {
                        JOptionPane.showMessageDialog(null,"Eliminado correctamente");
                        cargarTabla();
                        limpiarCampos();
                    } else {
                        JOptionPane.showMessageDialog(null,"Error al eliminar");
                    }
                }
            }
        });

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setFont(new Font("Arial", Font.BOLD, 17));
        btnActualizar.setBounds(29, 264, 118, 28);
        frmEquipos.getContentPane().add(btnActualizar);

        btnActualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int fila = tblEquipos.getSelectedRow();
                if (fila < 0) {
                    JOptionPane.showMessageDialog(null, "Selecciona un registro primero.");
                    return;
                }
                if (txtNombre.getText().isEmpty() || txtPais.getText().isEmpty() ||
                    txtEstadio.getText().isEmpty() || txtFundacion.getText().isEmpty() ||
                    txtTitulos.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Faltan datos en los campos.");
                    return;
                }
                try {
                    Equipo eq = new Equipo();
                    eq.setId(Integer.parseInt(model.getValueAt(fila, 0).toString()));
                    eq.setNombre(txtNombre.getText());
                    eq.setPais(txtPais.getText());
                    eq.setEstadio(txtEstadio.getText());
                    eq.setFundacion(Integer.parseInt(txtFundacion.getText()));
                    eq.setTitulos(Integer.parseInt(txtTitulos.getText()));

                    int opcion = JOptionPane.showConfirmDialog(null,"¿Quieres actualizar este registro?","Actualizar",JOptionPane.YES_NO_OPTION);

                    if (opcion == JOptionPane.YES_OPTION) {
                        if (data.actualizarEquipo(eq)) {
                            JOptionPane.showMessageDialog(null, "Actualizado correctamente.");
                            cargarTabla();
                            limpiarCampos();
                        } else {
                            JOptionPane.showMessageDialog(null, "Error al actualizar.");
                        }
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: revisa los datos.");
                }
            }
        });

        JScrollPane scr = new JScrollPane();
        scr.setBounds(370, 14, 515, 309);
        frmEquipos.getContentPane().add(scr);

        model = new DefaultTableModel();
        tblEquipos = new JTable(model);
        model.addColumn("ID");
        model.addColumn("Nombre");
        model.addColumn("País");
        model.addColumn("Estadio");
        model.addColumn("Fundación");
        model.addColumn("Títulos");
        scr.setViewportView(tblEquipos);
        
        tblEquipos.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tblEquipos.getSelectedRow();
                if (fila >= 0) {
                    txtNombre.setText(model.getValueAt(fila, 1).toString());
                    txtPais.setText(model.getValueAt(fila, 2).toString());
                    txtEstadio.setText(model.getValueAt(fila, 3).toString());
                    txtFundacion.setText(model.getValueAt(fila, 4).toString());
                    txtTitulos.setText(model.getValueAt(fila, 5).toString());
                }
            }
        });

        JButton btnBorrar = new JButton("Limpiar");
        btnBorrar.setFont(new Font("Arial", Font.BOLD, 17));
        btnBorrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiarCampos();
                tblEquipos.clearSelection();
                JOptionPane.showMessageDialog(null, "Campos limpiados");
            }
        });
        btnBorrar.setBounds(183, 264, 101, 28);
        frmEquipos.getContentPane().add(btnBorrar);

        cargarTabla();
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtPais.setText("");
        txtEstadio.setText("");
        txtFundacion.setText("");
        txtTitulos.setText("");
    }

    private void cargarTabla() {
        model.setRowCount(0);
        try {
            ResultSet rs = data.conectarBD().createStatement().executeQuery("SELECT * FROM equipos");
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("idequipo"),
                    rs.getString("nombre"),
                    rs.getString("pais"),
                    rs.getString("estadio"),
                    rs.getInt("fundacion"),
                    rs.getInt("titulos")
                });
            }
        } catch (Exception e) {
            System.out.println("ERROR cargarTabla: " + e);
        }
    }
}
