package Actividad2;

public class Main {

	public static void main(String[] args) {
		Persona Neli = new Persona("Neli","chavez",17, 488854670 ,false);
		System.out.println("Datos de la persona:"+ Neli.getNombre());
		
		Neli.mostrarDatos();
		
	}{
		Persona Nelida = new Persona();
		Nelida.setNombre("Nelida");
		Nelida.setApellido("Chavez");
		Nelida.setEdad(17);
		Nelida.setNumeroDocumentoIdentidad(48854670);
		Nelida.setCasado(false);
		System.out.println("Dastos del usuario:" + Nelida.getNombre());
		
		Nelida.mostrarDatos();
	}

}
