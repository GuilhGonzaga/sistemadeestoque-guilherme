
public class Produto {

    String nome;
    double preco;
    int quantidade;

    // Exibir informações do produto
    public void exibirInformacoes() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço unitário: R$ " + preco);
        System.out.println("Quantidade disponível: " + quantidade);
    }

    // Adicionar produtos ao estoque
    public void adicionarEstoque(int qtd) {
        if (qtd > 0) {
            quantidade += qtd;
            System.out.println("Entrada realizada com sucesso!");
        } else {
            System.out.println("Quantidade inválida!");
        }
    }

    // Retirar produtos do estoque
    public void retirarEstoque(int qtd) {
        if (qtd <= 0) {
            System.out.println("Quantidade inválida!");
        } else if (qtd > quantidade) {
            System.out.println("Estoque insuficiente!");
        } else {
            quantidade -= qtd;
            System.out.println("Saída realizada com sucesso!");
        }
    }

    // Calcular valor total do estoque
    public double calcularValorEstoque() {
        return preco * quantidade;
    }

    // Simular desconto sem alterar o preço original
    public double simularDesconto(double percentual) {
        if (percentual < 0 || percentual > 100) {
            System.out.println("Percentual de desconto inválido!");
            return preco;
        }

        return preco - (preco * percentual / 100);
    }
}

