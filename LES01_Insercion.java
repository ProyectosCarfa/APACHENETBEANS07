package semana07;

import java.util.Arrays;
import java.util.LinkedList;

public class LES01_Insercion {

    public static void main(String[] args) {

        // 1. Crear una lista enlazada de tipo Integer llamada vistas
        LinkedList<Integer> vistas = new LinkedList<>();

        // 2. Insertar 3 elementos a la lista
        vistas.add(10);
        vistas.add(20);
        vistas.add(30);

        vistas.forEach(System.out::println);
        System.out.println("________________________________________________________");

        // 3.Crear una lista enlazada de tipo Float llamada precios inicializada con 3 valores
        LinkedList<Float> precios = new LinkedList<>(Arrays.asList(40f, 50f, 60f));
        precios.forEach(System.out::println);
        System.out.println("________________________________________________________");

        // 4. Crear una lista enlazada de tipo Laptop llamada ofertas con 2 valores inicializados
        LinkedList<Laptop> ofertas = new LinkedList<>(
                Arrays.asList(
                        new Laptop("LENOVO", "LINUX", 256))
        );

        ofertas.forEach(System.out::println);

    }
}