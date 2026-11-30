import java.util.Scanner;

public class principal {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        cabecalho.exibir();

        questao[] questoes = {

                new questao(
                        "Em Dark Souls, quem sacrificou sua alma para prolongar a Era do Fogo?",
                        new String[]{
                                "Artorias",
                                "Gwyn",
                                "Ornstein",
                                "Nito",
                                "Seath"
                        }, 2
                ),

                new questao(
                        "Qual era o título de Artorias em Dark Souls?",
                        new String[]{
                                "Cavaleiro do Dragao",
                                "Senhor das Cinzas",
                                "Andarilho do Abismo",
                                "Rei dos Mortos",
                                "Guardiao da Chama"
                        }, 3
                ),

                new questao(
                        "Qual é o nome do rei de Drangleic em Dark Souls 2?",
                        new String[]{
                                "Vendrick",
                                "Aldia",
                                "Nashandra",
                                "Velstadt",
                                "Raime"
                        }, 1
                ),

                new questao(
                        "Qual personagem de Dark Souls 3 foi devorado por Aldrich?",
                        new String[]{
                                "Gwyn",
                                "Artorias",
                                "Ornstein",
                                "Gwyndolin",
                                "Solaire"
                        }, 4
                ),

                new questao(
                        "Quem é conhecido como o primeiro caçador em Bloodborne?",
                        new String[]{
                                "Micolash",
                                "Gehrman",
                                "Gascoigne",
                                "Ludwig",
                                "Maria"
                        }, 2
                ),

                new questao(
                        "Qual é o nome da cidade onde se passa a maior parte de Bloodborne?",
                        new String[]{
                                "Boletaria",
                                "Drangleic",
                                "Yharnam",
                                "Lothric",
                                "Anor Londo"
                        }, 3
                ),

                new questao(
                        "Quem é o Herdeiro Divino em Sekiro: Shadows Die Twice?",
                        new String[]{
                                "Isshin",
                                "O Coruja",
                                "Genichiro",
                                "Kuro",
                                "Emma"
                        }, 4
                ),

                new questao(
                        "Qual é o nome do pai adotivo de Sekiro?",
                        new String[]{
                                "Isshin Ashina",
                                "O Coruja",
                                "Genichiro Ashina",
                                "Gyoubu Oniwa",
                                "Hanbei"
                        }, 2
                ),

                new questao(
                        "Quem quebrou o Anel Prístino em Elden Ring?",
                        new String[]{
                                "Ranni",
                                "Malenia",
                                "Marika",
                                "Radahn",
                                "Godfrey"
                        }, 3
                ),

                new questao(
                        "Quem é a irmã gêmea de Malenia em Elden Ring?",
                        new String[]{
                                "Ranni",
                                "Miquella",
                                "Melina",
                                "Rennala",
                                "Marika"
                        }, 2
                ),

                new questao(
                        "Quem são os pais de Ranni em Elden Ring?",
                        new String[]{
                                "Marika e Godfrey",
                                "Malenia e Radagon",
                                "Godwyn e Marika",
                                "Rennala e Radagon",
                                "Godfrey e Rennala"
                        }, 4
                ),

                new questao(
                        "Em Demon's Souls, qual rei despertou o Ancestral?",
                        new String[]{
                                "Rei Allant",
                                "Rei Vendrick",
                                "Rei Gwyn",
                                "Rei Oceiros",
                                "Rei Lothric"
                        }, 1
                ),

                new questao(
                        "Em Dark Souls 3, qual é a verdadeira natureza do Alma das Cinzas?",
                        new String[]{
                                "Um dragao ancestral",
                                "Uma manifestacao daqueles que ligaram a chama",
                                "Um antigo deus de Anor Londo",
                                "Um cavaleiro de Gwyn",
                                "Um fragmento do Abismo"
                        }, 2
                ),

                new questao(
                        "qual o nome da questao.principal katana utilizada por sekiro?",
                        new String[]{
                                "Kusabimaru",
                                "Lâmina Mortal",
                                "Espada Negra",
                                "Lâmina Sagrada",
                                "Sabimaru"
                        }, 1
                ),

                new questao(
                        "Quem foi o primeiro Lorde Prístino em Elden Ring?",
                        new String[]{
                                "Radagon",
                                "Radahn",
                                "Godfrey",
                                "Morgott",
                                "Godrick"
                        }, 3
                )
        };

        int pontuacao = 0;

        System.out.println("Bem-vindo ao desafio Soulsborne!");
        System.out.println("Responda as 15 perguntas.");
        System.out.println("Digite o numero de 1 a 5.\n");

        for (int i = 0; i < questoes.length; i++) {

            questoes[i].exibir(i + 1);

            int resposta;

            do {
                System.out.print("\nSua resposta: ");
                resposta = entrada.nextInt();

                if (resposta < 1 || resposta > 5) {
                    System.out.println("Digite uma opcao entre 1 e 5!");
                }

            } while (resposta < 1 || resposta > 5);

            if (questoes[i].verificarResposta(resposta)) {

                System.out.println("Resposta correta!");
                pontuacao++;

            } else {

                System.out.println("Resposta incorreta!");
                System.out.println("Resposta correta: "
                        + questoes[i].getAlternativaCorreta());
            }

            System.out.println("--------------------------------------");
        }

        System.out.println("\n======================================");
        System.out.println("           RESULTADO FINAL");
        System.out.println("======================================");

        System.out.println("Total de questoes: 15");
        System.out.println("Acertos: " + pontuacao);
        System.out.println("Erros: " + (15 - pontuacao));
        System.out.println("Pontuacao: " + (pontuacao * 100 / 15) + "%");

        if (pontuacao == 15) {
            System.out.println("Final: Lorde das Cinzas!");
        } else if (pontuacao >= 10) {
            System.out.println("Final: Guerreiro de elite!");
        } else if (pontuacao >= 5) {
            System.out.println("Final: Maculado persistente!");
        } else {
            System.out.println("Final: Voce morreu... Tente novamente!");
        }

        System.out.println("======================================");

        entrada.close();
    }
}

