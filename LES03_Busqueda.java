
package semana07;

import java.util.LinkedList;

public class LES03_Busqueda {

    public static Laptop busca(LinkedList<Laptop> articulos, String encontrado) {
        for (Laptop item : articulos) {
            if (item.getMarca().equalsIgnoreCase(encontrado)) {
                return item;
            }
        }
        return null;
    }

    public static void main(String[] args) {

        // 1. Crear una lista enlazada llamada articulos de tipo Laptop
        LinkedList<Laptop> articulos = new LinkedList<>();
        // 2. Insertar 3 objetos
        articulos.add(new Laptop("LENOVO", "2012", 8));
        articulos.add(new Laptop("ACER", "2023", 36));
        articulos.add(new Laptop("LINUX", "2022", 16));
        articulos.forEach(System.out::println);
        System.out.println("-------------------------------------------------");
        // 3. Buscar la Laptop llamada 'LENOVO' y mostrar todos sus atributos
        Laptop info = busca(articulos, "LENOVO");
        if (info != null) {
            System.out.println("Encontrado");
            System.out.println(info);
        } else {
            System.out.println("No encontrado");
        }
        System.out.println("-------------------------------------------------");
        // 4. Buscar la laptop llamada 'ACER' y mostrar todos sus atributos
        info = busca(articulos, "ACER");
        if (info != null) {
            System.out.println("Marca Encontrada");
            System.out.println(info);
        } else {
            System.out.println("No encontrado");
        }
        System.out.println("-------------------------------------------------");

        // 5. Buscar una lapto que no exista en la lista de artículos
        Laptop noEncontrado = busca(articulos, "No encontrado");
        if (noEncontrado == null) {
            System.out.println("No encontrado");
        } else {
            System.out.println("No encontrado");
            System.out.println(noEncontrado);

        }


    }
}
