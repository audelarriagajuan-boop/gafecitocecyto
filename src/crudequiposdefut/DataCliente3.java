package crudequiposdefut;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataCliente3 {
	Connection cx;
	
	public Connection conectarBD() {
		try {
			cx=DriverManager.getConnection("jdbc:mysql://localhost/crud", "root", "");
			System.out.println("CONEXION EXITOSA!!!");
		} catch (SQLException e) {
			System.out.println("ERROR AL CONECTAR A BD");
		}
		return cx;
	}

	public static void main(String[] args) {
		DataCliente3 dp=new DataCliente3();
		dp.conectarBD();
		

	}

}
