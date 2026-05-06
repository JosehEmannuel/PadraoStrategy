package com.empresa.strategy;
public class DescontoBlackFriday implements Desconto {
 public double aplicar(double valor){ return valor - (valor*0.30); }
}