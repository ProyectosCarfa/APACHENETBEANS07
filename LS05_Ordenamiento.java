package Clases;

import java.util.Arrays;
import java.util.LinkedList;

public class LS05_Ordenamiento {

    public static void main(String[] args) {

        Laptop l1 = new Laptop("LENOVO", "AZ522", 8);
        Laptop l2 = new Laptop("ACER", "X9000", 16);
        Laptop l3 = new Laptop("HP", "TV200", 16);

        LinkedList<Laptop> lista = new LinkedList<>(Arrays.asList(l1, l2, l3));

        // 1. Ordenar la lista por nombre

        // 2. Ordenar la lista por modelo

        // 3. Ordenar la lista por ram

    }
}
