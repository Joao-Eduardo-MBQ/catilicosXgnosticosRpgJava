package src.campanhas;

import java.util.Scanner;

import src.Personagem;
import src.combate;

public class CampanhaMonge {

    private Personagem p;
    private Scanner scan;

    // Penalidades acumuladas para o combate final
    private int penalidade_vida = 0;      // vida perdida antes do combate
    private int penalidade_forca_inimigo = 0; // buff no inimigo por falhas

    private static final String RESET  = "\u001B[0m";
    private static final String CYAN   = "\u001B[36m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED    = "\u001B[31m";
    private static final String GREEN  = "\u001B[32m";
    private static final String PURPLE = "\u001B[35m";
    private static final String BOLD   = "\u001B[1m";
    private static final String DIM    = "\u001B[2m";

    public CampanhaMonge(Personagem p) {
        this.p = p;
        this.scan = new Scanner(System.in);
    }

    // ─── helpers de UI ────────────────────────────────────────────────────────

    private void titulo(String texto) {
        System.out.println(
            PURPLE + BOLD +
            "\n╔════════════════════════════════════════════════════════════════════╗");
        System.out.printf(
            "║ %-66s ║\n", texto);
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
            YELLOW + "\n[" + personagem + "] " + RESET + fala);
    }

    private void continuar() {
        System.out.println(GREEN + "\n⮞ Pressione ENTER para continuar..." + RESET);
        scan.nextLine();
    }

    /** Exibe uma opção bloqueada por atributo — mostra ao jogador, mas sinaliza requisito. */
    private void opcaoAtributo(int numero, String atributo, int requisito, String descricao) {
        boolean temAtributo = verificarAtributo(atributo, requisito);
        if (temAtributo) {
            System.out.println(
                GREEN + numero + " [" + atributo + " " + requisito + "+] " + RESET + descricao);
        } else {
            System.out.println(
                DIM + RED + numero + " [" + atributo + " " + requisito + "+ — INSUFICIENTE] " + RESET
                + DIM + descricao + RESET);
        }
    }

    /** Retorna true se o personagem possui o atributo no nível exigido. */
    private boolean verificarAtributo(String atributo, int requisito) {
        switch (atributo.toLowerCase()) {
            case "fé":           return p.getFe()           >= requisito;
            case "inteligência": return p.getInteligencia() >= requisito;
            case "forca":        return p.getForca()        >= requisito;
            case "carisma":      return p.getCarisma()      >= requisito;
            case "destreza":     return p.getDestreza()     >= requisito;
            case "resistência":  return p.getResistencia()  >= requisito;
            default:             return false;
        }
    }

    /** Lê uma escolha válida dentro do intervalo [1, max]. */
    private int lerEscolha(int max) {
        int r = -1;
        while (r < 1 || r > max) {
            System.out.print(CYAN + "\nEscolha: " + RESET);
            try {
                r = Integer.parseInt(scan.nextLine().trim());
            } catch (NumberFormatException e) {
                r = -1;
            }
            if (r < 1 || r > max)
                System.out.println(RED + "Opção inválida. Escolha entre 1 e " + max + "." + RESET);
        }
        return r;
    }

    /** Aplica penalidade de vida e narra a consequência. */
    private void falhaAtributo(String descricao, int danoVida) {
        System.out.println(RED + "\n✗ FALHA — " + descricao + RESET);
        if (danoVida > 0) {
            penalidade_vida += danoVida;
            System.out.println(YELLOW + "  Você perde " + danoVida + " pontos de vida." + RESET);
        }
        continuar();
    }

    /** Aplica buff no inimigo e narra a consequência. */
    private void falhaAtributoInimigo(String descricao, int buffForca) {
        System.out.println(RED + "\n✗ FALHA — " + descricao + RESET);
        if (buffForca > 0) {
            penalidade_forca_inimigo += buffForca;
            System.out.println(YELLOW + "  O inimigo ganha +" + buffForca + " de força neste combate." + RESET);
        }
        continuar();
    }

    // ─── campanha ─────────────────────────────────────────────────────────────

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

        // ── CENA 1: Scriptorium ──────────────────────────────────────────────

        titulo("MOSTEIRO DE SÃO BENTO");

        narracao(
            "A aurora mal havia rompido quando os sinos tocaram Matinas.\n\n" +
            "Os corredores de pedra ecoavam o canto dos monges.\n\n" +
            "A chama das velas dançava diante das imagens dos santos.\n\n" +
            "Após as orações, o Abade Gregório chama-te ao scriptorium.");

        System.out.println("\n1 - Ir imediatamente.");
        System.out.println("2 - Passar primeiro pela capela.");

