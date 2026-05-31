package src;

public abstract class classes {
    protected int forca, destreza, sabedoria, inteligencia, carisma, resistencia, fe;
    protected String esp;
    
    public void mostrarAtributos() {
        System.out.println("Força: " + forca);
        System.out.println("Destreza: " + destreza);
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
        this.inteligencia = 4;
        this.carisma = 6;
        this.resistencia = 8;
        this.fe = 5;
        this.esp = "Especial: Corte de Honra!";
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
        this.esp = "Especial: Benção!";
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
        this.esp = "Especial: Chuva de Flechas!";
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
        this.esp = "Especial: Canção de Batalha!";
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
        this.esp = "Especial: Endura!";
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
        this.esp = "Especial: Roubou seu dinheiro e abriu um banco para te endividar!";
        }

    }

}
