package matrizesjava;

import java.util.Scanner;

public class multMat {
    public static void main(String[] args) {
        int row, col, tam;

        Scanner input = new Scanner(System.in);

        do {
            System.out.print("Digite o tamanho da matriz quadrática: ");
            tam = input.nextInt();

        } while (tam <= 0);

        int [][] matrixA = new int[tam][tam];
        int [][] matrixB = new int[tam][tam];
        int [][] result = new int[tam][tam];

        System.out.println("Valores da matriz A:");
        for (row = 0; row < tam; row++) {
            for (col = 0; col < tam; col++) {
                System.out.print("Digite o valor da posição [" + row + "][" + col + "]: ");
                matrixA[row][col] = input.nextInt();
            }
        }

        System.out.println("Valores da matriz B:");
        for (row = 0; row < tam; row++) {
            for (col = 0; col < tam; col++) {
                System.out.print("Digite o valor da posição [" + row + "][" + col + "]: ");
                matrixB[row][col] = input.nextInt();
            }
        }

        


        showMatrix.show(matrixA);
        showMatrix.show(matrixB);
        showMatrix.show(multX.firstMultiply(matrixA, matrixB));
        showMatrix.show(multY.secondMultiply(matrixA, matrixB));
        System.out.println("Resultado da matriz resultante:");
        result = somaResultados.somar(multX.firstMultiply(matrixA, matrixB), multY.secondMultiply(matrixA, matrixB));
        showMatrix.show(result);

        System.out.println("Multiplicação e soma concluídas com sucesso!");

        input.close();



    }
}