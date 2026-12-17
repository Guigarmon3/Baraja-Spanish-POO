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
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < cantidad; i++) {
            if (i > 0) {
                texto.append(' ');
            }
            texto.append(array[i]);
        }
        return texto.toString();
    }
}
