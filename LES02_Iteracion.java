
package semana07;



import java.util.Arrays;
import java.util.LinkedList;

public class LES02_Iteracion {

    public static void main(String[] args) {

        LinkedList<String> aulas = new LinkedList<>(Arrays.asList("B203", "A801", "A805"));

        // 1. Iterar la lista

        aulas.forEach(System.out::println);

    }
}
