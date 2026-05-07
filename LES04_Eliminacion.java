package semana07;


import java.util.Arrays;
import java.util.LinkedList;

public class LES04_Eliminacion {

    public static int busca(LinkedList<Integer> lista, int nro) {
        for (Integer item : lista) {
            if (item == nro) {
                return item;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        LinkedList<Integer> lista = new LinkedList<>(
                Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80, 90, 100)

        );

        // 1. Eliminar el elemento 50
        // iterar
        lista.remove(4);
        lista.forEach(System.out::println);
        System.out.println("---------------------------------------------------");
        // 2. Eliminar el elemento 70
        // iterar
        lista.remove(5);
        lista.forEach(System.out::println);
        System.out.println("---------------------------------------------------");

        // 3. Eliminar el elemento 500
        // iterar
        int info = busca(lista, 500);
        if (info != -1) {
            System.out.println("Numero encontrado");
            System.out.println(info);
        } else {
            System.out.println("No encontrado");
        }


    }
}
