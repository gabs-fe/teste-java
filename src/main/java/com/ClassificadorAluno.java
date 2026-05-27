package com;

public class ClassificadorAluno {

    public String classificar(double notaFinal, double frequencia) {

        if (notaFinal < 0 || notaFinal > 10) {
            throw new IllegalArgumentException("Nota inválida");
        }
        if (frequencia < 0 || frequencia > 100) {
            throw new IllegalArgumentException("Frequência inválida");
        }

        if (frequencia < 75) {
            return "Reprovado por frequência";
        }
        if (notaFinal >= 7) {
            return "Aprovado";
        } else if (notaFinal >= 5) {
            return "Recuperação";
        } else {
            return "Reprovado por nota";
        }
    }
}