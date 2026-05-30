package ProjetoRpg;
import java.util.Scanner;

public class main {
    public static void main(String[] args){
        String nome;
        int r1;
        Scanner scan = new Scanner(System.in);
    
        System.out.println("\n+-----------------------+");
        System.out.println("| \033[1mCatolicos X Gnosticos\033[0m |");
        System.out.println("+-----------------------+\n");

        System.out.println("1 - Novo Jogo");
        System.out.println("2 - Carregar");
        System.out.println("3 - Sair");

        r1 = scan.nextInt();


        if(r1 == 1){
            System.out.println("\nDigite seu nome:");
            nome = scan.nextLine();
        }
        if(r1 == 3){
            System.out.println("\nSaindo...");
        }
        
    }
    
}