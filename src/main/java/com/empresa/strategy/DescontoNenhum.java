package com.empresa.strategy;
public class DescontoNenhum implements Desconto {
 public double aplicar(double valor){ return valor; }
}