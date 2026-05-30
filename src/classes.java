package src;

public abstract class classes {
    protected int forca, destreza, sabedoria, inteligencia, carisma, resistencia, fe;
    
    public void mostrarAtributos() {
        System.out.println("Força: " + forca);
        System.out.println("Destreza: " + destreza);
        System.out.println("Sabedoria: " + sabedoria);
        System.out.println("Inteligência: " + inteligencia);
        System.out.println("Carisma: " + carisma);
        System.out.println("Resistência: " + resistencia);
        System.out.println("Fé: " + fe);
    }

    //CAVALEIRO============================================================================================

    public class Cavaleiro extends classes{

    public Cavaleiro() {
        this.forca = 8;
        this.destreza = 5;
        this.sabedoria = 4;
        this.inteligencia = 4;
        this.carisma = 6;
        this.resistencia = 8;
        this.fe = 5;
        }
    }

    //MONGE============================================================================================

    public class Monge extends classes {

    public Monge() {
        this.forca = 3;
        this.destreza = 4;
        this.sabedoria = 8;
        this.inteligencia = 7;
        this.carisma = 6;
        this.resistencia = 4;
        this.fe = 10;
        }
    }

    //ARQUEIRO============================================================================================

    public class Arqueiro extends classes {

    public Arqueiro() {
        forca = 6;
        destreza = 9;
        sabedoria = 5;
        inteligencia = 5;
        carisma = 4;
        resistencia = 5;
        fe = 4;
        }
    }

    //BARDO===============================================================================================

    public class Bardo extends classes {

    public Bardo() {
        forca = 4;
        destreza = 6;
        sabedoria = 5;
        inteligencia = 6;
        carisma = 10;
        resistencia = 4;
        fe = 5;
        }
    }

    //GNOSTICO============================================================================================

    public class Gnostico extends classes {

    public Gnostico() {
        forca = 3;
        destreza = 4;
        sabedoria = 7;
        inteligencia = 10;
        carisma = 4;
        resistencia = 3;
        fe = 2;
        }
    }

    //JUDEU===============================================================================================

    public class Judeu extends classes {

    public Judeu() {
        forca = 4;
        destreza = 5;
        sabedoria = 8;
        inteligencia = 7;
        carisma = 5;
        resistencia = 5;
        fe = 8;
        }
    }

}
