package src;

public class Personagem {
    private String nome;
    private int vida = 100;
    private int nivel = 1;

    private classes clas;

    public Personagem(String nome, classes clas) {
        this.nome = nome;
        this.clas= clas;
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
    
}
