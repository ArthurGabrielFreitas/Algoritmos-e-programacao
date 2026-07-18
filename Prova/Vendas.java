import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Vendas {
    String nome;
    String data;
    List<Produto> produtos;
    double total;

    Vendas(String nome, String data, List<Produto> produtos, double total) {
        this.nome = nome;
        this.data = data;
        this.produtos = produtos;
        this.total = total;
    }

    public static void main(String[] args) {
        File origem = new File("vendas.txt");

        Vendas venda = null;

        try (Scanner scanner = new Scanner(origem)) {
            List<Produto> produtos = new ArrayList<>();
            String nome = scanner.nextLine();
            String data = scanner.nextLine();
            while (scanner.hasNextLine()) {
                Produto produto = leProduto(scanner);
                if (produto != null) {
                    produtos.add(produto);
                } else {
                    break;
                }
            }
            venda = new Vendas(nome, data, produtos, 0);
        } catch (FileNotFoundException e) {
            System.err.println("An error occurred.");
            e.printStackTrace();
        }
        if (venda != null) {
            venda.total = calculaTotal(venda.produtos);

            // Formata a String de resultado 
            String resultado = venda.data + " - " + venda.nome + " - R$ " + String.format("%.2f", venda.total);

            File destino = new File("resultado.txt");
            // Verifica se o arquivo existe, se não, cria um novo. Não é necessário, mas é uma boa prática.
            if (!destino.exists()) {
                try {
                    destino.createNewFile();
                } catch (Exception e) {
                    System.err.println("An error occurred.");
                    e.printStackTrace();
                }
            }

            // Escreve o resultado no arquivo
            try (FileWriter writer = new FileWriter(destino)) {
                writer.write(resultado);
                
            } catch (Exception e) {
                System.err.println("An error occurred.");
            }

            // Apresenta o resultado formatando o total com duas casas decimais
            System.out.println(resultado);
        } else {
            System.out.println("Nenhuma venda processada ou ocorreu um erro ao ler o arquivo.");
        }

    }

    // Lê exatamente três linhas do scanner e retorna um objeto Produto.
    // Se a primeira linha for "fim", retorna null
    public static Produto leProduto(Scanner scanner) {
        String nome = scanner.nextLine();

        if (nome.equalsIgnoreCase("fim")) {
            return null;
        }

        double preco = Double.parseDouble(scanner.nextLine());
        int quantidade = Integer.parseInt(scanner.nextLine());

        return new Produto(nome, preco, quantidade);
    }

    // Calcula o total da venda somando o preço vezes a quantidade de cada produto dentro da lista
    public static double calculaTotal(List<Produto> produtos) {
        double total = 0;
        for (Produto produto : produtos) {
            total += produto.preco * produto.quantidade;
        }
        return total;
    }
}