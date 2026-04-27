//O(log n) – Espacio logarítmico (recursivo)

public class EspacioLogarítmico {

    public static int busquedaBinaria(int[] arr, int inicio, int fin, int objetivo) {
        if (inicio > fin) {
            return -1;
        }

        int medio = (inicio + fin) / 2;

        if (arr[medio] == objetivo) {
            return medio;
        }

        if (arr[medio] > objetivo) {
            return busquedaBinaria(arr, inicio, medio - 1, objetivo);
        } else {
            return busquedaBinaria(arr, medio + 1, fin, objetivo);
        }
    }
    public static void main(String[] args) {
        int[] datos = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        int resultado = busquedaBinaria(datos, 0, datos.length - 1, 5);

        System.out.println("Elemento encontrado en posición: " + resultado);
    }
}