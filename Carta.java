package BlackJack;

public class Carta {
    public enum Palo {
        CORAZONES, DIAMANTES, TREBOLES, PICAS
    }
    private int numero;
    private Palo palo;

    public Carta(Palo palo, int numero) {
    this.numero = numero;
    this.palo = palo;
    }

    public int getNumero() {
        return numero;
    }

    public Palo getPalo() {
        return palo;
    }

    @Override
    public String toString() {
        switch (numero) {
            case 1:
                if (palo== Palo.PICAS) {
                    System.out.println("A♠");
                } else if (palo== Palo.CORAZONES) {
                    System.out.println("A♥");
                } else if (palo== Palo.DIAMANTES) {
                    System.out.println("A♦");
                } else if (palo== Palo.TREBOLES) {
                    System.out.println("A♣");
                }
                break;
            case 11:
                if (palo== Palo.PICAS) {
                    System.out.println("J♠");
                } else if (palo== Palo.CORAZONES) {
                    System.out.println("J♥");
                } else if (palo== Palo.DIAMANTES) {
                    System.out.println("J♦");
                } else if (palo== Palo.TREBOLES) {
                    System.out.println("J♣");
                }
                break;
            case 12:
                if (palo== Palo.PICAS) {
                    System.out.println("Q♠");
                } else if (palo== Palo.CORAZONES) {
                    System.out.println("Q♥");
                } else if (palo== Palo.DIAMANTES) {
                    System.out.println("Q♦");
                } else if (palo== Palo.TREBOLES) {
                    System.out.println("Q♣");
                }
                break;
            case 13:
                if (palo== Palo.PICAS) {
                    System.out.println("K♠");
                } else if (palo== Palo.CORAZONES) {
                    System.out.println("K♥");
                } else if (palo== Palo.DIAMANTES) {
                    System.out.println("K♦");
                } else if (palo== Palo.TREBOLES) {
                    System.out.println("K♣");
                }
                break;
            default:
                if (palo== Palo.PICAS) {
                    System.out.println(numero+"♠");
                } else if (palo== Palo.CORAZONES) {
                    System.out.println(numero+"♥");
                } else if (palo== Palo.DIAMANTES) {
                    System.out.println(numero+"♦");
                } else if (palo== Palo.TREBOLES) {
                    System.out.println(numero+"♣");
                }
        }
        return "";
    }
}