package FIFO;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el número total de procesos: ");
        int n = sc.nextInt();

        int[] proceso = new int[n];
        int[] llegada = new int[n];
        int[] rafaga = new int[n];
        int[] finalizacion = new int[n];
        int[] retorno = new int[n];
        int[] espera = new int[n];

        // Entrada de datos
        for (int i = 0; i < n; i++) {
            proceso[i] = i + 1;
            System.out.println("\nProceso " + proceso[i] + ":");
            System.out.print("Tiempo de llegada: ");
            llegada[i] = sc.nextInt();
            System.out.print("Tiempo de ejecución (ráfaga): ");
            rafaga[i] = sc.nextInt();
        }

        // Ordenar por tiempo de llegada (FIFO)
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (llegada[i] > llegada[j]) {
                    // Intercambiar llegada
                    int temp = llegada[i];
                    llegada[i] = llegada[j];
                    llegada[j] = temp;

                    // Intercambiar ráfaga
                    temp = rafaga[i];
                    rafaga[i] = rafaga[j];
                    rafaga[j] = temp;

                    // Intercambiar número de proceso
                    temp = proceso[i];
                    proceso[i] = proceso[j];
                    proceso[j] = temp;
                }
            }
        }

        // Cálculos FIFO
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                finalizacion[i] = llegada[i] + rafaga[i];
            } else {
                if (llegada[i] > finalizacion[i - 1]) {
                    // CPU queda ociosa hasta la llegada del proceso
                    finalizacion[i] = llegada[i] + rafaga[i];
                } else {
                    finalizacion[i] = finalizacion[i - 1] + rafaga[i];
                }
            }

            retorno[i] = finalizacion[i] - llegada[i];
            espera[i] = retorno[i] - rafaga[i];
        }

        // Mostrar tabla de resultados
        System.out.println("\n---------------------------------------------");
        System.out.println("Proceso | Llegada | Ráfaga | Final | Retorno | Espera");
        System.out.println("---------------------------------------------");
        for (int i = 0; i < n; i++) {
            System.out.printf("P%-7d | %-7d | %-6d | %-5d | %-7d | %-6d\n",
                    proceso[i], llegada[i], rafaga[i], finalizacion[i], retorno[i], espera[i]);
        }

        // Promedios
        double promedioRetorno = 0, promedioEspera = 0;
        for (int i = 0; i < n; i++) {
            promedioRetorno += retorno[i];
            promedioEspera += espera[i];
        }

        promedioRetorno /= n;
        promedioEspera /= n;

        System.out.println("---------------------------------------------");
        System.out.printf("Promedio Retorno: %.2f\n", promedioRetorno);
        System.out.printf("Promedio Espera: %.2f\n", promedioEspera);

        sc.close();
    }
}