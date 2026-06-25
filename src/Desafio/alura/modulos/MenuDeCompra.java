package Desafio.alura.modulos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuDeCompra {
    private double cartaoCredito;
    private String descricaoProduto;
    private double valorCompra;


    Scanner input = new Scanner(System.in);
    List<MenuDeCompra> compra = new ArrayList<>();

    public MenuDeCompra(double cartaoCredito, String descricaoProduto, double valorCompra) {
        this.cartaoCredito = cartaoCredito;
        this.descricaoProduto = descricaoProduto;
        this.valorCompra = valorCompra;
    }

    public MenuDeCompra() {
    }


    public void exibirMenu() {
        int op = 1;

        System.out.println("Digite o limite do cartão:");
        this.cartaoCredito = input.nextDouble();
        input.nextLine();
        /// 1000

        do {
            switch (op) {
                case 1:
                    System.out.println("Digite a descrição da compra:");
                    descricaoProduto = input.nextLine();
                    /// sapato

                    System.out.println("Digite o valor da compra:");
                    valorCompra = input.nextDouble();
                    input.nextLine();
                    /// 100

                    if (getCartaoCredito() >= valorCompra) {
                        double novoSaldo = getCartaoCredito() - valorCompra;
                        setCartaoCredito(novoSaldo);

                        compra.add(new MenuDeCompra(cartaoCredito, descricaoProduto, valorCompra));
                        System.out.println("Compra realizada com sucesso!");
                        System.out.println("Saldo restante R$" + getCartaoCredito());
                    } else {
                        System.out.println("Saldo insuficiente!");
                        System.out.println("Saldo restante R$" + getCartaoCredito());
                        System.out.println("Valor da compra R$" + valorCompra);
                    }

                    comprasRealizadas();

                    System.out.println("Digite 0 para sair ou 1 para continuar!");
                    op = input.nextInt();
                    input.nextLine();
                    break;

                    case 0:
                        System.out.println("Saindo...");
                        System.out.println("Total de compras: " + compra.size());
                        break;

                        default:
                            System.out.println("Opcão invalida!");
                            op = 1;
                            break;
            }
        } while (op != 0);
    }

    public void comprasRealizadas() {
        if (compra.isEmpty()) {
            System.out.println("Nenhuma compra realizada!");
            return;
        }

        System.out.println("********************");
        System.out.println("Compras realizadas:");
        System.out.println();

        for (MenuDeCompra item : compra) {
            System.out.println("Produto: " + item.getDescricaoProduto() + "\n" +
            "| Valor R$ " + getValorCompra());
        }
    }


    public double getCartaoCredito() {
        return cartaoCredito;
    }

    public String getDescricaoProduto() {
        return descricaoProduto;
    }

    public double getValorCompra() {
        return valorCompra;
    }

    public void setCartaoCredito(double cartaoCredito) {
        this.cartaoCredito = cartaoCredito;
    }

    public void setValorCompra(double valorCompra) {
        this.valorCompra = valorCompra;
    }
}
