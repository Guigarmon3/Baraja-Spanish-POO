package BlackJack;

public class Usuario {
    public String name;
    public Carta[] array = new Carta[21];
    public int cantidad = 0;
    public int total = 0;

    public Usuario(String nombre){
        this.name = nombre;
    }

    public int getTotal() {
        return total;
    }

    public boolean anyadir(Carta carta) {
        array[cantidad] = carta;
        cantidad++;
        if (carta.getNumero() > 10) {
            total+=10;
        } else {
            total += carta.getNumero();
        }
        return true;
    }

    @Override
    public String toString() {
        return name;
    }
}
