import java.util.HashSet;
import java.util.Set;

public class Principal {

    public static void main(String[] args) {

        Set<Pessoa> pessoas = new HashSet<>();

        pessoas.add(new Pessoa("Vitor", 22));
        pessoas.add(new Pessoa("Maria", 25));
        pessoas.add(new Pessoa("João", 30));

        // Dados repetidos
        pessoas.add(new Pessoa("Vitor", 22));
        pessoas.add(new Pessoa("Maria", 25));

        System.out.println("Quantidade de pessoas no conjunto: " + pessoas.size());

        System.out.println("\nPessoas cadastradas:");

        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa);
        }

        System.out.println("\nExplicação:");
        System.out.println("As pessoas com o mesmo nome e idade não foram duplicadas.");
        System.out.println("Isso aconteceu porque o HashSet utiliza os métodos equals() e hashCode()");
        System.out.println("para verificar se dois objetos são considerados iguais.");
    }
}
