package src;

import java.util.Random;
import java.util.Scanner;

public class combate {

    private itens itens = new itens();
    private Scanner scanner = new Scanner(System.in);
    private Random random = new Random();

    // CORES ANSI
    public static final String RESET = "\u001B[0m";

    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";

    public static final String BOLD = "\u001B[1m";

    private String barraVida(int vida, int maxVida) {

        if (vida < 0)
            vida = 0;

        int tamanho = 20;
        int preenchido = (vida * tamanho) / maxVida;

        StringBuilder barra = new StringBuilder();

        barra.append("[");

        for (int i = 0; i < tamanho; i++) {

            if (i < preenchido) {
                barra.append("█");
            } else {
                barra.append("░");
            }
        }

        barra.append("]");

        return barra.toString();
    }

    public void iniciarCombate(Personagem p) {

        inimigos inimigo = itens.inimigo;

        int especialDisponivel = 1;

        System.out.println(
                RED + BOLD +
                        "\n╔══════════════════════════════════════════════════════════════╗\n" +
                        "║                      COMBATE INICIADO                      ║\n" +
                        "╚══════════════════════════════════════════════════════════════╝"
                        + RESET);

        while (inimigo.getVida() > 0 && p.getVida() > 0) {

            System.out.println(
                    RED +
                            "\n " + inimigo.getNome() +
                            RESET);

            System.out.println(
                    "Vida: " +
                            barraVida(inimigo.getVida(), 100) +
                            " " +
                            inimigo.getVida());

            System.out.println();

            System.out.println(
                    GREEN +
                            p.getNome() +
                            RESET);

            System.out.println(
                    "Vida: " +
                            barraVida(p.getVida(), 100) +
                            " " +
                            p.getVida());

            System.out.println(
                    BLUE +
                            "\nNível: " + p.getNivel() +
                            RESET);

            System.out.println(
                    CYAN +
                            "\n══════════════ AÇÕES ══════════════");

            System.out.println("1  Atacar");
            System.out.println("2  Usar Item");
            System.out.println("3  Especial");

            System.out.print("\nEscolha: " + RESET);

            int escolha = scanner.nextInt();

            switch (escolha) {

                case 1:

                    p.atacar();

                    int dano = p.getNivel() * p.getForca();

                    inimigo.setVida(
                            inimigo.getVida() - dano);

                    System.out.println(
                            GREEN +
                                    "\n Você atacou!"
                                    + RESET);

                    System.out.println(
                            YELLOW +
                                    " Dano causado: " +
                                    dano
                                    + RESET);

                    break;

                case 2:

                    itens.mostrarItensComb();

                    escolha = scanner.nextInt();

                    switch (escolha) {

                        case 1:

                            itens.usarPoçãoVida(p);

                            break;

                        case 2:

                            itens.usarBomba(p);

                            break;

                        default:

                            System.out.println(
                                    RED +
                                            "Opção inválida!"
                                            + RESET);
                    }

                    break;

                case 3:

                    if (especialDisponivel > 0) {

                        System.out.println(
                                PURPLE +
                                        "\n HABILIDADE ESPECIAL ATIVADA "
                                        + RESET);

                        p.especial();

                        especialDisponivel--;

                        switch (p.getNomeClasse()) {

                            case "Cavaleiro":

                                inimigo.setVida(
                                        inimigo.getVida() - 25
                                );
                                p.setVida(
                                        p.getVida()-5
                                );

                                System.out.println(
                                        YELLOW +
                                                "Dano causado: 25\n Vida do jogador reduzida: 5"
                                                + RESET);

                                break;

                            case "Monge":

                                inimigo.setForca(
                                        inimigo.getForca() - 3);
                                p.setVida(
                                        p.getVida() + 10);

                                System.out.println(
                                        YELLOW +
                                                "Força do inimigo reduzida: 3\n Vida restaurada: 10"
                                                + RESET);

                                break;

                            case "Arqueiro":

                                inimigo.setVida(
                                        inimigo.getVida() - 25);

                                System.out.println(
                                        YELLOW +
                                                "Dano causado: 25"
                                                + RESET);

                                break;

                            case "Bardo":

                                p.setVida(
                                        p.getVida() + 20);

                                System.out.println(
                                        YELLOW +
                                                "Vida restaurada: 20"
                                                + RESET);

                                break;

                            case "Judeu":

                                itens.setDinheiro(
                                        itens.getDinheiro() + 20);
                                itens.setBomba(
                                        itens.getBomba()+1
                                );

                                System.out.println(
                                        YELLOW +
                                                "Dinheiro roubado: 20\n Bomba obtida: 1"
                                                + RESET);

                                break;
                        }
                    } else {

                        System.out.println(
                                RED +
                                        "\nVocê já usou sua habilidade especial!"
                                        + RESET);
                    }

                    break;

                default:

                    System.out.println(
                            RED +
                                    "\nOpção inválida!"
                                    + RESET);

                    continue;
            }

            if (inimigo.getVida() <= 0)
                break;

            System.out.println(
                    RED +
                            "\n══════════════ TURNO DO INIMIGO ══════════════"
                            + RESET);

            if (random.nextInt(100) < 80) {

                System.out.println(
                        RED +
                                "\n " +
                                inimigo.getNome() +
                                " atacou!"
                                + RESET);

                System.out.println(
                        YELLOW +
                                "Dano recebido: " +
                                inimigo.getForca()
                                + RESET);

                p.setVida(
                        p.getVida() -
                                inimigo.getForca());

            } else {

                int danoCritico =
                        inimigo.getForca() * 4;

                System.out.println(
                        RED + BOLD +
                                "\n GOLPE CRÍTICO!"
                                + RESET);

                System.out.println(
                        YELLOW +
                                "Dano recebido: " +
                                danoCritico
                                + RESET);

                p.setVida(
                        p.getVida() -
                                danoCritico);
            }

            System.out.println(
                    "\n──────────────────────────────────────────────");
        }

        if (p.getVida() <= 0) {

            System.out.println(
                    RED + BOLD +
                            "\n╔════════════════════════════════════╗\n" +
                            "║             DERROTA                ║\n" +
                            "╚════════════════════════════════════╝"
                            + RESET);

            System.out.println(
                    RED +
                            "Seu corpo cai ao chão..."
                            + RESET);

        } else {

            System.out.println(
                    GREEN + BOLD +
                            "\n╔════════════════════════════════════╗\n" +
                            "║             VITÓRIA                ║\n" +
                            "╚════════════════════════════════════╝"
                            + RESET);

            System.out.println(
                    GREEN +
                            "Você derrotou " +
                            inimigo.getNome() +
                            "!"
                            + RESET);

            System.out.println(
                    YELLOW +
                            "\n+100 EXP"
                            + RESET);
            p.ganharXP(100);
        }
    }
}