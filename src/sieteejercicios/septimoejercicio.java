package sieteejercicios;

import javax.swing.JFrame;
import java.awt.EventQueue;
import java.awt.Toolkit;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.SwingConstants;

public class septimoejercicio {

    private JFrame frmEjercicio;
    private JLabel etiTexto;
    private JButton btnAzul, btnRojo, btnVerde, btnFondoAzul, btnFondoRojo, btnFondoVerde, btnTransparente, btnOpaca;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                septimoejercicio window = new septimoejercicio();
                window.frmEjercicio.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public septimoejercicio() {
        initialize();
    }

    private void initialize() {
        frmEjercicio = new JFrame();
        frmEjercicio.setTitle("EJERCICIO 7");
        frmEjercicio.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\audel\\Downloads\\descarga.jpg"));
        frmEjercicio.setBounds(100, 100, 593, 265);
        frmEjercicio.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmEjercicio.getContentPane().setLayout(null);

        etiTexto = new JLabel("Fuerzas Especiales");
        etiTexto.setHorizontalAlignment(SwingConstants.CENTER);
        etiTexto.setFont(new Font("Arial", Font.BOLD, 26));
        etiTexto.setBounds(156, 26, 249, 42);
        etiTexto.setOpaque(true);
        frmEjercicio.getContentPane().add(etiTexto);

        btnAzul = new JButton("Azul");
        btnAzul.setForeground(new Color(0, 0, 255));
        btnAzul.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnAzul.setBounds(36, 90, 105, 30);
        frmEjercicio.getContentPane().add(btnAzul);
        btnAzul.addActionListener(e -> etiTexto.setForeground(Color.BLUE));

        btnRojo = new JButton("Rojo");
        btnRojo.setForeground(new Color(220, 20, 60));
        btnRojo.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnRojo.setBounds(229, 91, 110, 28);
        frmEjercicio.getContentPane().add(btnRojo);
        btnRojo.addActionListener(e -> etiTexto.setForeground(Color.RED));

        btnVerde = new JButton("Verde");
        btnVerde.setForeground(new Color(0, 255, 0));
        btnVerde.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnVerde.setBounds(406, 90, 105, 30);
        frmEjercicio.getContentPane().add(btnVerde);
        btnVerde.addActionListener(e -> etiTexto.setForeground(Color.GREEN));

        btnFondoAzul = new JButton("Fondo Azul");
        btnFondoAzul.setForeground(new Color(0, 0, 255));
        btnFondoAzul.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnFondoAzul.setBounds(36, 131, 142, 30);
        frmEjercicio.getContentPane().add(btnFondoAzul);
        btnFondoAzul.addActionListener(e -> etiTexto.setBackground(Color.BLUE));

        btnFondoRojo = new JButton("Fondo Rojo");
        btnFondoRojo.setForeground(new Color(220, 20, 60));
        btnFondoRojo.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnFondoRojo.setBounds(203, 132, 150, 28);
        frmEjercicio.getContentPane().add(btnFondoRojo);
        btnFondoRojo.addActionListener(e -> etiTexto.setBackground(Color.RED));

        btnFondoVerde = new JButton("Fondo Verde");
        btnFondoVerde.setForeground(new Color(0, 255, 0));
        btnFondoVerde.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnFondoVerde.setBounds(369, 131, 142, 28);
        frmEjercicio.getContentPane().add(btnFondoVerde);
        btnFondoVerde.addActionListener(e -> etiTexto.setBackground(Color.GREEN));

        btnTransparente = new JButton("Transparente");
        btnTransparente.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnTransparente.setBounds(29, 177, 176, 30);
        frmEjercicio.getContentPane().add(btnTransparente);
        btnTransparente.addActionListener(e -> setOpacidad(false));

        btnOpaca = new JButton("Opaca");
        btnOpaca.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnOpaca.setBounds(391, 177, 120, 30);
        frmEjercicio.getContentPane().add(btnOpaca);
        btnOpaca.addActionListener(e -> setOpacidad(true));
    }

    private void setOpacidad(boolean opaco) {
        etiTexto.setOpaque(opaco);
        if (opaco) {
            etiTexto.setForeground(Color.BLACK);
        }
        etiTexto.repaint();
        etiTexto.revalidate();
    }
}
