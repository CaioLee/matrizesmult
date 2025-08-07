package matrizesjava;

public class multY {

    public static int[][] secondMultiply(int[][] matrixA, int[][] matrixB) {
        int rowsA = matrixA.length;
        int colsA = matrixA[0].length;
        int rowsB = matrixB.length;
        int colsB = matrixB[0].length;

        if (colsA != rowsB) {
            throw new IllegalArgumentException("Incompatible matrix dimensions");
        }

        int[][] result = new int[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 1; k <= colsA - 1; k++) {
                    result[i][j] += matrixA[i][k] * matrixB[k][j];
                    System.out.printf("Multiplicando A[%d][%d] * B[%d][%d]", i + 1, k + 1, k + 1, j + 1);
                    System.out.printf("Resultado parcial: %d * %d = %d%n", matrixA[i][k], matrixB[k][j], result[i][j]);
                }
            }
        }

        return result;
    }
}