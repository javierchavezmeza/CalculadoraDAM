public class Calculadora {
    public int sumar(int a, int b) {
        return a + b;
    }

    public int restar(int a, int b) {
        return a - b;
    }

    public int multiplicar(int a, int b) {
        return a * b;
    }

    public int dividir(int a, int b) {
        return a / b;
    }

    // Error intencionado para revertir

    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        System.out.println("Bienvenido a la calculadora - CalculadoraDAM de Javier Chavez (1º DAM)");
    }
}