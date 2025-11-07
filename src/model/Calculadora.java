package model;

public class Calculadora {
    Operacao operacao;

    public void setOperacao(Operacao op){
        this.operacao = op;
    }

    public void calcular(double v1, double v2) {
        System.out.println(operacao.calcular(v1, v2));
    }
}
