import java.io.*;
import java.util.*;


//Profiling de insertar y buscar en el BST con un diccionario grande
public class Profiling {

    public static void main(String[] args) throws IOException {

        BinaryTree<Asociacion<String, String>> arbol = new BinaryTree<>();
        List<String> claves = new ArrayList<>();

        //Leer diccionario
        BufferedReader lector = new BufferedReader(new FileReader("diccionario.txt"));
        String linea;

        while ((linea = lector.readLine()) != null) {
            linea = linea.trim();
            if (linea.isEmpty()) continue;
            linea = linea.replace("(", "").replace(")", "");
            String[] partes = linea.split(",");
            String frances = partes[0].trim().toLowerCase();
            String espanol = partes[1].trim().toLowerCase();
            claves.add(frances);
            arbol.insertar(new Asociacion<>(frances, espanol));
        }
        lector.close();

        System.out.println("Palabras cargadas: " + claves.size());

        //Profiling de insertar
        BinaryTree<Asociacion<String, String>> arbolPrueba = new BinaryTree<>();
        long inicio = System.nanoTime();

        for (String clave : claves) {
            arbolPrueba.insertar(new Asociacion<>(clave, ""));
        }

        long fin = System.nanoTime();
        System.out.println("Tiempo total insertar " + claves.size() + " elementos: "
                + (fin - inicio) / 1_000_000.0 + " ms");
        System.out.println("Tiempo promedio por inserción: "
                + (fin - inicio) / (double) claves.size() + " ns");

        //Profiling de buscar
        inicio = System.nanoTime();

        for (String clave : claves) {
            arbol.buscar(new Asociacion<>(clave, null));
        }

        fin = System.nanoTime();
        System.out.println("\nTiempo total buscar " + claves.size() + " elementos: "
                + (fin - inicio) / 1_000_000.0 + " ms");
        System.out.println("Tiempo promedio por búsqueda: "
                + (fin - inicio) / (double) claves.size() + " ns");
    }
}
