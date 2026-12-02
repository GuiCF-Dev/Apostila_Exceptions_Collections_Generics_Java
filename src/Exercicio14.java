import java.util.HashSet;
import java.util.List;

public class Exercicio14 {
    public static void main(String[] args) {
        List<Integer> ids = List.of(10, 20, 10, 30, 20);
        HashSet<Integer> idsUnicos = new HashSet<>(ids);
        System.out.println(idsUnicos);
    }
}
