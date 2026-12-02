public class Exercicio11 {
    public static void main(String[] args) {
        validarIdade(19);
        try {
            validarIdade(-1);
        } catch (IllegalArgumentException erro) {
            System.out.println(erro.getMessage());
        }
    }

    static void validarIdade(int idade) {
        if (idade < 0) {
            throw new IllegalArgumentException("Idade negativa");
        }
        System.out.println("Idade válida: " + idade);
    }
}
