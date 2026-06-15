public class App {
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
    // Escriba una funcion recursiva que calcule la suma de todos los números enteros consecutivos desde 1 hasta un número dado.
    // Por ejemplo, si n es igual a 5, la función debería retornar (1 + 2 + 3 + 4 + 5) = 15.
    private static int runEjercicioUno(int n) {
        
        // Caso base: n = 1
        if (n == 1) {
            return 1;
        }
        // CAso recursivo
        int res = n + runEjercicioUno(n - 1);
        return res;
    }
    // Potencia de un número: Escriba una función recursiva que calcule la potencia de un número dado. 
    // La función debe tomar dos argumentos: la base y el exponente.
    // Por ejemplo, si la base es 2 y el exponente es 3, la función debería retornar 8 (2 elevado a la potencia de 3).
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
}
