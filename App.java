public class App {
    public static void main(String[] args) throws Exception {

        // ✔ Crear objeto para usar tu método sort()
        BurbujaSort burbuja = new BurbujaSort();

        // ✔ Matriz 4x4 como la que tú usaste
        int[][] miArreglo = {
                {4,2,8,35},
                {5,3,73,6},
                {8,3,35,25},
                {4,2,5,67}
        };

        // ✔ Snippet del profesor (NO CAMBIADO)
        System.out.println("Matriz ORIGINAL:");
        // ✔ Comentario de lo que implementaste
        // Este bloque imprime toda la matriz, recorriendo filas y columnas
        for (int i = 0; i < miArreglo.length; i++) {
            for (int j = 0; j < miArreglo[i].length; j++) {
                System.out.print(miArreglo[i][j] + " ");
            }
            System.out.println();
        }

        // ✔ Lo que te faltó implementar:
        //    Ordenar cada FILA (arreglo 1D) usando Bubble Sort
        for (int i = 0; i < miArreglo.length; i++) {
            burbuja.sort(miArreglo[i]);
        }

        // ✔ Volvemos a imprimir la matriz ya ORDENADA
        System.out.println("\nMatriz ORDENADA:");
        // ✔ Snippet del profesor nuevamente (NO CAMBIADO)
        for (int i = 0; i < miArreglo.length; i++) {
            for (int j = 0; j < miArreglo[i].length; j++) {
                System.out.print(miArreglo[i][j] + " ");
            }
            System.out.println();
        }
    }
}
