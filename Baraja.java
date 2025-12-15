package BlackJack;

public class Baraja {
    private int cantidad = 0;
    private Carta[] array = new Carta[52];
    private int ceros = 0;

    public Baraja() {
        for (int i = 0; i < 4; i++) { // 4 Palos
            for (int j = 1; j <= 13; j++) {
                switch (i) {
                    case 0:
                        array[cantidad] = new Carta(Carta.Palo.CORAZONES, j);
                        cantidad++;
                        break;
                    case 1:
                        array[cantidad] = new Carta(Carta.Palo.DIAMANTES, j);
                        cantidad++;
                        break;
                    case 2:
                        array[cantidad] = new Carta(Carta.Palo.PICAS, j);
                        cantidad++;
                        break;
                    case 3:
                        array[cantidad] = new Carta(Carta.Palo.TREBOLES, j);
                        cantidad++;
                        break;
                    }
                }
            }
        }

        public void Barajar() {
            for (int i = 0; i < cantidad; i++) {
                int numerorandom = (int)(Math.random()*cantidad);
                Carta temp = array[numerorandom];
                array[numerorandom] = array[i];
                array[i] = temp;
            }
        }

        public Carta arriba() {
            Carta carta = array[ceros];
            ceros++;
            return carta;
        }

    @Override
    public String toString() {
        for (int i = 0; i < cantidad; i++) {
            switch (array[i].getNumero()) {
                case 1:
                    if (array[i].getPalo()== Carta.Palo.PICAS) {
                        System.out.println("A♠");
                    } else if (array[i].getPalo()== Carta.Palo.CORAZONES) {
                        System.out.println("A♥");
                    } else if (array[i].getPalo()== Carta.Palo.DIAMANTES) {
                        System.out.println("A♦");
                    } else if (array[i].getPalo()== Carta.Palo.TREBOLES) {
                        System.out.println("A♣");
                    }
                    break;
                case 11:
                    if (array[i].getPalo()== Carta.Palo.PICAS) {
                        System.out.println("J♠");
                    } else if (array[i].getPalo()== Carta.Palo.CORAZONES) {
                        System.out.println("J♥");
                    } else if (array[i].getPalo()== Carta.Palo.DIAMANTES) {
                        System.out.println("J♦");
                    } else if (array[i].getPalo()== Carta.Palo.TREBOLES) {
                        System.out.println("J♣");
                    }
                    break;
                case 12:
                    if (array[i].getPalo()== Carta.Palo.PICAS) {
                        System.out.println("Q♠");
                    } else if (array[i].getPalo()== Carta.Palo.CORAZONES) {
                        System.out.println("Q♥");
                    } else if (array[i].getPalo()== Carta.Palo.DIAMANTES) {
                        System.out.println("Q♦");
                    } else if (array[i].getPalo()== Carta.Palo.TREBOLES) {
                        System.out.println("Q♣");
                    }
                    break;
                case 13:
                    if (array[i].getPalo()== Carta.Palo.PICAS) {
                        System.out.println("K♠");
                    } else if (array[i].getPalo()== Carta.Palo.CORAZONES) {
                        System.out.println("K♥");
                    } else if (array[i].getPalo()== Carta.Palo.DIAMANTES) {
                        System.out.println("K♦");
                    } else if (array[i].getPalo()== Carta.Palo.TREBOLES) {
                        System.out.println("K♣");
                    }
                    break;
                default:
                    if (array[i].getPalo()== Carta.Palo.PICAS) {
                        System.out.println(array[i].getNumero()+"♠");
                    } else if (array[i].getPalo()== Carta.Palo.CORAZONES) {
                        System.out.println(array[i].getNumero()+"♥");
                    } else if (array[i].getPalo()== Carta.Palo.DIAMANTES) {
                        System.out.println(array[i].getNumero()+"♦");
                    } else if (array[i].getPalo()== Carta.Palo.TREBOLES) {
                        System.out.println(array[i].getNumero()+"♣");
                    }
            }
        }
        return "";
    }
}