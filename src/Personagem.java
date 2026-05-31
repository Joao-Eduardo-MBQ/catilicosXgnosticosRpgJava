package src;


public class Personagem {
    public static final String RESET = "\u001B[0m";
    public static final String YELLOW = "\u001B[33m";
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
            System.out.println(YELLOW + "Parabéns! Você subiu para o nível " + this.nivel + "!" + RESET);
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

    public int getInteligencia() { 
        return clas.inteligencia; 
    }

    public int getDestreza() { 
        return clas.destreza; 
    }

    public int getCarisma() { 
        return clas.carisma; 
    }

    public int getResistencia() { 
        return clas.resistencia; 
    }
    
    public int getFe() { 
        return clas.fe; 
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
