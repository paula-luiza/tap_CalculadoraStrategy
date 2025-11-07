package control;

import model.*;

public class Programa {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        calc.setOperacao(new Adicao());
        calc.calcular(2.0, 3.0);
        calc.setOperacao(new Divisao());
        calc.calcular(6.0, 2);
        calc.setOperacao(new Subtracao());
        calc.calcular(6, 4);
        calc.setOperacao(new Multiplicacao());
        calc.calcular(7, 8);
    }
}