        r = lerEscolha(2);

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

        // ── CENA 2: O Códice ─────────────────────────────────────────────────

        titulo("SCRIPTORIUM");

        dialogo("Abade Gregório",
            "Meu filho, recebemos recentemente alguns manuscritos vindos das ruínas de um antigo mosteiro ao norte.");
        dialogo("Abade Gregório", "Preciso que os catalogues.");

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
        opcaoAtributo(3, "inteligência", 7,
            "Examinar a encadernação antes de abrir — talvez revele algo sobre sua origem.");

        r = lerEscolha(3);
                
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

        } else if (r == 3) {

            if (verificarAtributo("inteligência", 7)) {
                titulo("A ENCADERNAÇÃO");
                narracao(
                    "Antes de abrir o códice, examinas cuidadosamente a capa.\n\n" +
                    "O couro apresenta marcas de costura incomuns — feitas às pressas.\n\n" +
                    "Nas bordas internas, quase invisível, um símbolo gravado a fogo:\n" +
                    "uma serpente devorando a própria cauda.\n\n" +
                    "Reconheces o Ouroboros — símbolo associado a seitas heréticas do Oriente.\n\n" +
                    "Esta descoberta ficará contigo.");
                System.out.println(GREEN + "\n✓ Você reconheceu o símbolo do Ouroboros com antecedência." + RESET);
                System.out.println(YELLOW + "  Isso te dará vantagem ao enfrentar o herege." + RESET);
                penalidade_forca_inimigo -= 2; // vantagem acumulada
                continuar();
            } else {
                falhaAtributo(
                    "Tua inteligência não é suficiente para decifrar os detalhes da encadernação.\n" +
                    "Apenas apertaste o livro sem compreender o que viste.",
                    0);
            }
        }

        // ── CENA 3: Revelação ao Abade ───────────────────────────────────────

        titulo("A HERESIA");

        dialogo("Abade Gregório", "Pelas Chagas de Cristo...");
        dialogo("Abade Gregório", "Onde encontraste isto?");
        dialogo("Abade Gregório", "Trata-se de uma heresia muito antiga.");
        dialogo("Abade Gregório", "Há séculos pensávamos que seus seguidores haviam desaparecido.");

        continuar();

        // ── CENA 4: O Incêndio ───────────────────────────────────────────────

        titulo("A TEMPESTADE");

        narracao(
            "Naquela noite uma tempestade cai sobre o vale.\n\n" +
            "Os trovões fazem tremer os vitrais.\n\n" +
            "Muito depois das Completas,\n" +
            "és despertado por gritos que ecoam pelos corredores.");

        continuar();

        titulo("FOGO NA BIBLIOTECA");

        dialogo("Monge Desconhecido", "A biblioteca! A biblioteca está em chamas!");

        narracao(
            "O corredor enche-se de passos apressados.\n\n" +
            "Monges correm carregando baldes d'água enquanto outros tentam salvar manuscritos centenários.\n\n" +
            "O cheiro de fumaça espalha-se pelo mosteiro.");

        System.out.println("\n1 - Correr para a biblioteca.");
        System.out.println("2 - Procurar o Abade Gregório.");
        opcaoAtributo(3, "fé", 8,
            "Ajoelhar-te e rezar — pedir a Deus que proteja os irmãos e te guie.");

        r = lerEscolha(3);

        if (r == 1) {

            titulo("A BIBLIOTECA");
            narracao(
                "As chamas já consumiam parte das estantes.\n\n" +
                "Páginas voavam pelo ar como folhas levadas pelo vento.\n\n" +
                "Por um instante teu coração aperta-se ao ver séculos de conhecimento desaparecerem.\n\n" +
                "A fumaça densa faz arder os olhos e a garganta.");
            System.out.println(YELLOW + "\n  A fumaça tira 5 pontos de vida." + RESET);
            penalidade_vida += 5;
            continuar();

        } else if (r == 2) {

            titulo("O ABADE");
            narracao(
                "Tu procuras pelo Abade Gregório entre a confusão.\n\n" +
                "Ninguém sabe onde ele está.\n\n" +
                "Um estranho pressentimento instala-se em teu espírito.");
            continuar();

        } else {

            if (verificarAtributo("fé", 8)) {
                titulo("A ORAÇÃO");
                narracao(
                    "Tu te ajoelhas ali mesmo, no corredor iluminado pelo fogo distante.\n\n" +
                    "As palavras brotam naturais: Deus te guia, a tempestade amaina por um instante.\n\n" +
                    "Quando te levantas, tua mente está clara.\n\n" +
                    "E teu coração está firme.");
                System.out.println(GREEN + "\n✓ A oração restaura 5 pontos de vida e fortalece teu espírito." + RESET);
                penalidade_vida -= 5; // cura antecipada
                continuar();
            } else {
                falhaAtributo(
                    "Tua fé ainda é frágil.\n" +
                    "As palavras não vêm. O silêncio pesa.\n" +
                    "A angústia te consome e tu te sentes paralisado por um longo momento.\n" +
                    "Quando te recompões, parte da biblioteca já ardeu.",
                    5);
            }
        }

        // ── CENA 5: A Sombra ─────────────────────────────────────────────────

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

        // ── CENA 6: Decisão ──────────────────────────────────────────────────

        titulo("DECISÃO");

        System.out.println("\n1 - Seguir o encapuzado.");
        System.out.println("2 - Ignorá-lo e ajudar os monges.");
        opcaoAtributo(3, "carisma", 5,
            "Gritar para um irmão próximo e pedir que te siga como testemunha.");

        r = lerEscolha(3);

        if (r == 2) {
            narracao(
                "Tu tentas ajudar os monges.\n\n" +
                "Entretanto, enquanto transportas água,\n\n" +
                "percebes novamente a figura desaparecendo na escuridão.\n\n" +
                "A sensação de que ela está ligada aos acontecimentos torna-se impossível de ignorar.");
            continuar();

        } else if (r == 3) {

            if (verificarAtributo("carisma", 5)) {
                titulo("O IRMÃO TESTEMUNHA");
                narracao(
                    "Tuas palavras têm peso. O Irmão Tomás para imediatamente.\n\n" +
                    "— Eu vi também. Vai. Eu aviso o Abade.\n\n" +
                    "Sabendo que terás um testemunho, avances mais confiante.\n\n" +
                    "O herege não poderá negar o que fez.");
                System.out.println(GREEN + "\n✓ Irmão Tomás alertará o Abade. O inimigo perde 2 de força (intimidado)." + RESET);
                penalidade_forca_inimigo -= 2;
                continuar();
            } else {
                falhaAtributo(
                    "Tuas palavras soam confusas na correria.\n" +
                    "O irmão mal te ouve antes de correr para longe.\n" +
                    "Tu segues sozinho, mais nervoso do que antes.",
                    0);
            }
        }

        // ── CENA 7: As Criptas ───────────────────────────────────────────────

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

        // ── CENA 8: Confronto Verbal ─────────────────────────────────────────

        titulo("O HEREGE");

        dialogo("Figura Encapuzada", "Então finalmente chegaste.");
        dialogo("Figura Encapuzada", "O pequeno escriba do mosteiro.");

        continuar();

        dialogo(p.getNome(), "Quem és tu?");
        System.out.println();
        dialogo("Figura Encapuzada", "Alguém que despertou da mentira.");
        dialogo("Figura Encapuzada", "Alguém que viu além das correntes da carne.");

        continuar();

        titulo("A HERESIA GNÓSTICA");

        dialogo("Herege", "Vosso Deus não passa de um carcereiro.");
        dialogo("Herege", "Este mundo é uma prisão.");
        dialogo("Herege", "A matéria é corrupção.");
        dialogo("Herege", "A verdadeira luz encontra-se além deste cosmos decadente.");

        continuar();

        // ── Escolha: Refutar o herege ─────────────────────────────────────────
        titulo("REFUTAÇÃO");

        System.out.println("\nO herege aguarda tua resposta. Como respondes?");
        System.out.println("\n1 - Acusá-lo de blasfêmia e partir para o confronto.");
        opcaoAtributo(2, "inteligência", 8,
            "Refutar teologicamente o Gnosticismo com argumentos da Patrística.");
        opcaoAtributo(3, "fé", 9,
            "Recitar o Credo e erguer uma prece, invocando a proteção divina.");

        r = lerEscolha(3);

        if (r == 1) {

            dialogo(p.getNome(), "Blasfêmia.");
            dialogo(p.getNome(), "Tudo que existe foi criado por Deus e é bom.");
            dialogo(p.getNome(), "A criação caiu, mas não é má em sua essência.");

        } else if (r == 2) {

            if (verificarAtributo("inteligência", 8)) {
                titulo("A REFUTAÇÃO TEOLÓGICA");
                dialogo(p.getNome(),
                    "Irineu de Lyon já demoliu este erro há mil anos.");
                dialogo(p.getNome(),
                    "O Logos se fez carne — e isso santifica a matéria, não a condena.");
                dialogo(p.getNome(),
                    "Tua gnose é orgulho disfarçado de iluminação.");
                narracao("O herege hesita por um instante.\nUma sombra de dúvida cruza seu rosto.");
                System.out.println(GREEN + "\n✓ Refutação precisa. O herege perde 3 de força (abalado)." + RESET);
                penalidade_forca_inimigo -= 3;
                continuar();
            } else {
                falhaAtributo(
                    "Tuas palavras soam vazias. Conheces a fé, mas não os argumentos.\n" +
                    "O herege ri e avança com mais determinação.",
                    0);
                penalidade_forca_inimigo += 2;
            }

        } else {

            if (verificarAtributo("fé", 9)) {
                titulo("O CREDO");
                narracao(
                    "Tua voz ecoa pelas paredes da câmara:\n\n" +
                    "\"Creio em Deus Pai Todo-Poderoso, Criador do céu e da terra...\"\n\n" +
                    "As velas negras começam a tremer.\n\n" +
                    "O herege recua, cobrindo os ouvidos com as mãos.");
                System.out.println(GREEN + "\n✓ O poder da fé abala o ritual. O inimigo perde 4 de força." + RESET);
                penalidade_forca_inimigo -= 4;
                continuar();
            } else {
                falhaAtributo(
                    "Tua voz vacila. As palavras saem incertas.\n" +
                    "O herege sorri — ele vê tua dúvida.\n" +
                    "\"Até tua própria fé te abandona.\"",
                    8);
            }
        }

        // ── CENA 9: O Despertar ──────────────────────────────────────────────

        titulo("O DESPERTAR");

        dialogo("Herege", "Pobre monge.");
        dialogo("Herege", "Ainda acorrentado ao Demiurgo.");
        dialogo("Herege", "Mas não importa.");
        dialogo("Herege", "Quando o Ritual terminar, toda esta região despertará.");

        continuar();

        narracao(
            "O homem retira lentamente o capuz.\n\n" +
            "Seu rosto encontra-se marcado por cicatrizes.\n\n" +
            "Os olhos parecem consumidos por um fanatismo doentio.");

        continuar();

        // ── CENA 10: Preparação para o combate ───────────────────────────────

        titulo("ANTES DO COMBATE");

        System.out.println("\nO herege empunha a adaga ritual. Há um breve instante antes do ataque.");
        opcaoAtributo(1, "fé", 7,
            "Fazer o sinal da cruz e pedir proteção divina. [Recupera 10 de vida]");
        opcaoAtributo(2, "resistência", 5,
            "Assumir postura defensiva. [Reduz primeiro dano em 5]");
        System.out.println("3 - Avançar sem hesitar.");

        r = lerEscolha(3);

        if (r == 1) {
            if (verificarAtributo("fé", 7)) {
                System.out.println(GREEN + "\n✓ A bênção te fortalece. +10 de vida." + RESET);
                penalidade_vida -= 10;
                continuar();
            } else {
                falhaAtributo(
                    "Tuas mãos tremem demais. A oração não te acalma.\n" +
                    "O herege aproveita tua distração para se posicionar melhor.",
                    5);
            }
        } else if (r == 2) {
            if (verificarAtributo("resistência", 5)) {
                System.out.println(GREEN + "\n✓ Postura defensiva assumida. O primeiro golpe causará 5 a menos." + RESET);
                penalidade_vida -= 5;
                continuar();
            } else {
                falhaAtributo(
                    "Teu corpo não responde como esperavas.\n" +
                    "A postura defensiva te deixa mais lento do que protegido.",
                    3);
            }
        }

        // ── COMBATE FINAL ────────────────────────────────────────────────────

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

        System.out.println(RED + "\n HEREGE GNÓSTICO " + RESET);
        System.out.println("\nUm fanático empunhando uma adaga ritual avança em sua direção.");

        // Aplicar penalidades acumuladas
        int vidaFinal = p.getVida() - penalidade_vida;
        if (vidaFinal < 1) vidaFinal = 1; // não morre antes do combate
        p.setVida(vidaFinal);

        if (penalidade_vida > 0) {
            System.out.println(YELLOW + "\nVocê chega ao combate com " + p.getVida() + " de vida (penalidades aplicadas)." + RESET);
        }
        if (penalidade_forca_inimigo > 0) {
            System.out.println(RED + "O herege está energizado. Força do inimigo aumentada em +" + penalidade_forca_inimigo + "." + RESET);
        } else if (penalidade_forca_inimigo < 0) {
            System.out.println(GREEN + "Suas ações anteriores abalaram o herege. Força do inimigo reduzida em " + Math.abs(penalidade_forca_inimigo) + "." + RESET);
        }

        continuar();

        combate c = new combate();
        c.iniciarCombate(p);
    }
}