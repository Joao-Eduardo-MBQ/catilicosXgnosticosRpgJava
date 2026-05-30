package src;
import java.util.Scanner;
import javax.swing.JFrame;
import src.classes.Arqueiro;
import src.classes.Bardo;
import src.classes.Cavaleiro;
import src.classes.Gnostico;
import src.classes.Judeu;
import src.classes.Monge;

public class main {
    public static void main(String[] args){
        String nome;
        int r1;
        Scanner scan = new Scanner(System.in);
        classes cls = null;
        classes base = new classes() {};

        System.out.println("\n+-----------------------+");
        System.out.println("| \033[1mCatolicos X Gnosticos\033[0m |");
        System.out.println("+-----------------------+\n");

        System.out.println("1 - Criar Jogo");
        System.out.println("2 - Sair");
        
        r1 = scan.nextInt();
        scan.nextLine();

        while(r1 < 1 || r1 > 2) {
            System.out.println("Opção inválida! Por favor, escolha 1 para criar o jogo ou 2 para sair.");
            r1 = scan.nextInt();
            scan.nextLine();
        }

        if(r1 == 1){
            System.out.println("\nDigite seu nome:");
            nome = scan.nextLine();

            System.out.println("\nQual Classe você gostaria de escolher?\n\n1 - Cavaleiro\n2 - Monge\n3 - Arqueiro\n4 - Bardo\n5 - Gnostico\n6 - Judeu");
            r1 = scan.nextInt();
            scan.nextLine();
            
            while(r1 < 1 || r1 > 6) {
                System.out.println("Opção inválida! Por favor, escolha uma classe entre 1 e 6.");
                r1 = scan.nextInt();
                scan.nextLine();
            }
            switch(r1) {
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

            System.out.println("=======================================================================================================");
            System.out.println("Nome: "+p.getNome()+"\nClasse: "+p.getNomeClasse()+"\nNivel: "+p.getNivel()+"\nVida: "+p.getVida());
            p.mostrarAtributos();
            System.out.println("=======================================================================================================");

            jogo j = new jogo(p);
    
            j.iniciar();
        }
        if(r1 == 2){
            System.out.println("\nSaindo...");
        }
        
    }
    
}