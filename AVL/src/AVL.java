public class AVL {

    //Atributos.
    private NodoAVL raiz;

    //Métodos.
    //Constructor.
    public AVL() {
        raiz = null;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    public NodoAVL buscar(int llaveBuscar) {
        if (estaVacio()) {
            System.out.println("El árbol está vacío.\n");
            return null;
        }
        NodoAVL nodoTemp = raiz;
        while (nodoTemp.getLlave() != llaveBuscar) {
            if (llaveBuscar < nodoTemp.getLlave()) {
                nodoTemp = nodoTemp.getHijoIzquierdo();
            } else {
                nodoTemp = nodoTemp.getHijoDerecho();
            }
            if (nodoTemp == null) {
                System.out.println("El nodo buscado no está en el árbol.\n");
                return null;
            }
        }
        return nodoTemp;
    }

    public void insertar(int llaveInsertar) {
        raiz = insertarRecursivo(raiz, llaveInsertar);
    }

    private NodoAVL insertarRecursivo(NodoAVL nodo, int llave) {
        // 1. Inserción normal de BST
        if (nodo == null) {
            return new NodoAVL(llave);
        }

        if (llave < nodo.getLlave()) {
            nodo.setHijoIzquierdo(insertarRecursivo(nodo.getHijoIzquierdo(), llave));
        } else if (llave > nodo.getLlave()) {
            nodo.setHijoDerecho(insertarRecursivo(nodo.getHijoDerecho(), llave));
        } else {
            // Llaves duplicadas no permitidas
            return nodo;
        }

        // 2. Actualizar altura del nodo actual
        nodo.actualizarAltura();

        // 3. Obtener factor de balance
        int balance = nodo.balancear();

        // 4. Realizar rotaciones si es necesario
        // Caso izquierda-izquierda
        if (balance > 1 && llave < nodo.getHijoIzquierdo().getLlave()) {
            return nodo.rotarDerecha(nodo);
        }

        // Caso derecha-derecha
        if (balance < -1 && llave > nodo.getHijoDerecho().getLlave()) {
            return nodo.rotarIzquierda(nodo);
        }

        // Caso izquierda-derecha
        if (balance > 1 && llave > nodo.getHijoIzquierdo().getLlave()) {
            return nodo.rotarIzquierdaDerecha(nodo);
        }

        // Caso derecha-izquierda
        if (balance < -1 && llave < nodo.getHijoDerecho().getLlave()) {
            return nodo.rotarDerechaIzquierda(nodo);
        }

        return nodo;
    }

    public void enOrden(NodoAVL raizTemp) {
        if (raizTemp != null) {
            enOrden(raizTemp.getHijoIzquierdo());
            System.out.print(raizTemp.getLlave() + " ");
            enOrden(raizTemp.getHijoDerecho());
        }
    }

    public void preOrden(NodoAVL raizTemp) {
        if (raizTemp != null) {
            System.out.print(raizTemp.getLlave() + " ");
            preOrden(raizTemp.getHijoIzquierdo());
            preOrden(raizTemp.getHijoDerecho());
        }
    }

    public void postOrden(NodoAVL raizTemp) {
        if (raizTemp != null) {
            postOrden(raizTemp.getHijoIzquierdo());
            postOrden(raizTemp.getHijoDerecho());
            System.out.print(raizTemp.getLlave() + " ");
        }
    }

    private NodoAVL getSucesor(NodoAVL nodoBorrar) {
        NodoAVL padreSucesor = nodoBorrar;
        NodoAVL sucesor = nodoBorrar;
        NodoAVL nodoActual = nodoBorrar.getHijoDerecho();
        while (nodoActual != null) {
            padreSucesor = sucesor;
            sucesor = nodoActual;
            nodoActual = nodoActual.getHijoIzquierdo();
        }
        if (sucesor != nodoBorrar.getHijoDerecho()) {
            padreSucesor.setHijoIzquierdo(sucesor.getHijoDerecho());
            sucesor.setHijoDerecho(nodoBorrar.getHijoDerecho());
        }
        return sucesor;
    }

    public void eliminar(int llaveEliminar) {
        raiz = eliminarRecursivo(raiz, llaveEliminar);
    }

    private NodoAVL eliminarRecursivo(NodoAVL nodo, int llave) {
        // 1. Eliminación normal de BST
        if (nodo == null) {
            return null;
        }

        if (llave < nodo.getLlave()) {
            nodo.setHijoIzquierdo(eliminarRecursivo(nodo.getHijoIzquierdo(), llave));
        } else if (llave > nodo.getLlave()) {
            nodo.setHijoDerecho(eliminarRecursivo(nodo.getHijoDerecho(), llave));
        } else {
            // Nodo con la llave a eliminar encontrado

            // Nodo con un solo hijo o sin hijos
            if (nodo.getHijoIzquierdo() == null || nodo.getHijoDerecho() == null) {
                NodoAVL temp = null;
                if (temp == nodo.getHijoIzquierdo()) {
                    temp = nodo.getHijoDerecho();
                } else {
                    temp = nodo.getHijoIzquierdo();
                }

                // Caso sin hijos
                if (temp == null) {
                    nodo = null;
                } else {
                    // Caso con un hijo
                    nodo = temp;
                }
            } else {
                // Nodo con dos hijos: obtener sucesor inorden
                NodoAVL temp = getSucesor(nodo);
                nodo = new NodoAVL(temp.getLlave());
                nodo.setHijoDerecho(eliminarRecursivo(nodo.getHijoDerecho(), temp.getLlave()));
                nodo.setHijoIzquierdo(nodo.getHijoIzquierdo());
            }
        }

        // Si el árbol tenía solo un nodo
        if (nodo == null) {
            return null;
        }

        // 2. Actualizar altura
        nodo.actualizarAltura();

        // 3. Obtener factor de balance
        int balance = nodo.balancear();

        // 4. Realizar rotaciones si es necesario
        // Caso izquierda-izquierda
        if (balance > 1 && nodo.getHijoIzquierdo().balancear() >= 0) {
            return nodo.rotarDerecha(nodo);
        }

        // Caso izquierda-derecha
        if (balance > 1 && nodo.getHijoIzquierdo().balancear() < 0) {
            return nodo.rotarIzquierdaDerecha(nodo);
        }

        // Caso derecha-derecha
        if (balance < -1 && nodo.getHijoDerecho().balancear() <= 0) {
            return nodo.rotarIzquierda(nodo);
        }

        // Caso derecha-izquierda
        if (balance < -1 && nodo.getHijoDerecho().balancear() > 0) {
            return nodo.rotarDerechaIzquierda(nodo);
        }

        return nodo;
    }

    // Método para obtener la raíz
    public NodoAVL getRaiz() {
        return raiz;
    }

    // Método main con menú interactivo
    public static void main(String[] args) {
        AVL arbol = new AVL();
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n MENÚ ÁRBOL AVL");
            System.out.println("1. Insertar nodo");
            System.out.println("2. Eliminar nodo");
            System.out.println("3. Buscar nodo");
            System.out.println("4. Mostrar en orden");
            System.out.println("5. Mostrar pre orden");
            System.out.println("6. Mostrar post orden");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la llave a insertar: ");
                    int llaveInsertar = scanner.nextInt();
                    arbol.insertar(llaveInsertar);
                    System.out.println("Nodo insertado correctamente.");
                    break;

                case 2:
                    System.out.print("Ingrese la llave a eliminar: ");
                    int llaveEliminar = scanner.nextInt();
                    arbol.eliminar(llaveEliminar);
                    System.out.println("Nodo eliminado correctamente.");
                    break;

                case 3:
                    System.out.print("Ingrese la llave a buscar: ");
                    int llaveBuscar = scanner.nextInt();
                    NodoAVL nodoEncontrado = arbol.buscar(llaveBuscar);
                    if (nodoEncontrado != null) {
                        System.out.println("Nodo encontrado: " + nodoEncontrado.getLlave());
                    }
                    break;

                case 4:
                    System.out.print("Recorrido en orden: ");
                    arbol.enOrden(arbol.getRaiz());
                    System.out.println();
                    break;

                case 5:
                    System.out.print("Recorrido pre orden: ");
                    arbol.preOrden(arbol.getRaiz());
                    System.out.println();
                    break;

                case 6:
                    System.out.print("Recorrido post orden: ");
                    arbol.postOrden(arbol.getRaiz());
                    System.out.println();
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}