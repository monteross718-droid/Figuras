package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Triangulo;

public class TestFiguras {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Figura figura = new Cuadrado("Cuadrado", "Azul", 5);
		Cuadrado cuadrado = new Cuadrado("Cuadrado", "Rojo");
		Triangulo triangulo = new Triangulo("Triangulo", "Verde");
		
		System.out.println(figura);
		System.out.println(cuadrado);
		System.out.println(triangulo);
	}

}
