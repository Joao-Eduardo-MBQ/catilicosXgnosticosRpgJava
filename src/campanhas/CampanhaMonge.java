package src.campanhas;

import java.util.Scanner;

import src.Personagem;
import src.combate;

public class CampanhaMonge {

    private Personagem p;
    private Scanner scan;

    private static final String RESET = "\u001B[0m";
    private static final String CYAN = "\u001B[36m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String PURPLE = "\u001B[35m";
    private static final String BOLD = "\u001B[1m";

    public CampanhaMonge(Personagem p) {
        this.p = p;
        this.scan = new Scanner(System.in);
    }

    private void titulo(String texto) {

        System.out.println(
                PURPLE + BOLD +
                "\n╔════════════════════════════════════════════════════════════════════╗");

        System.out.printf(
                "║ %-66s ║\n",
                texto);

        System.out.println(
                "╚════════════════════════════════════════════════════════════════════╝"
                        + RESET);
    }

    private void narracao(String texto) {

        System.out.println(
                CYAN +
                "\n────────────────────────────────────────────────────────────────────"
                        + RESET);

        System.out.println(texto);

        System.out.println(
                CYAN +
                "────────────────────────────────────────────────────────────────────"
                        + RESET);
    }

    private void dialogo(String personagem, String fala) {

        System.out.println(
                YELLOW +
                "\n[" + personagem + "] "
                        + RESET +
                        fala);
    }

    private void continuar() {

        System.out.println(
                GREEN +
                "\n⮞ Pressione ENTER para continuar..."
                        + RESET);

        scan.nextLine();
    }

    public void iniciar() {

        int r;

        titulo("ANO DO SENHOR DE 1247");

        narracao(
                "Muito antes de empunhar qualquer arma ou enfrentar qualquer inimigo,\n" +
                "tu eras apenas um jovem noviço do Mosteiro de São Bento do Vale.\n\n" +
                "Situado entre montanhas cobertas por pinheiros e envolto pela névoa\n" +
                "das primeiras horas do dia, o mosteiro parecia existir fora do tempo.\n\n" +
                "Ali os sinos marcavam não apenas as horas,\n" +
                "mas o próprio ritmo da alma.");

        continuar();

        titulo("MOSTEIRO DE SÃO BENTO");

        narracao(
                "A aurora mal havia rompido quando os sinos tocaram Matinas.\n\n" +
                "Os corredores de pedra ecoavam o canto dos monges.\n\n" +
                "A chama das velas dançava diante das imagens dos santos.\n\n" +
                "Após as orações, o Abade Gregório chama-te ao scriptorium.");

        System.out.println("\n1 - Ir imediatamente.");
        System.out.println("2 - Passar primeiro pela capela.");

        r = scan.nextInt();
        scan.nextLine();

        if (r == 2) {

            titulo("A CAPELA");

            narracao(
                    "A capela encontra-se vazia.\n\n" +
                    "Apenas a luz dos vitrais toca o chão.\n\n" +
                    "Teus olhos repousam sobre o crucifixo.\n\n" +
                    "Por um instante sentes um estranho peso em teu coração.\n\n" +
                    "Como se algo estivesse prestes a acontecer.");

            continuar();
        }

        titulo("SCRIPTORIUM");

        dialogo(
                "Abade Gregório",
                "Meu filho, recebemos recentemente alguns manuscritos vindos das ruínas de um antigo mosteiro ao norte.");

        dialogo(
                "Abade Gregório",
                "Preciso que os catalogues.");

        continuar();

        titulo("OS MANUSCRITOS");

        narracao(
                "Durante horas examinas tratados de teologia,\n" +
                "comentários das Escrituras e vidas dos santos.\n\n" +
                "Então encontras algo estranho.\n\n" +
                "Um códice encadernado em couro negro.\n\n" +
                "Sem título.\n\n" +
                "Sem qualquer símbolo cristão.");

        System.out.println("\n1 - Abrir o códice.");
        System.out.println("2 - Levar diretamente ao Abade.");

        r = scan.nextInt();
        scan.nextLine();

        if (r == 1) {

            titulo("O CÓDICE NEGRO");

            narracao(
                    "As páginas parecem antigas além da conta.\n\n" +
                    "Uma frase imediatamente chama tua atenção:\n\n" +
                    "\"A matéria é a prisão.\n" +
                    "A carne é a corrente.\n" +
                    "O criador deste mundo é um impostor.\"\n\n" +
                    "Um arrepio percorre tua espinha.");

            continuar();
        }

        titulo("A HERESIA");

        dialogo(
                "Abade Gregório",
                "Pelas Chagas de Cristo...");

        dialogo(
                "Abade Gregório",
                "Onde encontraste isto?");

        dialogo(
                "Abade Gregório",
                "Trata-se de uma heresia muito antiga.");

        dialogo(
                "Abade Gregório",
                "Há séculos pensávamos que seus seguidores haviam desaparecido.");

        continuar();

        titulo("A TEMPESTADE");

        narracao(
                "Naquela noite uma tempestade cai sobre o vale.\n\n" +
                "Os trovões fazem tremer os vitrais.\n\n" +
                "Muito depois das Completas,\n" +
                "és despertado por gritos que ecoam pelos corredores.");

        continuar();

                titulo("FOGO NA BIBLIOTECA");

        dialogo(
                "Monge Desconhecido",
                "A biblioteca! A biblioteca está em chamas!");

        narracao(
                "O corredor enche-se de passos apressados.\n\n" +
                "Monges correm carregando baldes d'água enquanto outros tentam salvar manuscritos centenários.\n\n" +
                "O cheiro de fumaça espalha-se pelo mosteiro.");

        System.out.println("\n1 - Correr para a biblioteca.");
        System.out.println("2 - Procurar o Abade Gregório.");

        r = scan.nextInt();
        scan.nextLine();

        if(r == 1){

            titulo("A BIBLIOTECA");

            narracao(
                    "As chamas já consumiam parte das estantes.\n\n" +
                    "Páginas voavam pelo ar como folhas levadas pelo vento.\n\n" +
                    "Por um instante teu coração aperta-se ao ver séculos de conhecimento desaparecerem.");

            continuar();

        } else {

            titulo("O ABADE");

            narracao(
                    "Tu procuras pelo Abade Gregório entre a confusão.\n\n" +
                    "Ninguém sabe onde ele está.\n\n" +
                    "Um estranho pressentimento instala-se em teu espírito.");

            continuar();
        }

        titulo("A SOMBRA");

        narracao(
                "Enquanto atravessas o claustro iluminado pelos relâmpagos,\n\n" +
                "percebes uma figura encapuzada movendo-se rapidamente na direção das criptas.\n\n" +
                "Algo nela chama tua atenção.");

        continuar();

        narracao(
                "Quando um relâmpago corta o céu,\n\n" +
                "o brilho de um medalhão torna-se visível.\n\n" +
                "Uma serpente devorando a própria cauda.\n\n" +
                "O mesmo símbolo encontrado no códice negro.");

        continuar();

        titulo("DECISÃO");

        System.out.println("1 - Seguir o encapuzado.");
        System.out.println("2 - Ignorá-lo e ajudar os monges.");

        r = scan.nextInt();
        scan.nextLine();

        if(r == 2){

            narracao(
                    "Tu tentas ajudar os monges.\n\n" +
                    "Entretanto, enquanto transportas água,\n\n" +
                    "percebes novamente a figura desaparecendo na escuridão.\n\n" +
                    "A sensação de que ela está ligada aos acontecimentos torna-se impossível de ignorar.");

            continuar();
        }

        titulo("AS CRIPTAS");

        narracao(
                "Tu segues a figura através de uma antiga porta de ferro.\n\n" +
                "Escadas de pedra conduzem às profundezas do mosteiro.\n\n" +
                "O ar torna-se frio e úmido.\n\n" +
                "Cada passo ecoa pelas galerias subterrâneas.");

        continuar();

        narracao(
                "As criptas são muito mais antigas que o próprio mosteiro.\n\n" +
                "Alguns dizem que foram construídas sobre ruínas romanas.\n\n" +
                "Outros afirmam que já eram antigas quando os romanos chegaram.");

        continuar();

        titulo("O TÚNEL");

        narracao(
                "Após vários minutos caminhando,\n\n" +
                "encontras marcas recentes na poeira.\n\n" +
                "Pegadas.\n\n" +
                "Muitas pegadas.\n\n" +
                "Alguém tem utilizado aquelas passagens.");

        continuar();

        titulo("A CÂMARA ESCONDIDA");

        narracao(
                "O corredor termina diante de uma enorme porta de pedra.\n\n" +
                "Empurrando-a lentamente,\n\n" +
                "tu descobres uma câmara subterrânea desconhecida.");

        continuar();

        narracao(
                "Velas negras iluminam o ambiente.\n\n" +
                "Estranhos símbolos cobrem as paredes.\n\n" +
                "No centro encontra-se um altar profanado.");

        continuar();

        titulo("O HEREGE");

        dialogo(
                "Figura Encapuzada",
                "Então finalmente chegaste.");

        dialogo(
                "Figura Encapuzada",
                "O pequeno escriba do mosteiro.");

        continuar();

        dialogo(
                p.getNome(),
                "Quem és tu?");

        System.out.println();

        dialogo(
                "Figura Encapuzada",
                "Alguém que despertou da mentira.");

        dialogo(
                "Figura Encapuzada",
                "Alguém que viu além das correntes da carne.");

        continuar();

        titulo("A HERESIA GNÓSTICA");

        dialogo(
                "Herege",
                "Vosso Deus não passa de um carcereiro.");

        dialogo(
                "Herege",
                "Este mundo é uma prisão.");

        dialogo(
                "Herege",
                "A matéria é corrupção.");

        dialogo(
                "Herege",
                "A verdadeira luz encontra-se além deste cosmos decadente.");

        continuar();

        dialogo(
                p.getNome(),
                "Blasfêmia.");

        dialogo(
                p.getNome(),
                "Tudo que existe foi criado por Deus e é bom.");

        dialogo(
                p.getNome(),
                "A criação caiu, mas não é má em sua essência.");

        continuar();

        titulo("O DESPERTAR");

        dialogo(
                "Herege",
                "Pobre monge.");

        dialogo(
                "Herege",
                "Ainda acorrentado ao Demiurgo.");

        dialogo(
                "Herege",
                "Mas não importa.");

        dialogo(
                "Herege",
                "Quando o Ritual terminar, toda esta região despertará.");

        continuar();

        narracao(
                "O homem retira lentamente o capuz.\n\n" +
                "Seu rosto encontra-se marcado por cicatrizes.\n\n" +
                "Os olhos parecem consumidos por um fanatismo doentio.");

        continuar();

        titulo("COMBATE");

        System.out.println(
                RED + BOLD +

                "\n" +
                " ██████╗ ██████╗ ███╗   ███╗██████╗  █████╗ ████████╗███████╗\n" +
                "██╔════╝██╔═══██╗████╗ ████║██╔══██╗██╔══██╗╚══██╔══╝██╔════╝\n" +
                "██║     ██║   ██║██╔████╔██║██████╔╝███████║   ██║   █████╗\n" +
                "██║     ██║   ██║██║╚██╔╝██║██╔══██╗██╔══██║   ██║   ██╔══╝\n" +
                "╚██████╗╚██████╔╝██║ ╚═╝ ██║██████╔╝██║  ██║   ██║   ███████╗\n" +
                " ╚═════╝ ╚═════╝ ╚═╝     ╚═╝╚═════╝ ╚═╝  ╚═╝   ╚═╝   ╚══════╝\n"

                + RESET);

        System.out.println(
                RED +
                "\n HEREGE GNÓSTICO "
                + RESET);

        System.out.println(
                "\nUm fanático empunhando uma adaga ritual avança em sua direção.");

        continuar();

        combate c = new combate();
        c.iniciarCombate(p);

    }
}