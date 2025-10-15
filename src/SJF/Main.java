package SJF;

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
            boolean[] completado = new boolean[n];

            for (int i = 0; i < n; i++) {
                proceso[i] = i + 1;
                System.out.println("\nProceso " + proceso[i] + ":");
                System.out.print("Tiempo de llegada: ");
                llegada[i] = sc.nextInt();
                System.out.print("Tiempo de ejecución (ráfaga): ");
                rafaga[i] = sc.nextInt();
            }

            int tiempo = 0;
            int procesosCompletados = 0;

            while (procesosCompletados < n) {
                int idx = -1;
                int menorRafaga = Integer.MAX_VALUE;

                // Buscar proceso disponible con la ráfaga más corta
                for (int i = 0; i < n; i++) {
                    if (llegada[i] <= tiempo && !completado[i]) {
                        if (rafaga[i] < menorRafaga) {
                            menorRafaga = rafaga[i];
                            idx = i;
                        }
                    }
                }

                if (idx != -1) {
                    // Ejecutar el proceso seleccionado
                    tiempo += rafaga[idx];
                    finalizacion[idx] = tiempo;
                    retorno[idx] = finalizacion[idx] - llegada[idx];
                    espera[idx] = retorno[idx] - rafaga[idx];
                    completado[idx] = true;
                    procesosCompletados++;
                } else {
                    // No hay procesos listos, la CPU está ociosa
                    tiempo++;
                }
            }

            // Mostrar tabla de resultados
            System.out.println("\n----------------------------------------------------");
            System.out.println("Proceso | Llegada | Ráfaga | Final | Retorno | Espera");
            System.out.println("----------------------------------------------------");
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

            System.out.println("----------------------------------------------------");
            System.out.printf("Promedio Retorno: %.2f\n", promedioRetorno);
            System.out.printf("Promedio Espera: %.2f\n", promedioEspera);

            sc.close();
        }
    }
