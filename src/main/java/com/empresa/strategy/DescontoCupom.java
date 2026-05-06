package com.empresa.strategy;
public class DescontoCupom implements Desconto {
 public double aplicar(double valor){ return valor - (valor*0.10); }
}