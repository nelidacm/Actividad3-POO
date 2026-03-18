package Actividad2;

public class Persona {

	String nombre;
	String apellido;
	
	int edad;
	int numeroDocumentoIdentidad;
	boolean casado;
	
	public Persona(String nombre, String apellido, int edad, int numeroDocumentoIdentidad, boolean casado) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;
		this.casado = casado;
		
		
	}

	public Persona() {
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public int getNumeroDocumentoIdentidad() {
		return numeroDocumentoIdentidad;
	}

	public void setNumeroDocumentoIdentidad(int numeroDocumentoIdentidad) {
		this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;
	}

	public boolean isCasado() {
		return casado;
	}

	public void setCasado(boolean casado) {
		this.casado = casado;
	}
	
	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", numeroDocumentoIdentidad="
				+ numeroDocumentoIdentidad + ", casado=" + casado + "]";
	}
	public void mostrarDatos() {
		System.out.println( toString()  );
	}
}
