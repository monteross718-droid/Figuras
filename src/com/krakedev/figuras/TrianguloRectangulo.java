package com.krakedev.figuras;

public class TrianguloRectangulo extends Figura {
	
	private int catetoA;
	private int catetoB;
	private double hipotenusa; 
	
	public TrianguloRectangulo(String nombre, String color) {
		super(nombre, color);
	}

	public TrianguloRectangulo(String nombre, String color, int catetoA, int catetoB) {
		super(nombre, color);
		this.catetoA = catetoA;
		this.catetoB = catetoB;
		this.hipotenusa = Math.sqrt(catetoA * catetoA + catetoB * catetoB);
	}
	
	@Override 
	
	public int calcularPerimetro() {
		return (int) Math.round(catetoA + catetoB + hipotenusa);
	}
	
	@Override 
	
	public double calcularArea() {
		return (catetoA * catetoB) / 2.0;
	}
}
