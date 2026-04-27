//O(n²) – Espacio cuadrático

public class EspacioCuadrático {
    public static void main(String[] args) {
        int n = 3;
        int[][] matriz = new int[n][n];

        System.out.println("Matriz:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = i + j;
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}