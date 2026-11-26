# Catálogo de Produtos — Módulo 32

Exercício Java para praticar Stream API e Optional,
com processamento de produtos inteiramente em memória.

## Tecnologias

- Java 25
- IntelliJ IDEA
- Sem dependências externas

## Funcionalidades

- Modelagem de Produto com nome (String) e preço (Double).
- Filtragem de produtos com preço maior que 100,
  usando filter e collect(Collectors.toList()).
- Ordenação alfabética pelo nome usando sorted e Comparator.
- Busca por nome, ignorando maiúsculas e minúsculas,
  usando filter e findFirst.
- Tratamento do Optional com ifPresentOrElse,
  exibindo o produto encontrado ou "Produto não encontrado.".

## Como executar

1. Abra o projeto no IntelliJ IDEA.
2. Configure o JDK 25.
3. Execute o método main da classe:
   br.com.ebac.catalogo.Aplicacao

## Resultados verificados

- Filtro: Teclado e Monitor.
- Headset, com preço exatamente 100, excluído do filtro.
- Ordem: Cabo USB, Headset, Monitor, Mouse e Teclado.
- Busca por MONITOR: produto encontrado com preço 1200,00.
- Busca por Impressora: Produto não encontrado.

Não utiliza arquivos de dados ou banco de dados.