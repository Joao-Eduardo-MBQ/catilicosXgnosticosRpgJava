package src;

public class jogo extends main {

    private Personagem p;

    public jogo(Personagem p) {
        this.p = p;
    }

    public void iniciar() {

        System.out.println("\n=======================================================================================================");
        System.out.println("Começando sua jornada "+p.getNome()+"... Você é um jovem " + p.getNomeClasse() + " que acaba de chegar a uma cidade movimentada. O que você deseja fazer?");
        System.out.println("1 - Visitar a taverna local para obter informações e talvez encontrar companheiros de aventura.");
        System.out.println("2 - Ir à loja de equipamentos para comprar armas e armaduras.");
        System.out.println("=======================================================================================================");
    }
}
