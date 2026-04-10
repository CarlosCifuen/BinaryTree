public class BinaryTree<E extends Comparable<E>> {

    //Nodo
    private class Nodo {
        E dato;
        Nodo izq, der;

        Nodo(E dato) {
            this.dato = dato;
            this.izq = null;
            this.der = null;
        }
    }

    private Nodo raiz;

    public BinaryTree() {
        raiz = null;
    }

    //Inserta nuevo dato en el árbol. No permite duplicados.
    public void insertar(E dato) {
        raiz = insertarRec(raiz, dato);
    }

    private Nodo insertarRec(Nodo nodo, E dato) {
        if (nodo == null) return new Nodo(dato);

        int cmp = dato.compareTo(nodo.dato);
        if (cmp < 0)
            nodo.izq = insertarRec(nodo.izq, dato);
        else if (cmp > 0)
            nodo.der = insertarRec(nodo.der, dato);
        return nodo;
    }

    //Busca un dato en el árbol. Retorna el dato encontrado o null si no existe.
    public E buscar(E dato) {
        return buscarRec(raiz, dato);
    }

    private E buscarRec(Nodo nodo, E dato) {
        if (nodo == null) return null;

        int cmp = dato.compareTo(nodo.dato);
        if (cmp == 0) return nodo.dato;
        if (cmp < 0)  return buscarRec(nodo.izq, dato);
        else          return buscarRec(nodo.der, dato);
    }

    //Imprime el árbol en inorder
    public void inOrder() {
        inOrderRec(raiz);
        System.out.println();
    }

    private void inOrderRec(Nodo nodo) {
        if (nodo == null) return;
        inOrderRec(nodo.izq);
        System.out.print(nodo.dato + " ");
        inOrderRec(nodo.der);
    }
}
