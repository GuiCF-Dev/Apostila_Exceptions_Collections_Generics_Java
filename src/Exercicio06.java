import java.util.HashMap;

public class Exercicio06 {
    public static void main(String[] args) {
        HashMap<String, Integer> estoque = new HashMap<>();
        estoque.put("Arroz", 7);
        estoque.put("Feijão", 10);
        estoque.put("Café", 4);
        System.out.println(estoque.get("Feijão"));
    }
}
