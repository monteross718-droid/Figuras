package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Hexagono;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.Triangulo;
import com.krakedev.figuras.TrianguloRectangulo;

public class TestGraficar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Graficador graficador = new Graficador();
		
		Figura figura = new Cuadrado ("Cuadrado", "Azul", 5);
		graficador.graficar(figura);
		
		Rectangulo rectangulo = new Rectangulo("Rectangulo", "Verde", 4, 6);
		graficador.graficar(rectangulo);
		
		TrianguloRectangulo triangulo = new TrianguloRectangulo("Triangulo Rectangulo", "Amarillo", 3, 4);
		
		graficador.graficar(triangulo);
		
		Triangulo trianguloNormal = new Triangulo("Triangulo", "Verde", 3, 4, 5);
		graficador.graficar(trianguloNormal);
		
		Hexagono hexagono = new Hexagono("Hexagono", "Morado", 6);
		graficador.graficar(hexagono);
	}

}
