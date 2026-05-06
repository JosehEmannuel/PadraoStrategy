package com.empresa.strategy;
public class Cliente {
 public static void executar(){
   CalculadoraDesconto c = new CalculadoraDesconto();
   double produto = 1000.0;
   System.out.println("Preço original: R$ " + produto);
   System.out.println("Black Friday: R$ " + c.calcular(produto,new DescontoBlackFriday()));
   System.out.println("Cliente VIP: R$ " + c.calcular(produto,new DescontoVip()));
   System.out.println("Cupom Promocional: R$ " + c.calcular(produto,new DescontoCupom()));
   System.out.println("Sem desconto: R$ " + c.calcular(produto,new DescontoNenhum()));
 }
}