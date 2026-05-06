package com.empresa.strategy;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class CalculadoraDescontoTest {
 @Test void testeBlackFriday(){
   assertEquals(700,new CalculadoraDesconto().calcular(1000,new DescontoBlackFriday()));
 }
 @Test void testeVip(){
   assertEquals(800,new CalculadoraDesconto().calcular(1000,new DescontoVip()));
 }
 @Test void testeCupom(){
   assertEquals(900,new CalculadoraDesconto().calcular(1000,new DescontoCupom()));
 }
 @Test void testeNenhum(){
   assertEquals(1000,new CalculadoraDesconto().calcular(1000,new DescontoNenhum()));
 }
}