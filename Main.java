import java.io.*;

/*
Programa principal del diccionario Francés-Español con BST.
*/
public class Main {

    public static void main(String[] args) throws IOException {

        BinaryTree<Asociacion<String, String>> diccionario = new BinaryTree<>();

    /*Lee diccionario.txt
    Formato de cada línea: (francés, español)
    */
        BufferedReader lectorDic = new BufferedReader(new FileReader("diccionario.txt"));
        String linea;

        while ((linea = lectorDic.readLine()) != null) {
            linea = linea.trim();
            if (linea.isEmpty()) continue;

            //Quita paréntesis y separa por coma
            linea = linea.replace("(", "").replace(")", "");
            String[] partes = linea.split(",");

            String frances  = partes[0].trim().toLowerCase();
            String espanol  = partes[1].trim().toLowerCase();

            diccionario.insertar(new Asociacion<>(frances, espanol));
        }
        lectorDic.close();

        //Imprime recorrido inorder
        System.out.println("-Diccionario en orden alfabético (francés)-");
        diccionario.inOrder();

        //Lee texto.txt y traduce
        System.out.println("\n-Traducción del texto-");
        BufferedReader lectorTxt = new BufferedReader(new FileReader("texto.txt"));
        StringBuilder resultado = new StringBuilder();

        while ((linea = lectorTxt.readLine()) != null) {
            String[] palabras = linea.split(" ");

            for (String palabra : palabras) {
                // Guardar puntuación al final 
                String puntuacion = "";
                String limpia = palabra.toLowerCase();

                if (!limpia.isEmpty() && !Character.isLetter(limpia.charAt(limpia.length() - 1))) {
                    puntuacion = String.valueOf(limpia.charAt(limpia.length() - 1));
                    limpia = limpia.substring(0, limpia.length() - 1);
                }

                // Buscar en el BST
                Asociacion<String, String> busqueda = new Asociacion<>(limpia, null);
                Asociacion<String, String> encontrado = diccionario.buscar(busqueda);

                if (encontrado != null) {
                    resultado.append(encontrado.getValor()).append(puntuacion);
                } else {
                    resultado.append("*").append(palabra).append("*");
                }
                resultado.append(" ");
            }
            resultado.append("\n");
        }
        lectorTxt.close();

        System.out.println(resultado.juntar().trim());
    }
}
