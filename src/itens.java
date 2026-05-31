package src;

public class itens {
    int dinheiro = 100;
    int poçãoVida = 3;
    int bomba = 1;
    int opçao=2;

    inimigos inimigo = new inimigos("Gnostico", 50, 10);

    public void mostrarItensComb() {
        System.out.println("\n===========================================================================");  
        System.out.println("1- Poção de Vida: " + poçãoVida);
        System.out.println("2- Bomba: " + bomba);
    }

    public int getDinheiro() {
        return dinheiro;
    }
    public void setDinheiro(int dinheiro) {
        this.dinheiro = dinheiro;
    }

    public int getPoçãoVida() {
        return poçãoVida;
    }

    public void setPoçãoVida(int poçãoVida) {
        this.poçãoVida = poçãoVida;
    }

    public void usarPoçãoVida(Personagem p) {
        if (poçãoVida > 0) {
            p.setVida(p.getVida() + 50);
            poçãoVida--;
            System.out.println("\n===========================================================================");  
            System.out.println("Você usou uma poção de vida! Vida atual: " + p.getVida());
        } else {
            System.out.println("\n===========================================================================");  
            System.out.println("Você não tem mais poções de vida!");
        }
    }

    public int getBomba() {
        return bomba;
    }

    public void setBomba(int bomba) {
        this.bomba = bomba;
    }

    public void usarBomba(Personagem p) {
        if (bomba > 0) {
            inimigo.setVida(inimigo.getVida() - 30);
            bomba--;
            System.out.println("\n===========================================================================");  
            System.out.println("Você usou uma bomba! Vida atual do inimigo: " + inimigo.getVida());
        } else {
            System.out.println("\n===========================================================================");  
            System.out.println("Você não tem mais bombas!");
        }
    }
}
