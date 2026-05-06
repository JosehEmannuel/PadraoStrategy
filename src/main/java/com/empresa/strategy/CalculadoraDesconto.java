package com.empresa.strategy;
public class CalculadoraDesconto {
 public double calcular(double valor, Desconto desconto){ return desconto.aplicar(valor); }
}