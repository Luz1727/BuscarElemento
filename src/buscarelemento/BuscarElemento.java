package buscarelemento;

import java.util.Scanner;

public class BuscarElemento {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingrese la longitud del arreglo: ");
        int n = entrada.nextInt();
        int[] vector = new int[n];
        System.out.println("Ingrese los elementos del arreglo ");
        for (int i = 0; i < n; i++) {
            System.out.println("Elemento " + (i + 1) + ":");
            vector[i] = entrada.nextInt();
        }
        System.out.println("Ingrese el elemento que desea buscar: ");
        int Buscarelemento = entrada.nextInt();
        boolean valorEncontrado = false;
        for (int i = 0; i < n; i++) {
            if (vector[i] == Buscarelemento) {
                valorEncontrado = true;
                System.out.println("Elemento encontrado en la posicion " + i);
                break;
            }
        }
        if (!valorEncontrado) {
            System.out.println("El elemento no se encuentra en el vector");
        }
    }
}
