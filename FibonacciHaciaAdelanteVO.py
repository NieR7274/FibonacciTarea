# -*- coding: utf-8 -*-
"""
Fibonacci hacia adelante (versión optimizada)

Objetivo:
    Calcular el término n-ésimo de la sucesión de Fibonacci
    de forma eficiente, evitando saturar la memoria o generar llamadas recursivas.

Tema:
    Implementación iterativa (hacia adelante) de Fibonacci.

Ventajas:
    - Complejidad temporal: O(n)
    - Complejidad espacial: O(1)
    - Sin llamadas recursivas → no hay riesgo de desbordar la pila

Referencia:
    Classic Computer Science Problems with Python, pág. 11 (fib5.py)

Software: Python 3.12.12
Editor: Roberto Méndez Méndez
Revisado: ChatGPT (versión mejorada)
"""

def fib_adel(n: int) -> int:
    """Calcula el n-ésimo número de Fibonacci de forma iterativa."""
    if n < 0:
        raise ValueError("El índice n debe ser un número entero no negativo.")
    if n == 0:
        return 0
    if n == 1:
        return 1
    
    penultimo, ultimo = 0, 1
    for _ in range(2, n + 1):
        penultimo, ultimo = ultimo, penultimo + ultimo
    return ultimo


if __name__ == "__main__":
    try:
        n = int(input("¿De qué posición quieres el valor de Fibonacci?: "))
        print(f"El {n}-ésimo valor de Fibonacci es: {fib_adel(n)}")
    except ValueError:
        print("Por favor, ingresa un número entero no negativo.")
