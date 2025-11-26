import java.util.Arrays;

public class BurbujaSort {

    public void sort(int [] arr){
        int n= arr.length;
        boolean swapped=false;

        // ✔ Faltaba este for: recorre el arreglo hasta el penúltimo elemento
        for (int i = 0; i < n - 1; i++) {

            swapped=false;

            for (int j = 0; j < n-1-i; j++) {

                if( arr[j] >  arr[j+1] ){

                    // ✔ Intercambio que faltaba implementar
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;

                    swapped=true;
                }
            }

            if(!swapped){
                break;
            }
        }

        // ✔ Mantengo tus prints
        System.out.println("Arreglo ordenado");
        System.out.println(Arrays.toString(arr));
    }
}
