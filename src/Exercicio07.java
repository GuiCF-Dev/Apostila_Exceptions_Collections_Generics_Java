import java.util.LinkedList;
import java.util.Queue;

public class Exercicio07 {
    public static void main(String[] args) {
        Queue<String> chamados = new LinkedList<>();
        chamados.add("Internet");
        chamados.add("Impressora");
        chamados.add("Teclado");
        System.out.println(chamados.poll());
        System.out.println(chamados);
    }
}
