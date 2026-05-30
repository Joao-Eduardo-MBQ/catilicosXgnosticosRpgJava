package src;

public abstract class classes {
    protected int forca, destreza, sabedoria, inteligencia, carisma, resistencia, fe;
    
    public void mostrarAtributos() {
        System.out.println("Força: " + forca);
        System.out.println("Destreza: " + destreza);
        System.out.println("Inteligência: " + inteligencia);
        System.out.println("Carisma: " + carisma);
        System.out.println("Resistência: " + resistencia);
        System.out.println("Fé: " + fe);
    }

    public void atacar() {
        System.out.println("Atacou!");
    }


    //CAVALEIRO============================================================================================

    public class Cavaleiro extends classes{

    public Cavaleiro() {
        this.forca = 8;
        this.destreza = 5;
        this.inteligencia = 4;
        this.carisma = 6;
        this.resistencia = 8;
        this.fe = 5;
        }
    
    public void espadada(){
        System.out.println("Espadada!");
    }
    }

    //MONGE============================================================================================

    public class Monge extends classes {

    public Monge() {
        this.forca = 3;
        this.destreza = 4;
        this.inteligencia = 9;
        this.carisma = 6;
        this.resistencia = 4;
        this.fe = 10;
        }

    public void benca(){
        System.out.println("Benção!");
    }
    }

    //ARQUEIRO============================================================================================

    public class Arqueiro extends classes {

    public Arqueiro() {
        this.forca = 6;
        this.destreza = 9;
        this.inteligencia = 5;
        this.carisma = 4;
        this.resistencia = 5;
        this.fe = 4;
        }

    public void flechada(){
        System.out.println("Flechada!");
    }
    }

    //BARDO===============================================================================================

    public class Bardo extends classes {

    public Bardo() {
        this.forca = 4;
        this.destreza = 6;
        this.inteligencia = 6;
        this.carisma = 10;
        this.resistencia = 4;
        this.fe = 5;
        }
    
    public void cantanda(){
        System.out.println("Cantada!");
    }
    }

    //GNOSTICO============================================================================================

    public class Gnostico extends classes {

    public Gnostico() {
        this.forca = 3;
        this.destreza = 4;
        this.inteligencia = 8;
        this.carisma = 4;
        this.resistencia = 3;
        this.fe = 2;
        }

    public void endura(){
        System.out.println("Endura!");
    }

    public void heresia(){
        System.out.println("Heresia proferida!");
    }

    }

    //JUDEU===============================================================================================

    public class Judeu extends classes {

    public Judeu() {
        this.forca = 4;
        this.destreza = 5;
        this.inteligencia = 7;
        this.carisma = 5;
        this.resistencia = 5;
        this.fe = 8;
        }

    public void dinheiro(){
        System.out.println("Te convenceu a dar seu dinheiro a ele e abriu um banco!");
    }
    public void cuspe(){
        System.out.println("Cuspiu em você!");
    }
    }

}
