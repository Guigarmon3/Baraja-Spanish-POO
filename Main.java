package BlackJack;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Baraja baraja = new Baraja();
        baraja.Barajar();
        Scanner sc = new Scanner(System.in);
        int numeromax = 21;
        int bot = 0;
        Carta carta;
        Carta carta1;

        System.out.println("¿Cuantos usuarios hay?");
        int usuariosamm = sc.nextInt();
        Usuario[] usuarios = new Usuario[usuariosamm];

        for (int i = 0; i < usuarios.length; i++) {
            System.out.println("Introduce el nombre de el usuario nuumero " + i);
            usuarios[i] = new Usuario(sc.next());
        }

        Usuario marcos = new Usuario("Marcos");
        Carta[] array = new Carta[21];
        // CODIGO


        System.out.println("""
 ===============================================
 🪙 Bienvenido a el casino del IES La Vereda 🪙
                                               
         Autor: Guillermo García Montes         
                   Curso: 1-DAM                           
                                             
 ===============================================
                    """);
        System.out.println("Aqui tienes tus dos cartas iniciales");


        for (Usuario usuario:usuarios) {
            boolean res = inicio(usuario, baraja, usuarios);
        }
        fin2(usuarios, baraja);
    }

    public static boolean inicio(Usuario usuario, Baraja baraja, Usuario[] usuarios) {
        Scanner sc = new Scanner(System.in);
        Carta carta = baraja.arriba();
        usuario.anyadir(carta);
        System.out.println(carta);
        Carta carta1 = baraja.arriba();
        usuario.anyadir(carta1);
        System.out.println(carta1);

        if (carta.getNumero() == 1 || carta1.getNumero() == 1) {
            if (carta.getNumero()==1&&carta1.getNumero()==1) {
                System.out.println("Has ganado");
                return true;
            }
            else {

                if (usuario.total+10 == 21) {
                    System.out.println("Has ganado");
                } else {
                    System.out.println(usuario+" tienes: " + (usuario.total+10));
                    preguntar(usuario);
                    int r = sc.nextInt();
                    if (r == 1) {
                        //plantar
                        usuario.total +=10;
                        fin(usuario,baraja);
                    } else if (r==2) {
                        continuar(usuario,baraja, usuarios);
                    }
                }

            }

        }
        else {
            System.out.println(usuario+" tienes: " + (usuario.total));
            preguntar(usuario);
            int r = sc.nextInt();
            if (r == 1) {
                fin(usuario,baraja);
            } else if (r==2) {
                continuar(usuario,baraja, usuarios);
            }
        }
        return false;
    }

    public static void continuar(Usuario usuario, Baraja baraja, Usuario[] usuarios) {
        Scanner sc = new Scanner(System.in);
        System.out.println(usuario+" tienes: "+ usuario.total);
        //pedir
        Carta carta3 = pedir(baraja);
        usuario.anyadir(carta3);
        System.out.println(carta3);
        if (usuario.total>21) {
            System.out.println("Has perdido");
            System.out.println("Te has pasado por " +(usuario.total-21));
        } else if (usuario.total==21) {
            System.out.println("Has ganado");
        } else {
            System.out.println(usuario+" tienes: "+usuario.total);
            preguntar(usuario);
            int r = sc.nextInt();
            if (r == 1) {
                System.out.println("Te plantas con " + usuario.total);
                fin(usuario, baraja);
            } else if (r==2) {
                continuar(usuario,baraja, usuarios);
            }
        }
    }

    public static Carta pedir(Baraja baraja) {
        Carta carta = baraja.arriba();
        return carta;
    }

    public static void fin2(Usuario[] usuarios, Baraja baraja) {

        System.out.println("FIN2");

        int max = 0;
        for (int i = 0; i < usuarios.length; i++) {
            if (usuarios[i].total<21&&usuarios[i].total>max) {
                max = usuarios[i].total;
            }
        }
        Usuario croupier = new Usuario("Croupier");
        while (croupier.total<max) {
            croupier.anyadir(baraja.arriba());
        }
        if (croupier.total>21) {
            System.out.println("El croupier ha perdido");
            System.out.println("Croupier: " +croupier.total);
        }

        if (croupier.total>21) {
            fin(croupier);
        } else {
            for(int i = 0; i<usuarios.length;i++) {
                System.out.println(usuarios[i].name+":"+usuarios[i].total + " -> " + check(croupier, usuarios[i]) );
            }
        }

    }

    public static void fin(Usuario croupier) {
        System.out.println("El croupier ha perdido");
        System.out.println("Se ha pasado por "+ (croupier.total-21));
    }

    public static String check(Usuario croupier, Usuario usuario) {

        System.out.println("El croupier ha conseguido " + croupier.total);

        if (usuario.total<=21&&usuario.total>=croupier.total) {

            if (usuario.total == croupier.total) {
                return "Empate";
            }
            return "Victoria";
        }
        return "Derrota";
    }
    public static void fin(Usuario usuario, Baraja baraja) {
        System.out.println();
    }

    public static void preguntar(Usuario usuario) {
        System.out.println("""
__________________
Que quieres hacer?
------------------
1. Plantarte (No cojer mas cartas)
2. Pedir (Cojer una carta mas)
                
                """);
    }
}
