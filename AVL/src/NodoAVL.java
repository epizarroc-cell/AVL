public class NodoAVL {

    //Atributos.
    private int llave;
    private NodoAVL hijoIzquierdo;
    private NodoAVL hijoDerecho;
    private int altura;

    //Métodos.
    //Constructor.
    public NodoAVL(int llave) {
        this.llave = llave;
        this.hijoIzquierdo = null;
        this.hijoDerecho = null;
        altura = 1; //Cualquier nodo es una hoja al momento de su inserción.
        // La altura de toda hoja es por defecto 1.
    }

    //Getters.
    public int getLlave() {
        return llave;
    }

    public NodoAVL getHijoIzquierdo() {
        return hijoIzquierdo;
    }

    public NodoAVL getHijoDerecho() {
        return hijoDerecho;
    }

    public int getAltura() {
        return altura;
    }

    //Setters.
    public void setHijoIzquierdo(NodoAVL hijoIzquierdo) {
        this.hijoIzquierdo = hijoIzquierdo;
    }

    public void setHijoDerecho(NodoAVL hijoDerecho) {
        this.hijoDerecho = hijoDerecho;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public int evaluarAltura(NodoAVL nodoEvaluar) {
        if (nodoEvaluar == null) {
            return 0;
        }
        return nodoEvaluar.getAltura();
    }

    public int evaluarBalance(NodoAVL nodoEvaluar) {
        if (nodoEvaluar == null) {
            return 0;
        }
        return evaluarAltura(nodoEvaluar.getHijoIzquierdo()) -
                evaluarAltura(nodoEvaluar.getHijoDerecho());
    }

    public int balancear() {
        return evaluarBalance(this);
    }

    public NodoAVL rotarIzquierda(NodoAVL nodoRotar) {
        NodoAVL nuevaRaiz = nodoRotar.getHijoDerecho();
        NodoAVL temp = nuevaRaiz.getHijoIzquierdo();

        // Realizar rotación
        nuevaRaiz.setHijoIzquierdo(nodoRotar);
        nodoRotar.setHijoDerecho(temp);

        // Actualizar alturas
        nodoRotar.actualizarAltura();
        nuevaRaiz.actualizarAltura();

        return nuevaRaiz;
    }

    public NodoAVL rotarDerecha(NodoAVL nodoRotar) {
        NodoAVL nuevaRaiz = nodoRotar.getHijoIzquierdo();
        NodoAVL temp = nuevaRaiz.getHijoDerecho();

        // Realizar rotación
        nuevaRaiz.setHijoDerecho(nodoRotar);
        nodoRotar.setHijoIzquierdo(temp);

        // Actualizar alturas
        nodoRotar.actualizarAltura();
        nuevaRaiz.actualizarAltura();

        return nuevaRaiz;
    }

    public NodoAVL rotarIzquierdaDerecha(NodoAVL nodoRotar) {
        // Rotación izquierda del hijo izquierdo
        nodoRotar.setHijoIzquierdo(rotarIzquierda(nodoRotar.getHijoIzquierdo()));
        // Rotación derecha del nodo actual
        return rotarDerecha(nodoRotar);
    }

    public NodoAVL rotarDerechaIzquierda(NodoAVL nodoRotar) {
        // Rotación derecha del hijo derecho
        nodoRotar.setHijoDerecho(rotarDerecha(nodoRotar.getHijoDerecho()));
        // Rotación izquierda del nodo actual
        return rotarIzquierda(nodoRotar);
    }

    public void actualizarAltura() {
        this.altura = Math.max(evaluarAltura(hijoIzquierdo), evaluarAltura(hijoDerecho)) + 1;
    }
}