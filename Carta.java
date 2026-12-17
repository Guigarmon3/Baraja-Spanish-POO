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
        String valor;
        switch (numero) {
            case 1:
                valor = "A";
                break;
            case 11:
                valor = "J";
                break;
            case 12:
                valor = "Q";
                break;
            case 13:
                valor = "K";
                break;
            default:
                valor = String.valueOf(numero);
        }

        String simbolo;
        switch (palo) {
            case PICAS:
                simbolo = "♠";
                break;
            case CORAZONES:
                simbolo = "♥";
                break;
            case DIAMANTES:
                simbolo = "♦";
                break;
            case TREBOLES:
                simbolo = "♣";
                break;
            default:
                simbolo = "";
        }

        return valor + simbolo;
    }
}
