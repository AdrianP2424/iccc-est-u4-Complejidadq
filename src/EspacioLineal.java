//O(n) – Espacio lineal

public class EspacioLineal {
    public static void main(String[] args) {
        int n = 5;
        int[] arreglo = new int[n];

        for (int i = 0; i < n; i++) {
            arreglo[i] = i;
        }

        System.out.println("Contenido del arreglo:");
        for (int i = 0; i < n; i++) {
            System.out.print(arreglo[i] + " ");
        }
    }
}