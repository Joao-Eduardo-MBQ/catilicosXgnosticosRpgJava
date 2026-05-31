package src;

public class Personagem {
    private String nome;
    private int vida = 70;
    private int nivel = 1;
    private int xp = 0;
    private String esp;

    public void ganharXP(int xp) {
        this.xp += xp;
        if (this.xp >= 100) {
            this.nivel++;
            this.xp -= 100;
            System.out.println("Parabéns! Você subiu para o nível " + this.nivel + "!");
        }
    }

        public void atacar() {
            System.out.println("\n===========================================================================");  
            System.out.println("Atacou!");
    }

    private classes clas;

    public Personagem(String nome, classes clas) {
        this.nome = nome;
        this.clas= clas;
        this.esp = clas.esp;
    }

    public void especial() {
        System.out.println(esp);
    }

    public String getNomeClasse() {
        return this.clas.getClass().getSimpleName();
    }

    public String getNome() {
        return nome;
    }

    public int getVida(){
        return vida;
    }

    public void setVida(int vida){
        this.vida = vida;
    }

    public int getNivel(){
        return nivel;
    }

    public void setNivel(int nivel){
        this.nivel = nivel;
    }

    public void mostrarAtributos() {
        clas.mostrarAtributos();        
    }

    public int getForca() {
        return clas.forca;
    }
 
}
