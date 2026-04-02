public class ArbolB {

    Nodo raiz;
    int t;

    ArbolB(int t) {
        this.t = t;
        this.raiz = new Nodo(t, true);
    }

    Nodo buscar(Nodo nodo, int clave) {
        int i = 0;
        while (i < nodo.numClaves && clave > nodo.claves[i]) {
            i++;
        }
        if (i < nodo.numClaves && clave == nodo.claves[i]) {
            return nodo;
        }
        if (nodo.esHoja) {
            return null;
        }
        return buscar(nodo.hijos[i], clave);
    }

    void insertar(int clave) {
        Nodo r = raiz;
        if (r.numClaves == 2 * t - 1) {
            Nodo nuevaRaiz = new Nodo(t, false);
            nuevaRaiz.hijos[0] = r;
            raiz = nuevaRaiz;
            dividirHijo(nuevaRaiz, 0);
            insertarNoLleno(nuevaRaiz, clave);
        } else {
            insertarNoLleno(r, clave);
        }
    }

    void insertarNoLleno(Nodo nodo, int clave) {
        int i = nodo.numClaves - 1;
        if (nodo.esHoja) {
            while (i >= 0 && clave < nodo.claves[i]) {
                nodo.claves[i + 1] = nodo.claves[i];
                i--;
            }
            nodo.claves[i + 1] = clave;
            nodo.numClaves++;
        } else {
            while (i >= 0 && clave < nodo.claves[i]) {
                i--;
            }
            i++;
            if (nodo.hijos[i].numClaves == 2 * t - 1) {
                dividirHijo(nodo, i);
                if (clave > nodo.claves[i]) {
                    i++;
                }
            }
            insertarNoLleno(nodo.hijos[i], clave);
        }
    }

    void dividirHijo(Nodo padre, int i) {
        Nodo hijoLleno = padre.hijos[i];
        Nodo hijoNuevo = new Nodo(t, hijoLleno.esHoja);
        hijoNuevo.numClaves = t - 1;

        for (int j = 0; j < t - 1; j++) {
            hijoNuevo.claves[j] = hijoLleno.claves[j + t];
        }
        if (!hijoLleno.esHoja) {
            for (int j = 0; j < t; j++) {
                hijoNuevo.hijos[j] = hijoLleno.hijos[j + t];
            }
        }
        hijoLleno.numClaves = t - 1;

        for (int j = padre.numClaves; j >= i + 1; j--) {
            padre.hijos[j + 1] = padre.hijos[j];
        }
        padre.hijos[i + 1] = hijoNuevo;

        for (int j = padre.numClaves - 1; j >= i; j--) {
            padre.claves[j + 1] = padre.claves[j];
        }
        padre.claves[i] = hijoLleno.claves[t - 1];
        padre.numClaves++;
    }

    void eliminar(int clave) {
        if (raiz.numClaves == 0) {
            System.out.println("El árbol está vacío.");
            return;
        }
        eliminarDeNodo(raiz, clave);
        if (raiz.numClaves == 0 && !raiz.esHoja) {
            raiz = raiz.hijos[0];
        }
    }

    void eliminarDeNodo(Nodo nodo, int clave) {
        int i = encontrarIndice(nodo, clave);
        if (i < nodo.numClaves && nodo.claves[i] == clave) {
            if (nodo.esHoja) {
                eliminarDeHoja(nodo, i);
            } else {
                eliminarDeInterior(nodo, i);
            }
        } else {
            if (nodo.esHoja) {
                System.out.println("La clave " + clave + " no existe en el árbol.");
                return;
            }
            boolean estaEnUltimo = (i == nodo.numClaves);
            if (nodo.hijos[i].numClaves < t) {
                rellenar(nodo, i);
            }
            if (estaEnUltimo && i > nodo.numClaves) {
                eliminarDeNodo(nodo.hijos[i - 1], clave);
            } else {
                eliminarDeNodo(nodo.hijos[i], clave);
            }
        }
    }

    void eliminarDeHoja(Nodo nodo, int i) {
        for (int j = i + 1; j < nodo.numClaves; j++) {
            nodo.claves[j - 1] = nodo.claves[j];
        }
        nodo.numClaves--;
    }

    void eliminarDeInterior(Nodo nodo, int i) {
        int clave = nodo.claves[i];
        if (nodo.hijos[i].numClaves >= t) {
            int predecesor = obtenerPredecesor(nodo, i);
            nodo.claves[i] = predecesor;
            eliminarDeNodo(nodo.hijos[i], predecesor);
        } else if (nodo.hijos[i + 1].numClaves >= t) {
            int sucesor = obtenerSucesor(nodo, i);
            nodo.claves[i] = sucesor;
            eliminarDeNodo(nodo.hijos[i + 1], sucesor);
        } else {
            fusionar(nodo, i);
            eliminarDeNodo(nodo.hijos[i], clave);
        }
    }

    int obtenerPredecesor(Nodo nodo, int i) {
        Nodo actual = nodo.hijos[i];
        while (!actual.esHoja) {
            actual = actual.hijos[actual.numClaves];
        }
        return actual.claves[actual.numClaves - 1];
    }

    int obtenerSucesor(Nodo nodo, int i) {
        Nodo actual = nodo.hijos[i + 1];
        while (!actual.esHoja) {
            actual = actual.hijos[0];
        }
        return actual.claves[0];
    }

    void rellenar(Nodo nodo, int i) {
        if (i != 0 && nodo.hijos[i - 1].numClaves >= t) {
            prestarDelIzquierdo(nodo, i);
        } else if (i != nodo.numClaves && nodo.hijos[i + 1].numClaves >= t) {
            prestarDelDerecho(nodo, i);
        } else {
            if (i != nodo.numClaves) {
                fusionar(nodo, i);
            } else {
                fusionar(nodo, i - 1);
            }
        }
    }

    void prestarDelIzquierdo(Nodo padre, int i) {
        Nodo hijo = padre.hijos[i];
        Nodo hermano = padre.hijos[i - 1];

        for (int j = hijo.numClaves - 1; j >= 0; j--) {
            hijo.claves[j + 1] = hijo.claves[j];
        }
        if (!hijo.esHoja) {
            for (int j = hijo.numClaves; j >= 0; j--) {
                hijo.hijos[j + 1] = hijo.hijos[j];
            }
        }
        hijo.claves[0] = padre.claves[i - 1];
        if (!hijo.esHoja) {
            hijo.hijos[0] = hermano.hijos[hermano.numClaves];
        }
        padre.claves[i - 1] = hermano.claves[hermano.numClaves - 1];
        hijo.numClaves++;
        hermano.numClaves--;
    }

    void prestarDelDerecho(Nodo padre, int i) {
        Nodo hijo = padre.hijos[i];
        Nodo hermano = padre.hijos[i + 1];

        hijo.claves[hijo.numClaves] = padre.claves[i];
        if (!hijo.esHoja) {
            hijo.hijos[hijo.numClaves + 1] = hermano.hijos[0];
        }
        padre.claves[i] = hermano.claves[0];

        for (int j = 1; j < hermano.numClaves; j++) {
            hermano.claves[j - 1] = hermano.claves[j];
        }
        if (!hermano.esHoja) {
            for (int j = 1; j <= hermano.numClaves; j++) {
                hermano.hijos[j - 1] = hermano.hijos[j];
            }
        }
        hijo.numClaves++;
        hermano.numClaves--;
    }

    void fusionar(Nodo padre, int i) {
        Nodo izquierdo = padre.hijos[i];
        Nodo derecho = padre.hijos[i + 1];

        izquierdo.claves[t - 1] = padre.claves[i];
        for (int j = 0; j < derecho.numClaves; j++) {
            izquierdo.claves[j + t] = derecho.claves[j];
        }
        if (!izquierdo.esHoja) {
            for (int j = 0; j <= derecho.numClaves; j++) {
                izquierdo.hijos[j + t] = derecho.hijos[j];
            }
        }
        for (int j = i + 1; j < padre.numClaves; j++) {
            padre.claves[j - 1] = padre.claves[j];
        }
        for (int j = i + 2; j <= padre.numClaves; j++) {
            padre.hijos[j - 1] = padre.hijos[j];
        }
        izquierdo.numClaves += derecho.numClaves + 1;
        padre.numClaves--;
    }

    int encontrarIndice(Nodo nodo, int clave) {
        int i = 0;
        while (i < nodo.numClaves && nodo.claves[i] < clave) {
            i++;
        }
        return i;
    }

    void mostrar() {
        if (raiz == null || raiz.numClaves == 0) {
            System.out.println("  (El árbol está vacío)");
            return;
        }
        mostrarNodo(raiz, 0);
    }

    void mostrarNodo(Nodo nodo, int nivel) {
        String espacio = "  ".repeat(nivel);
        System.out.print(espacio + "Nivel " + nivel + ": [");
        for (int i = 0; i < nodo.numClaves; i++) {
            System.out.print(nodo.claves[i]);
            if (i < nodo.numClaves - 1) System.out.print(", ");
        }
        System.out.println("]");
        if (!nodo.esHoja) {
            for (int i = 0; i <= nodo.numClaves; i++) {
                mostrarNodo(nodo.hijos[i], nivel + 1);
            }
        }
    }
}