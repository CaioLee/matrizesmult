package matrizesjava;

public class somaResultados {
    public static int[][] somar(int[][] matrixA, int[][] matrixB) {
        int rows = matrixA.length;
        int cols = matrixA[0].length;

        if (rows != matrixB.length || cols != matrixB[0].length) {
            throw new IllegalArgumentException("Incompatible matrix dimensions");
        }

        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrixA[i][j] + matrixB[i][j];
                System.out.printf("Somando A[%d][%d] + B[%d][%d] = %d + %d = %d%n", i + 1, j + 1, i + 1, j + 1, matrixA[i][j], matrixB[i][j], result[i][j]);
                
            }
        }

        return result;
    }
}