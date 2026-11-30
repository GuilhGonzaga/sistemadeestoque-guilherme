
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Criando dois objetos independentes
        Produto produto1 = new Produto();
        Produto produto2 = new Produto();

        System.out.println("===== CADASTRO DE PRODUTOS =====");

        // Cadastro do primeiro produto
        System.out.println("\nProduto 1");

        System.out.print("Nome: ");
        produto1.nome = entrada.nextLine();

        System.out.print("Preço: ");
        produto1.preco = entrada.nextDouble();

        System.out.print("Quantidade: ");
        produto1.quantidade = entrada.nextInt();

        entrada.nextLine();

        // Cadastro do segundo produto
        System.out.println("\nProduto 2");

        System.out.print("Nome: ");
        produto2.nome = entrada.nextLine();

        System.out.print("Preço: ");
        produto2.preco = entrada.nextDouble();

        System.out.print("Quantidade: ");
        produto2.quantidade = entrada.nextInt();

        // Entrada e saída de mercadorias
        System.out.println("\n===== MOVIMENTAÇÃO DO ESTOQUE =====");

        System.out.print("Quantidade para adicionar ao "
                + produto1.nome + ": ");
        int adicionar = entrada.nextInt();

        produto1.adicionarEstoque(adicionar);

        System.out.print("Quantidade para retirar da "
                + produto2.nome + ": ");
        int retirar = entrada.nextInt();

        produto2.retirarEstoque(retirar);

        // Simulação de desconto
        System.out.println("\n===== SIMULAÇÃO DE DESCONTO =====");

        System.out.print("Percentual de desconto para "
                + produto1.nome + ": ");
        double desconto = entrada.nextDouble();

        double novoPreco = produto1.simularDesconto(desconto);

        // Resultado final
        System.out.println("\n===== RESULTADO FINAL =====");

        System.out.println("\n--- PRODUTO 1 ---");
        produto1.exibirInformacoes();

        System.out.printf("Valor total em estoque: R$ %.2f%n",
                produto1.calcularValorEstoque());

        System.out.printf("Preço com desconto: R$ %.2f%n",
                novoPreco);

        System.out.println("\n--- PRODUTO 2 ---");
        produto2.exibirInformacoes();

        System.out.printf("Valor total em estoque: R$ %.2f%n",
                produto2.calcularValorEstoque());

        entrada.close();
    }
}

