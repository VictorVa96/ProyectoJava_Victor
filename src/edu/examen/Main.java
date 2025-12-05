package edu.examen;

public class Main {

	public static void main(String[] args) {

		Producto producto = new Producto("Pera", 5);

		producto.getNombre();
		producto.setPrecio(0);
		producto.setNombre("Manzana");
		System.out.println(producto.toString());
	}

}
