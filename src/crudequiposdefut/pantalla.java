package crudequiposdefut;

import java.sql.*;

public class pantalla {

    Connection cx;

    public Connection conectarBD() {
        try {
            if (cx == null || cx.isClosed()) {
                cx = DriverManager.getConnection("jdbc:mysql://localhost:3306/aeropuerto", "root", "");
                System.out.println("Conexión exitosa con la base de datos aeropuerto");
            }
        } catch (SQLException e) {
            System.out.println("Error de conexión con la base de datos: " + e.getMessage());
        }
        return cx;
    }

    public boolean insertarAvion(pantalla a) {
        try {
            PreparedStatement ps = conectarBD().prepareStatement(
                "INSERT INTO aviones(fabricante, modelo, motor, combustible, tipo, aerolinea, velocidad_max) VALUES (?,?,?,?,?,?,?)"
            );

            ps.setString(1, a.getFabricante());
            ps.setString(2, a.getModelo());
            ps.setString(3, a.getMotor());
            ps.setString(4, a.getCombustible());
            ps.setString(5, a.getTipo());
            ps.setString(6, a.getAerolinea());
            ps.setString(7, a.getVelocidadMax());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("ERROR insertarAvion: " + e);
            return false;
        }
    }

    private String getTipo() {
		
		return null;
	}

	private String getAerolinea() {

		return null;
	}

	private String getVelocidadMax() {

		return null;
	}

	private String getCombustible() {

		return null;
	}

	private String getModelo() {

		return null;
	}

	private String getFabricante() {

		return null;
	}

	public boolean eliminarAvion(int id) {
        try {
            PreparedStatement ps = conectarBD().prepareStatement(
                "DELETE FROM aviones WHERE idavion=?"
            );
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("ERROR eliminarAvion: " + e);
            return false;
        }
    }

    public boolean actualizarAvion(pantalla a) {
        try {
            PreparedStatement ps = conectarBD().prepareStatement(
                "UPDATE aviones SET fabricante=?, modelo=?, motor=?, combustible=?, tipo=?, aerolinea=?, velocidad_max=? WHERE idavion=?"
            );

            ps.setString(1, a.getFabricante());
            ps.setString(2, a.getModelo());
            ps.setString(3, a.getMotor());
            ps.setString(4, a.getCombustible());
            ps.setString(5, a.getTipo());
            ps.setString(6, a.getAerolinea());
            ps.setString(7, a.getVelocidadMax());
            ps.setInt(8, a.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("ERROR actualizarAvion: " + e);
            return false;
        }
    }

	private int getId() {

		return 0;
	}

	private String getMotor() {

		return null;
	}
}
