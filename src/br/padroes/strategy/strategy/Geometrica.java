package br.padroes.strategy.strategy;

public class Geometrica implements MediaStrategy{
    public double calcularMedia(double p1,double p2) {
    return Math.sqrt(p1*p2);

    }
    public String verificarSituacao(double media){
        if(media >= 6){
            return "Aprovado!";
        }else{
            return "Reprovado!";
        }
    }

}
