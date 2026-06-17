//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Digite o salário do funcionário: ");
//        double salario = sc.nextDouble();
//
//        System.out.print("Digite o valor da parcela: ");
//        double parcela = sc.nextDouble();
//
//        double tercoSalario = salario * 0.30;
//
//        if (parcela > tercoSalario) {
//            System.out.println("Empréstimo Negado");
//        } else {
//            System.out.println("Empréstimo Aprovado");
//        }
//
//        sc.close();
//    }
//}

//Atividade 2//
//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Quantidade em estoque: ");
//        int estoque = sc.nextInt();
//
//        System.out.print("Quantidade desejada pelo cliente: ");
//        int quantidadeDesejada = sc.nextInt();
//
//        if (quantidadeDesejada > estoque) {
//            System.out.println("Venda Bloqueada: Estoque Insuficiente");
//        } else {
//            int estoqueRestante = estoque - quantidadeDesejada;
//
//            System.out.println("Venda Aprovada");
//            System.out.println("Estoque restante: " + estoqueRestante);
//        }
//
//        sc.close();
//    }
//}

//Atividade 03//
//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Digite o valor total das compras no ano: R$ ");
//        double faturamento = sc.nextDouble();
//
//        if (faturamento < 1000) {
//            System.out.println("Cliente Bronze");
//        } else if (faturamento < 5000) {
//            System.out.println("Cliente Prata");
//        } else {
//            System.out.println("Cliente Ouro");
//        }
//
//        sc.close();
//    }
//}

//Atividade 04//

//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Digite o salário: R$ ");
//        double salario = sc.nextDouble();
//
//        double imposto;
//
//        if (salario <= 2000) {
//            imposto = 0;
//            System.out.println("Isento");
//        } else if (salario <= 4000) {
//            imposto = salario * 0.10;
//        } else {
//            imposto = salario * 0.20;
//        }
//
//        double salarioLiquido = salario - imposto;
//
//        System.out.println("Imposto: R$ " + imposto);
//        System.out.println("Salário líquido: R$ " + salarioLiquido);
//
//        sc.close();
//    }
//}

//Atividade 5
//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Digite o valor da compra: R$ ");
//        double valorCompra = sc.nextDouble();
//
//        System.out.print("Tipo de cliente (1 = Novo, 2 = Antigo): ");
//        int tipoCliente = sc.nextInt();
//
//        double valorFinal;
//
//        if (valorCompra > 500 || tipoCliente == 1) {
//            valorFinal = valorCompra * 0.85; // desconto de 15%
//        } else {
//            valorFinal = valorCompra;
//        }
//
//        System.out.println("Valor final a pagar: R$ " + valorFinal);
//
//        sc.close();
//    }
//}

//Atividade 06
//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Digite a Nota Técnica (0 a 10): ");
//        double notaTecnica = sc.nextDouble();
//
//        System.out.print("Digite a Nota de Comportamento (0 a 10): ");
//        double notaComportamento = sc.nextDouble();
//
//        if (notaTecnica >= 7 &&notaComportamento >= 8) {
//            System.out.println("Promovido");
//        } else {
//            System.out.println("Não atende aos critérios para promoção no momento");
//        }
//
//        sc.close();
//    }
//}

//Atividade 07
//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("===== MENU =====");
//        System.out.println("[1] Falar com Financeiro");
//        System.out.println("[2] Falar com Suporte");
//        System.out.println("[3] Falar com Comercial");
//        System.out.println("[4] Encerrar");
//        System.out.print("Escolha uma opção: ");
//
//        int opcao = sc.nextInt();
//
//        switch (opcao) {
//            case 1:
//                System.out.println("Você será atendido pelo setor Financeiro.");
//                break;
//
//            case 2:
//                System.out.println("Você será atendido pelo Suporte.");
//                break;
//
//            case 3:
//                System.out.println("Você será atendido pelo Comercial.");
//                break;
//
//            case 4:
//                System.out.println("Encerrando atendimento. Até logo!");
//                break;
//
//            default:
//                System.out.println("Opção inválida! Tente novamente.");
//
//                sc.close();
//        }
//
//    }
//}

//Atividade 08
//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Digite o valor do produto: R$ ");
//        double valorProduto = sc.nextDouble();
//
//        System.out.println("Regiões:");
//        System.out.println("[1] Sul");
//        System.out.println("[2] Sudeste");
//        System.out.println("[3] Centro-Oeste");
//        System.out.print("Digite o código da região: ");
//
//        int regiao = sc.nextInt();
//
//        double frete = 0;
//
//        switch (regiao) {
//            case 1:
//                frete = valorProduto * 0.10;
//                break;
//
//            case 2:
//                frete = valorProduto * 0.12;
//                break;
//
//            case 3:
//                frete = valorProduto * 0.15;
//                break;
//
//            default:
//                System.out.println("Região inválida!");
//                return; // encerra o programa
//        }
//
//        double total = valorProduto + frete;
//
//        System.out.println("Valor do frete: R$ " + frete);
//        System.out.println("Total da nota: R$ " + total);
//
//        sc.close();
//    }
//}

//Atividade 09
//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Valor do veículo: R$ ");
//        double valorVeiculo = sc.nextDouble();
//
//        System.out.print("Valor da entrada: R$ ");
//        double entrada = sc.nextDouble();
//
//        System.out.print("Quantidade de parcelas (12, 24 ou 36): ");
//        int parcelas = sc.nextInt();
//
//        double entradaMinima = valorVeiculo * 0.20;
//
//        if (entrada < entradaMinima) {
//            System.out.println("Entrada insuficiente");
//            sc.close();
//            return;
//        }
//
//        double valorFinanciado = valorVeiculo - entrada;
//        double totalComJuros = 0;
//
//        switch (parcelas) {
//            case 12:
//                totalComJuros = valorFinanciado;
//                break;
//
//            case 24:
//                totalComJuros = valorFinanciado * 1.10;
//                break;
//
//            case 36:
//                totalComJuros = valorFinanciado * 1.15;
//                break;
//
//            default:
//                System.out.println("Quantidade de parcelas inválida");
//                sc.close();
//                return;
//        }
//
//        double valorParcela = totalComJuros / parcelas;
//
//        System.out.println("Valor financiado: R$ " + valorFinanciado);
//        System.out.println("Total com juros: R$ " + totalComJuros);
//        System.out.println("Valor da parcela: R$ " + valorParcela);
//
//        sc.close();
//    }
//}

//Atividade 10

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Estados:");
        System.out.println("[1] SP");
        System.out.println("[2] RJ");
        System.out.println("[3] MG");

        System.out.print("Digite o estado de destino: ");
        int estado = sc.nextInt();

        System.out.println("Categorias:");
        System.out.println("[1] Essencial");
        System.out.println("[2] Supérfluo");

        System.out.print("Digite a categoria do produto: ");
        int categoria = sc.nextInt();

        double imposto = 0;

        switch (estado) {
            System.out.println();
        }
    }
}