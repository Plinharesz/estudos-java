import br.com.alura.toString.Pessoa;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Pessoa> listaDePessoas = new ArrayList<>();

        Pessoa pessoa1 = new Pessoa("Pedro", 23);
        Pessoa pessoa2 = new Pessoa("Mariana", 19);
        Pessoa pessoa3 = new Pessoa("Juliana", 51);

        listaDePessoas.add(pessoa1);
        listaDePessoas.add(pessoa2);
        listaDePessoas.add(pessoa3);

        System.out.println("Tamanho da lista: " + listaDePessoas.size() + " itens.");
        System.out.println("Primeira pessoa da lista: " + listaDePessoas.get(0));
        for (Pessoa pessoa : listaDePessoas) {
            System.out.println(pessoa);
        }

    }
}