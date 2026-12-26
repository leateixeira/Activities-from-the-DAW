package proyectogitjava;

public class ProyectoGitJava {

    public static void main(String[] args) {
        System.out.println("Hola desde MAIN en NetBeans!");

        int resultado = sumar(4, 6);
        System.out.println("La suma es: " + resultado);
    }

    public static int sumar(int a, int b) {
        return a + b;
    }
}