public class Exercicio10 {
    public static void main(String[] args) {
        Saudacao saudacao = nome -> System.out.println("Olá, " + nome);
        saudacao.exibir("Ana");
    }

    @FunctionalInterface
    interface Saudacao {
        void exibir(String nome);
    }
}
