import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Loja lojaObj = null;
        Produto produtoObj = null;

        int opcao = 0;
        while (opcao != 3) {
            System.out.println("\n(1) criar uma loja");
            System.out.println("(2) criar um produto");
            System.out.println("(3) sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.print("Nome da loja: ");
                String nome = sc.nextLine();
                System.out.print("Quantidade de funcionários: ");
                int qtd = sc.nextInt();
                System.out.print("Salário base (ou -1 para não informar): ");
                double salario = sc.nextDouble();
                sc.nextLine();

                System.out.println("-- Endereço da loja --");
                System.out.print("Rua: ");
                String rua = sc.nextLine();
                System.out.print("Cidade: ");
                String cidade = sc.nextLine();
                System.out.print("Estado: ");
                String estado = sc.nextLine();
                System.out.print("País: ");
                String pais = sc.nextLine();
                System.out.print("CEP: ");
                String cep = sc.nextLine();
                System.out.print("Número: ");
                String num = sc.nextLine();
                System.out.print("Complemento: ");
                String comp = sc.nextLine();
                Endereco end = new Endereco(rua, cidade, estado, pais, cep, num, comp);

                System.out.println("-- Data de fundação --");
                System.out.print("Dia: ");
                int dia = sc.nextInt();
                System.out.print("Mês: ");
                int mes = sc.nextInt();
                System.out.print("Ano: ");
                int ano = sc.nextInt();
                sc.nextLine();
                Data dataFund = new Data(dia, mes, ano);

                if (salario == -1) {
                    lojaObj = new Loja(nome, qtd, end, dataFund, 10);
                } else {
                    lojaObj = new Loja(nome, qtd, salario, end, dataFund, 10);
                }
                System.out.println("Loja criada com sucesso!");

            } else if (opcao == 2) {
                System.out.print("Nome do produto: ");
                String nome = sc.nextLine();
                System.out.print("Preço: ");
                double preco = sc.nextDouble();
                sc.nextLine();

                System.out.println("-- Data de validade --");
                System.out.print("Dia: ");
                int dia = sc.nextInt();
                System.out.print("Mês: ");
                int mes = sc.nextInt();
                System.out.print("Ano: ");
                int ano = sc.nextInt();
                sc.nextLine();
                Data dataVal = new Data(dia, mes, ano);

                produtoObj = new Produto(nome, preco, dataVal);
                System.out.println("Produto criado com sucesso!");

            } else if (opcao != 3) {
                System.out.println("Opção inválida");
            }
        }

        if (produtoObj != null) {
            Data dataVerificacao = new Data(20, 10, 2023);
            if (produtoObj.estaVencido(dataVerificacao)) {
                System.out.println("PRODUTO VENCIDO");
            } else {
                System.out.println("PRODUTO NÃO VENCIDO");
            }
        }

        if (lojaObj != null) {
            System.out.println(lojaObj);
        }

        sc.close();
    }
}
