package br.com.ebac.catalogo;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Aplicacao {

    public static void main(String[] args) {

        List<Produto> produtos = List.of(
                new Produto("Teclado", 150.00),
                new Produto("Mouse", 80.00),
                new Produto("Monitor", 1200.00),
                new Produto("Cabo USB", 35.00),
                new Produto("Headset", 100.00)
        );

        System.out.println("=== PRODUTOS ACIMA DE R$ 100,00 ===");

        // Cria uma nova lista, conforme solicitado no exercício.
        List<Produto> produtosFiltrados = produtos.stream()
                .filter(produto -> produto.getPreco() > 100)
                .collect(Collectors.toList());

        produtosFiltrados.forEach(System.out::println);


        System.out.println("\n=== PRODUTOS EM ORDEM ALFABÉTICA ===");

        List<Produto> produtosOrdenados = produtos.stream()
                .sorted(Comparator.comparing(
                        Produto::getNome,
                        String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());

        produtosOrdenados.forEach(System.out::println);


        System.out.println("\n=== BUSCA POR MONITOR ===");

        Optional<Produto> encontrado =
                buscarPorNome(produtos, "MONITOR");

        encontrado.ifPresentOrElse(
                produto -> System.out.println(produto),
                () -> System.out.println("Produto não encontrado.")
        );


        System.out.println("\n=== BUSCA POR IMPRESSORA ===");

        Optional<Produto> naoEncontrado =
                buscarPorNome(produtos, "Impressora");

        naoEncontrado.ifPresentOrElse(
                produto -> System.out.println(produto),
                () -> System.out.println("Produto não encontrado.")
        );
    }

    public static Optional<Produto> buscarPorNome(
            List<Produto> produtos, String nome) {

        return produtos.stream()
                .filter(produto ->
                        produto.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }
}