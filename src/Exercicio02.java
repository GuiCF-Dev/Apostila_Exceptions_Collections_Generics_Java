public class Exercicio02 {
    public static void main(String[] args) {
        converter("123");
        converter("abc");
    }

    static void converter(String texto) {
        try {
            System.out.println(Integer.parseInt(texto));
        } catch (NumberFormatException erro) {
            System.out.println("Número inválido: " + texto);
        }
    }
}
