public class Exercicio12 {
    public static void main(String[] args) {
        try {
            System.out.println(Integer.parseInt("abc"));
        } catch (NumberFormatException erro) {
            System.out.println("Número inválido");
        } finally {
            System.out.println("Tentativa concluída");
        }
    }
}
