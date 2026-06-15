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

### implementación de código:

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

## Ejercicio 2: Potencia de un número

Este ejercicio calcula la potencia de un número utilizando recursividad.
El caso base ocurre cuando el exponente es igual a 1, en ese momento, el método devuelve la base.
Mientras el exponente sea mayor que 1, la base se multiplica por el resultado de llamar nuevamente al método disminuyendo el exponente en uno.

El método recibe dos valores:

base: número que se va a multiplicar.
exponente: cantidad de veces que se multiplica la base.

int solo soporta valores hasta 2^31 − 1, entoncea, al calcular 2^31 ocurre un desbordamiento y aparece un número negativo y con 2^32 puede aparecer cero, para evitarlo se usa long, que almacena enteros más grandes y double también permite números grandes, pero puede perder precisión.

### implementación de código:

````java
private static long runEjercicioDos(int base, int exponente) {
        // Caso base: cualquier número elevado a la potencia de 1 es igual a sí mismo
        if (exponente == 1) {
            return base;
        }
        // Caso recursivo: multiplicar la base por el resultado de elevar la base al exponente menos uno
        //int res = base * runEjercicioDos(base, exponente - 1);
        //return res;
        return base * runEjercicioDos(base, exponente - 1);
        
    }
````

## Cóodigo para consola:

````java
public static void main(String[] args) throws Exception {
        System.out.println();
        System.out.println("Ejercicios de recursividad");
        System.out.println();
        System.out.println("Ejercicio 1");
        System.out.println("Suma consecutiva del 1 al 5:");
        int resultado = runEjercicioUno(5);
        System.out.println(resultado);

        System.out.println();
        System.out.println("Ejercicio 2");
        System.out.println("Potencia de 2 elevado a la 40:");
        long resultadoDos = runEjercicioDos(2, 40);       
        System.out.println(resultadoDos);
    }
````

## Salida esperada:

````java
Ejercicios de recursividad

Ejercicio 1
Suma consecutiva del 1 al 5:
15

Ejercicio 2
Potencia de 2 elevado a la 40:
1099511627776
````

### Conclusión

Con estos ejercicios se logró comprender mejor el funcionamiento de la recursividad en Java, observando cómo un método puede llamarse a sí mismo hasta llegar a un caso base, es importante elegir correctamente el tipo de dato, ya que int puede desbordarse cuando el resultado es muy grande.
