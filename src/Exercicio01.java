public class Exercicio01 {
    public static void main(String[] args) {
        int divisor = 0;
        try {
            int resultado = 10 / divisor;
            System.out.println(resultado);
        } catch (ArithmeticException erro) {
            System.out.println("Não é possível dividir por zero.");
        }
    }
}
