/**
 * Tema: Clase Hashtable<K, V>
 * Curso: MCA1 2026-1
 * 
 * Objetivo:
 * Demostrar el uso básico de la clase Hashtable en Java, 
 * que es equivalente a la estructura "dict" (diccionario) en Python.
 * 
 * Acciones:
 *  - Crear una tabla hash (fiboSuc = Sucesión de Fibonacci)
 *  - Obtener datos dada una llave con get(key)
 *  - Modificar datos con replace(key, valor)
 *  - Recorrer la tabla hash mediante foreach o forEach
 *
 * Relación con Python:
 * En Python, usábamos un diccionario como memoria de Fibonacci (por ejemplo: {0:0, 1:1, 2:1}).
 * En Java, Hashtable<Integer, Integer> cumple la misma función.
 * Los métodos put(), get() y replace() son equivalentes a las operaciones:
 *    dic[key] = valor, dic.get(key)
 * 
 * Referencias:
 * https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Hashtable.html
 * https://www.geeksforgeeks.org/java-hashtable-foreach-method-in-java-with-examples/
 * 
 * Software: Java 25
 * IDE: IntelliJ IDEA 2025.2.4
 * 
 * Autor: Roberto Méndez Méndez (base)
 * Edición: Versión editada   (08-11-25)
 */

import java.util.Hashtable;

public class MainMiFiboHashVO {

    public static void main(String[] args) {

        System.out.println("Uso de la clase Hashtable<K, V>");

        // Crear la tabla hash (fiboSuc = Sucesión de Fibonacci)
        Hashtable<Integer, Integer> fiboSuc = new Hashtable<>();

        // Insertar valores iniciales (equivalente a un diccionario en Python)
        fiboSuc.put(0, 0);
        fiboSuc.put(1, 1);
        fiboSuc.put(2, 1);

        // --------------------------------------------------------------------
        // FORMA 1: recorrer la tabla hash mediante foreach sobre keySet()
        // --------------------------------------------------------------------
        for (int key : fiboSuc.keySet()) {
            int val = fiboSuc.get(key);
            System.out.printf("El valor de Fibonacci en la posición %d es %d%n", key, val);
        }

        // --------------------------------------------------------------------
        // FORMA 2: recorrer la tabla usando el método forEach (Java 8+)
        // --------------------------------------------------------------------
        System.out.println("\nForma 2: usando forEach de Hashtable");
        fiboSuc.forEach((key, value) ->
            System.out.println("Key: " + key + ", Value: " + value)
        );

        // --------------------------------------------------------------------
        // FORMA 3: recorrer la tabla y modificar los valores existentes
        // En este ejemplo, sumamos 100 a cada valor de Fibonacci
        // --------------------------------------------------------------------
        System.out.println("\nSoy Fibonacci + 100:");
        fiboSuc.forEach((k, v) -> {
            v = v + 100;
            fiboSuc.replace(k, v);
            System.out.println("Key: " + k + ", Value: " + v);
        });

        // Mostrar la tabla final después de las modificaciones
        System.out.println("\nTabla final: " + fiboSuc);
    }
}
