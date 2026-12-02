public class Exercicio13 {
    public static void main(String[] args) {
        testar("abc");
        testar("3");
    }

    static void testar(String texto) {
        int[] valores = {10, 20};
        try {
            int indice = Integer.parseInt(texto);
            System.out.println(valores[indice]);
        } catch (NumberFormatException erro) {
            System.out.println("Índice inválido");
        } catch (ArrayIndexOutOfBoundsException erro) {
            System.out.println("Índice fora do array");
        }
    }
}
