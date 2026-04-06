import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Produto> produtos = List.of(
                new Produto("Notebook", 3500.0),
                new Produto("Mouse", 80.0),
                new Produto("Teclado", 150.0),
                new Produto("Monitor", 900.0),
                new Produto("Cabo USB", 30.0),
                new Produto("Headset", 120.0)
        );

        // 🔹 1. Filtrar produtos com preço > 100
        List<Produto> caros = produtos.stream()
                .filter(p -> p.getPreco() > 100)
                .collect(Collectors.toList());

        System.out.println("Produtos com preço > 100:");
        caros.forEach(p ->
                System.out.println(p.getNome() + " - R$ " + p.getPreco())
        );

        // 🔹 2. Ordenar por nome
        List<Produto> ordenados = produtos.stream()
                .sorted(Comparator.comparing(Produto::getNome))
                .collect(Collectors.toList());

        System.out.println("\nProdutos ordenados por nome:");
        ordenados.forEach(p ->
                System.out.println(p.getNome())
        );

        // 🔹 3. Buscar produto com Optional
        String nomeBuscado = "Monitor";

        Optional<Produto> resultado = produtos.stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nomeBuscado))
                .findFirst();

        resultado.ifPresentOrElse(
                p -> System.out.println("\nEncontrado: " + p.getNome() + " - R$ " + p.getPreco()),
                () -> System.out.println("\nProduto não encontrado.")
        );
    }
}