package matrizesjava;

public class showMatrix {
        public static void show(int[][] matrix) {
                System.out.println("\nMatriz: \n");
                for (int i = 0; i < matrix.length; i++) {
                        for (int j = 0; j < matrix[i].length; j++) {
                                System.out.print(matrix[i][j] + " ");
                        }
                        System.out.println();
                }
                System.out.println("---------------------");
        }
}