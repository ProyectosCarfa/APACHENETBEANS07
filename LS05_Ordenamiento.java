package semana07;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedList;

public class LS05_Ordenamiento {

    public static void main(String[] args) {


        Laptop l1 = new Laptop("LENOVO", "XZ522", 8);
        Laptop l2 = new Laptop("ACER", "T9000", 32);
        Laptop l3 = new Laptop("HP", "AV200", 3);


        LinkedList<Laptop> lista = new LinkedList<>(Arrays.asList(l1, l2, l3));

        // 1. Ordenar la lista por nombre
        Comparator<Laptop> criterio = Comparator.comparing(Laptop::getMarca);
        lista.sort(criterio);

        lista.forEach(System.out::println);

        System.out.println("--------------------------------------------------------------------");
        // 2. Ordenar la lista por modelo
        Comparator<Laptop> criterios = Comparator.comparing(Laptop::getModelo);
        lista.sort(criterios);
        lista.forEach(System.out::println);
        System.out.println("--------------------------------------------------------------------");

        // 3. Ordenar la lista por ram
        Comparator<Laptop> c1 = Comparator.comparing(Laptop::getRam);
        lista.sort(c1);
        lista.forEach(System.out::println);

    }
}
