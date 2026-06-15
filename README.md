## Recursividad

# Estudiante:

### William Berrezueta

### Curso: Estructura de Datos G#1

# Fecha:15/06/2026

## Descripción:

## Ejercicio 1: Suma consecutiva

Este ejercicio calcula la suma de todos los números enteros desde 1 hasta el número dado.
El caso base ocurre cuando n es igual a 1, en ese momento, el método devuelve 1 y termina la recursividad.
Mientras n sea mayor que 1, se suma el valor actual de n con el resultado de llamar nuevamente al método disminuyendo n en uno.

````java
private static int runEjercicioUno(int n) {
        
        // Caso base: n = 1
        if (n == 1) {
            return 1;
        }
        // CAso recursivo
        int res = n + runEjercicioUno(n - 1);
        return res;
    }
````

Ejercicio 2: Potencia de un número

Este ejercicio calcula la potencia de un número utilizando recursividad.

El método recibe dos valores:

base: número que se va a multiplicar.
exponente: cantidad de veces que se multiplica la base.
Ejemplo

Si la base es 2 y el exponente es 3, el programa realiza:

2 × 2 × 2 = 8
Método utilizado
private static int runEjercicioDos(int base, int exponente) {
    if (exponente == 1) {
        return base;
    }

    return base * runEjercicioDos(base, exponente - 1);
}
Explicación

El caso base ocurre cuando el exponente es igual a 1. En ese momento, el método devuelve directamente la base.

Mientras el exponente sea mayor que 1, la base se multiplica por el resultado de llamar nuevamente al método disminuyendo el exponente en uno.

Para 2³, las llamadas son:

2 × runEjercicioDos(2, 2)
2 × runEjercicioDos(2, 1)
2

El resultado final es:

2 × 2 × 2 = 8
Ejecución del programa

En el método principal se llaman los dos ejercicios:

public static void main(String[] args) throws Exception {
    System.out.println("Suma consecutiva del 1 al 5:");
    int resultado = runEjercicioUno(5);
    System.out.println(resultado);

    System.out.println();
    System.out.println("Ejercicio 2");
    int resultadoDos = runEjercicioDos(2, 3);
    System.out.println(resultadoDos);
}
Salida esperada
Suma consecutiva del 1 al 5:
15

Ejercicio 2
8
Conclusión

Con estos ejercicios se practicó el uso de métodos recursivos en Java. La recursividad permite que un método se llame a sí mismo hasta llegar a un caso base. El caso base es importante porque evita que el método se ejecute de forma infinita.
