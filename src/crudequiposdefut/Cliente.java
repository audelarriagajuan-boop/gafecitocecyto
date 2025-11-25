package crudequiposdefut;

public class Cliente {
	int idcliente;
	String nombre;
	String email;
	String telefono;
	String fecha;
	public Cliente() {
		super();
		
	}
	public Cliente(int idCliente, String nombre, String email, String telefono, String fecha, int idcliente) {
		super();
		this.idcliente=idcliente;
		this.nombre=nombre;
		this.email=email;
		this.telefono=telefono;
		this.fecha=fecha;
	}
	
	public Cliente(String nombre, String email, String telefono, String fecha) {
		super();
		this.nombre = nombre;
		this.email = email;
		this.telefono = telefono;
		this.fecha = fecha;
	}
	public int getIdcliente() {
		return idcliente;
	}
	public void setIdcliente(int idcliente) {
		this.idcliente = idcliente;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
		

		
	}

