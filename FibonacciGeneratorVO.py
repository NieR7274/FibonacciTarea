# -*- coding: utf-8 -*-
"""
Fibonacci hacia adelante con Generator (yield)

Objetivo:
    Generar los valores de la sucesión de Fibonacci uno por uno, 
    optimizando el uso de memoria.

Mejoras realizadas:
    - Validación de entrada para evitar números negativos.
    - Uso de typing.Generator con anotación de tipos más clara.
    - Documentación (docstring) detallada.
    - Control de errores mediante try/except.
    - Salida formateada para mostrar posición y valor.

Referencia: Classic Computer Science Problems with Python
            pag 11   fib5_generator.py

Software: Python 3.12.12
Editor: Roberto Méndez Méndez
Editado: 08 Nov 2025
"""

from typing import Generator

def fib_gen(n: int) -> Generator[int, None, None]:
    """Genera los números de Fibonacci hasta la posición n (inclusive)."""
    if n < 0:
        raise ValueError("El índice n debe ser un número entero no negativo.")
    
    a, b = 0, 1
    yield a
    if n > 0:
        yield b
    
    for _ in range(2, n + 1):
        a, b = b, a + b
        yield b


if __name__ == "__main__":
    try:
        n = int(input("¿Fibonacci hasta qué posición deseas generar?: "))
        print("\nSecuencia de Fibonacci generada:\n")
        for i, valor in enumerate(fib_gen(n)):
            print(f"F({i}) = {valor}")
    except ValueError:
        print("Error: Ingresa un número entero no negativo.")
