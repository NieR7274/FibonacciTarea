/**
 * Curso: Programación / MCA 1
 *
 * Tema: Sucesiones con Memoria (Hashtable)
 *       Runnable-Threads
 *       Llamadas recursivas con almacenamiento de resultados
 *
 * Objetivo:
 *     Modificar el programa FibonacciThreads para usar una estructura
 *     de tipo Hashtable que almacene los resultados previos del cálculo
 *     de Fibonacci, simulando el comportamiento del diccionario (memoria)
 *     del programa en Python "fibonacci-MemDic1.py".
 *
 * Referencia:
 *     Gunter Saake, Kai-Uwe Sattler (2021)
 *     "Algorithmen und Datenstrukturen: Eine Einführung mit Java"
 *     Buchseite: 392, Programm 9.4 (modificado)
 *
 * Software: Java 25
 * IDE: IntelliJ 2025.2.3
 *
 * Editor: Roberto Méndez (versión base)
 * Adaptado y documentado: [Tu nombre]
 * Fecha: 8 / Nov / 2025
 */

import java.util.Hashtable;

public class FibonacciThreadsVO implements Runnable {

    private final long fi;
    private final int num;

    // Hashtable para guardar valores ya calculados
    private static final Hashtable<Long, Long> memoria = new Hashtable<>();

    public FibonacciThreadsVO(int n, long f) {
        this.num = n;
        this.fi = f;
    }

    @Override
    public void run() {
        System.out.println("Iniciando hilo #" + num);
        long resultado = fibonacci(fi);
        System.out.printf("Hilo %d: fibonacci(%d) = %d%n", num, fi, resultado);
    }

    /**
     * Calcula Fibonacci con memoria (Hashtable)
     * Evita recalcular valores previamente almacenados
     */
    private long fibonacci(long n) {
        // Caso base
        if (n < 2) {
            return 1;
        }

        // Si el valor ya fue calculado, lo toma de la memoria
        if (memoria.containsKey(n)) {
            return memoria.get(n);
        }

        // Si no está, lo calcula y lo guarda en la memoria
        long valor = fibonacci(n - 1) + fibonacci(n - 2);
        memoria.put(n, valor);
        return valor;
    }

    /**
     * Método principal: crea y ejecuta varios hilos
     */
    public static void main(String[] args) {
        Thread[] threads = new Thread[10];

        for (int i = 0; i < 10; i++) {
            long valor = (long) (Math.random() * 45) + 1; // posiciones aleatorias
            threads[i] = new Thread(new FibonacciThreadsVO(i, valor));
        }

        for (Thread thread : threads) {
            thread.start();
        }
    }
}
