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
}
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        System.out.println("Calculadora de Javier Chavez (1º DAM) - Suma: " + calc.sumar(3, 7));
    }
}