package com.empresa.strategy;
public class DescontoVip implements Desconto {
 public double aplicar(double valor){ return valor - (valor*0.20); }
}