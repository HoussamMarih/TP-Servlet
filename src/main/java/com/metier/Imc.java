package com.metier;

public class Imc {
	private double poids;
	private double taille;
	
	public Imc(double p,double t) {
		poids=p;
		taille=t;
	}
	
	public double calcul() {
		return poids/(taille*taille);
	}
}
