import java.util.Scanner;

public class questao {

    private String pergunta;
    private String[] alternativas;
    private int respostaCorreta;

    public questao(String pergunta, String[] alternativas, int respostaCorreta) {
        this.pergunta = pergunta;
        this.alternativas = alternativas;
        this.respostaCorreta = respostaCorreta;
    }

    public void exibir(int numero) {
        System.out.println("\nquestao " + numero + ": " + pergunta);

        for (int i = 0; i < alternativas.length; i++) {
            System.out.println((i + 1) + " - " + alternativas[i]);
        }
    }

    public boolean verificarResposta(int resposta) {
        return resposta == respostaCorreta;
    }

    public String getAlternativaCorreta() {
        return alternativas[respostaCorreta - 1];
    }
}


