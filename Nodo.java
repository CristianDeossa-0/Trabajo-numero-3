import java.util.Scanner;

class NodoEstructura {
    int dato;
    NodoEstructura siguiente;

    public NodoEstructura(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

class NodoDoble {
    int dato;
    NodoDoble siguiente;
    NodoDoble anterior;

    public NodoDoble(int dato) {
        this.dato = dato;
        this.siguiente = null;
        this.anterior = null;
    }
}
// Punto a
class ListaSencilla {
    NodoEstructura cabeza;

    public void agregar(int dato) {
        NodoEstructura nuevo = new NodoEstructura(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoEstructura actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }

    public void mostrar() {
        NodoEstructura actual = cabeza;
        while (actual != null) {
            System.out.print(actual.dato + " -> ");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }
}
// Punto b 
class ListaCircular {
    NodoEstructura cabeza;
    NodoEstructura ultimo;

    public void agregar(int dato) {
        NodoEstructura nuevo = new NodoEstructura(dato);
        if (cabeza == null) {
            cabeza = nuevo;
            ultimo = nuevo;
            ultimo.siguiente = cabeza;
        } else {
            ultimo.siguiente = nuevo;
            ultimo = nuevo;
            ultimo.siguiente = cabeza;
        }
    }

    public void mostrar() {
        if (cabeza == null) {
            System.out.println("Lista vacía");
            return;
        }
        NodoEstructura actual = cabeza;
        do {
            System.out.print(actual.dato + " -> ");
            actual = actual.siguiente;
        } while (actual != cabeza);
        System.out.println("(cabeza)");
    }
}
// Punto c
class ListaDoble {
    NodoDoble cabeza;
    NodoDoble ultimo;

    public void agregar(int dato) {
        NodoDoble nuevo = new NodoDoble(dato);
        if (cabeza == null) {
            cabeza = nuevo;
            ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            nuevo.anterior = ultimo;
            ultimo = nuevo;
        }
    }

    public void generarDesdeOtrasListas(ListaSencilla sencilla, ListaCircular circular) {
        NodoEstructura actualS = sencilla.cabeza;
        while (actualS != null) {
            this.agregar(actualS.dato);
            actualS = actualS.siguiente;
        }

        if (circular.cabeza != null) {
            NodoEstructura actualC = circular.cabeza;
            do {
                this.agregar(actualC.dato);
                actualC = actualC.siguiente;
            } while (actualC != circular.cabeza);
        }
    }

   // Punto d
    public void ordenar() {
        if (cabeza == null) return;
        boolean intercambiado;
        do {
            intercambiado = false;
            NodoDoble actual = cabeza;
            while (actual.siguiente != null) {
                if (actual.dato > actual.siguiente.dato) {
                    int temp = actual.dato;
                    actual.dato = actual.siguiente.dato;
                    actual.siguiente.dato = temp;
                    intercambiado = true;
                }
                actual = actual.siguiente;
            }
        } while (intercambiado);
    }

    public void eliminarDuplicados() {
        if (cabeza == null) return;
        NodoDoble actual = cabeza;
        while (actual != null && actual.siguiente != null) {
            if (actual.dato == actual.siguiente.dato) {
                NodoDoble duplicado = actual.siguiente;
                actual.siguiente = duplicado.siguiente;
                if (duplicado.siguiente != null) {
                    duplicado.siguiente.anterior = actual;
                } else {
                    ultimo = actual;
                }
            } else {
                actual = actual.siguiente;
            }
        }
    }
// Punto e
    public ListaSencilla filtrarPrimos(int limite) {
        ListaSencilla listaPrimos = new ListaSencilla();
        NodoDoble actual = cabeza;
        while (actual != null) {
            if (actual.dato <= limite && esPrimo(actual.dato)) {
                listaPrimos.agregar(actual.dato);
            }
            actual = actual.siguiente;
        }
        return listaPrimos;
    }

    private boolean esPrimo(int numero) {
        if (numero <= 1) return false;
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) return false;
        }
        return true;
    }

    public void mostrar() {
        NodoDoble actual = cabeza;
        System.out.print("null <- ");
        while (actual != null) {
            System.out.print(actual.dato + (actual.siguiente != null ? " <=> " : ""));
            actual = actual.siguiente;
        }
        System.out.println(" -> null");
    }
}


public class Nodo {
    public static void main(String[] args) {
        System.out.println("=== DESARROLLO DE LA ACTIVIDAD===\n");

        // 1.a Lista Sencilla
        ListaSencilla listaSencilla = new ListaSencilla();
        listaSencilla.agregar(11);
        listaSencilla.agregar(4);
        listaSencilla.agregar(15);
        listaSencilla.agregar(7);
        System.out.println("Punto 1.a -> Lista Sencilla Inicial:");
        listaSencilla.mostrar();

        // 1.b Lista Circular
        ListaCircular listaCircular = new ListaCircular();
        listaCircular.agregar(7);
        listaCircular.agregar(2);
        listaCircular.agregar(15);
        listaCircular.agregar(19);
        System.out.println("\nPunto 1.b -> Lista Circular Inicial:");
        listaCircular.mostrar();

        // 1.c Lista Doblemente Enlazada
        ListaDoble listaDoble = new ListaDoble();
        listaDoble.generarDesdeOtrasListas(listaSencilla, listaCircular);
        System.out.println("\nPunto 1.c -> Lista Doblemente Enlazada Generada:");
        listaDoble.mostrar();

        // 2.d Ordenamiento
        listaDoble.ordenar();
        System.out.println("\nPunto 2.d (Parte 1) -> Lista Doble Ordenada:");
        listaDoble.mostrar();

        // 2.d Eliminar Duplicados
        listaDoble.eliminarDuplicados();
        System.out.println("\nPunto 2.d (Parte 2) -> Lista Doble sin Duplicados:");
        listaDoble.mostrar();

        // 2.e Filtrado de Primos
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nPunto 2.e -> Ingrese un número para filtrar los elementos primos menores o iguales a ese número: ");
        int numeroUsuario = scanner.nextInt();

        ListaSencilla primosFiltrados = listaDoble.filtrarPrimos(numeroUsuario);
        System.out.println("\n--- Nueva Lista Sencilla con Números Primos Filtrados (<= " + numeroUsuario + ") ---");
        primosFiltrados.mostrar();
        
        scanner.close();
    }
}