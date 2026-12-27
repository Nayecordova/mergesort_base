import java.util.Arrays;

public class DivisorMitades {

    // TODO 1: Calcular el punto medio seguro evitando desbordamiento:
    // medio = izq + (der - izq) / 2.
    public int calcularPuntoMedio(int izq, int der) {
        return izq + (der - izq) / 2;
    }

    // TODO 1: Copiar los elementos arr[izq..medio] en un nuevo arreglo.
    public int[] copiarIzquierda(int[] arr, int izq, int medio) {
        if (arr == null || izq > medio || izq < 0 || medio >= arr.length) {
            return new int[0];
        }
        return Arrays.copyOfRange(arr, izq, medio + 1);
    }

    // TODO 1: Copiar los elementos arr[medio+1..der] en un nuevo arreglo.
    public int[] copiarDerecha(int[] arr, int medio, int der) {
        int inicio = medio + 1;
        if (arr == null || inicio > der || inicio < 0 || der >= arr.length) {
            return new int[0];
        }
        return Arrays.copyOfRange(arr, inicio, der + 1);
    }
}
