/**
 * Curso: Programación / MCA 1
 *
 * Fibonacci con BigInteger y Hashtable (memoria)
 *
 * Referencia:
 *      Gunter Saake, Kai-Uwe Sattler (2021).
 *      Algorithmen und Datenstrukturen – Eine Einführung mit Java.
 *      Buchseite: 392 – Programm 9.4 (modificado)
 *
 * Temas:
 *      Sucesiones
 *      Runnable-Threads
 *      Llamadas recursivas
 *      BigInteger
 *      Hashtable (memorización)
 *
 * Editor: Roberto Méndez Méndez
 * Adaptado por: [Tu nombre]
 * Creación: 14/Dic/21
 * Edición: 27/Oct/25
 */

import java.math.BigInteger;
import java.util.Hashtable;

public class FibonacciThreadsBigIntegerVO implements Runnable {

    // Valor del índice de Fibonacci a calcular
    private final BigInteger fi;
    private final int num;

    // Estructura para guardar resultados previos (memoria)
    private static final Hashtable<BigInteger, BigInteger> memoria = new Hashtable<>();

    // Constantes compatibles con todas las versiones de Java
    private static final BigInteger ZERO = BigInteger.valueOf(0);
    private static final BigInteger ONE  = BigInteger.valueOf(1);
    private static final BigInteger TWO  = BigInteger.valueOf(2);

    public FibonacciThreadsBigIntegerVO(int n, BigInteger f) {
        num = n;
        fi = f;
    }

    @Override
    public void run() {
        System.out.println("Starte #" + num);
        BigInteger res = fibonacci(fi);
        System.out.println("Abschlussverfahren: " + num +
                           " - " + "fibonacci(" + fi + ") = " + res);
    }

    /**
     * Calcula el número de Fibonacci usando BigInteger y Hashtable como memoria.
     *
     * Si el valor ya está almacenado, se recupera directamente sin volver a calcularlo.
     * Esto evita el crecimiento exponencial de llamadas recursivas y mejora el rendimiento.
     */
    public BigInteger fibonacci(BigInteger f) {

        // Si el valor ya está en la memoria, lo devolvemos
        if (memoria.containsKey(f))
            return memoria.get(f);

        BigInteger resultado;

        // Casos base correctos: Fibonacci(0) = 0, Fibonacci(1) = 1
        if (f.equals(ZERO)) {
            resultado = ZERO;
        } else if (f.equals(ONE)) {
            resultado = ONE;
        } else {
            // Cálculo recursivo con memorización
            resultado = fibonacci(f.subtract(ONE)).add(fibonacci(f.subtract(TWO)));
        }

        // Guardamos el resultado antes de retornarlo
        memoria.put(f, resultado);
        return resultado;
    }

    /**
     * Método main simula el cálculo concurrente de varios valores de Fibonacci
     * utilizando múltiples hilos (Threads).
     */
    static void main() {

        Thread[] threads = new Thread[10];

        for (int i = 0; i < 10; i++) {
            long valor = (long) (Math.random() * 50) + 1;
            threads[i] = new Thread(
                    new FibonacciThreadsBigIntegerVO(i, BigInteger.valueOf(valor)));
        }

        for (int i = 0; i < 10; i++)
            threads[i].start();
    }
}
