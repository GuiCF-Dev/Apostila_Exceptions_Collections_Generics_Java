import java.util.HashMap;

public class Exercicio15 {
    public static void main(String[] args) {
        String[] palavras = "java logica java codigo logica java".split(" ");
        HashMap<String, Integer> frequencia = new HashMap<>();
        for (String palavra : palavras) {
            frequencia.merge(palavra, 1, Integer::sum);
        }
        System.out.println(frequencia);
    }
}
