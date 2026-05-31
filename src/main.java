package src;

import java.util.Scanner;

import src.campanhas.CampanhaMonge;

public class main {

    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String CYAN = "\u001B[36m";
    private static final String PURPLE = "\u001B[35m";
    private static final String BOLD = "\u001B[1m";

    public static void main(String[] args){

        String nome;
        int r1;

        Scanner scan = new Scanner(System.in);

        classes cls = null;
        classes base = new classes() {};

        System.out.println(PURPLE + BOLD);

        System.out.println(
        " ██████╗ █████╗ ████████╗ ██████╗ ██╗     ██╗ ██████╗ ██████╗ ███████╗");
        System.out.println(
        "██╔════╝██╔══██╗╚══██╔══╝██╔═══██╗██║     ██║██╔════╝██╔═══██╗██╔════╝");
        System.out.println(
        "██║     ███████║   ██║   ██║   ██║██║     ██║██║     ██║   ██║███████╗");
        System.out.println(
        "██║     ██╔══██║   ██║   ██║   ██║██║     ██║██║     ██║   ██║╚════██║");
        System.out.println(
        "╚██████╗██║  ██║   ██║   ╚██████╔╝███████╗██║╚██████╗╚██████╔╝███████║");
        System.out.println(
        " ╚═════╝╚═╝  ╚═╝   ╚═╝    ╚═════╝ ╚══════╝╚═╝ ╚═════╝ ╚═════╝ ╚══════╝");

        System.out.println();

        System.out.println(
        "██╗  ██╗     ██████╗ ███╗   ██╗ ██████╗ ███████╗████████╗██╗ ██████╗ ██████╗ ███████╗");
        System.out.println(
        "╚██╗██╔╝    ██╔════╝ ████╗  ██║██╔═══██╗██╔════╝╚══██╔══╝██║██╔════╝██╔═══██╗██╔════╝");
        System.out.println(
        " ╚███╔╝     ██║  ███╗██╔██╗ ██║██║   ██║███████╗   ██║   ██║██║     ██║   ██║███████╗");
        System.out.println(
        " ██╔██╗     ██║   ██║██║╚██╗██║██║   ██║╚════██║   ██║   ██║██║     ██║   ██║╚════██║");
        System.out.println(
        "██╔╝ ██╗    ╚██████╔╝██║ ╚████║╚██████╔╝███████║   ██║   ██║╚██████╗╚██████╔╝███████║");
        System.out.println(
        "╚═╝  ╚═╝     ╚═════╝ ╚═╝  ╚═══╝ ╚═════╝ ╚══════╝   ╚═╝   ╚═╝ ╚═════╝ ╚═════╝ ╚══════╝");

        System.out.println(RESET);

        System.out.println(YELLOW);
        System.out.println("═══════════════════════════════════════════════════════════════════════════════");
        System.out.println("                         ANO DO SENHOR DE 1247");
        System.out.println("═══════════════════════════════════════════════════════════════════════════════");
        System.out.println(RESET);

        System.out.println(CYAN + "1 - Criar Jogo" + RESET);
        System.out.println(RED + "2 - Sair" + RESET);

        System.out.print("\n> ");

        r1 = scan.nextInt();
        scan.nextLine();

        while(r1 < 1 || r1 > 2){

            System.out.println(
                RED +
                "\nOpção inválida!" +
                RESET
            );

            System.out.print("> ");

            r1 = scan.nextInt();
            scan.nextLine();
        }

        if(r1 == 2){

            System.out.println(
                RED +
                "\nEncerrando jogo..." +
                RESET
            );

            scan.close();
            return;
        }

        System.out.println(
            GREEN +
            "\nDigite o nome de seu personagem:" +
            RESET
        );

        System.out.print("> ");
        nome = scan.nextLine();

        System.out.println(
            YELLOW +
            "\nEscolha sua vocação:\n" +
            RESET
        );

        System.out.println("⚔  1 - Cavaleiro");
        System.out.println("✝  2 - Monge");
        System.out.println("🏹 3 - Arqueiro");
        System.out.println("🎵 4 - Bardo");
        System.out.println("☠  5 - Gnóstico");
        System.out.println("✡  6 - Judeu");

        System.out.print("\n> ");

        r1 = scan.nextInt();
        scan.nextLine();

        while(r1 < 1 || r1 > 6){

            System.out.println(
                RED +
                "\nClasse inválida!" +
                RESET
            );

            System.out.print("> ");

            r1 = scan.nextInt();
            scan.nextLine();
        }

        switch(r1){

            case 1:
                cls = base.new Cavaleiro();
                break;

            case 2:
                cls = base.new Monge();
                break;

            case 3:
                cls = base.new Arqueiro();
                break;

            case 4:
                cls = base.new Bardo();
                break;

            case 5:
                cls = base.new Gnostico();
                break;

            case 6:
                cls = base.new Judeu();
                break;
        }

        Personagem p = new Personagem(nome, cls);

        System.out.println(
            PURPLE +
            "\n═══════════════════ PERSONAGEM CRIADO ═══════════════════" +
            RESET
        );

        System.out.println(
            GREEN + "Nome: " + RESET + p.getNome()
        );

        System.out.println(
            GREEN + "Classe: " + RESET + p.getNomeClasse()
        );

        System.out.println(
            GREEN + "Nível: " + RESET + p.getNivel()
        );

        System.out.println(
            GREEN + "Vida: " + RESET + p.getVida()
        );

        System.out.println(
            CYAN +
            "\nATRIBUTOS" +
            RESET
        );

        p.mostrarAtributos();

        System.out.println(
            PURPLE +
            "══════════════════════════════════════════════════════════" +
            RESET
        );

        System.out.println(
            YELLOW +
            "\nPressione ENTER para iniciar sua jornada..." +
            RESET
        );

        scan.nextLine();

        if(p.getNomeClasse().equals("Monge")){

            CampanhaMonge jm = new CampanhaMonge(p);
            jm.iniciar();
        }

        scan.close();
    }
}