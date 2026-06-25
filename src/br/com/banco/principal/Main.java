package br.com.banco.principal;

import br.com.banco.modulos.ContaUsuario;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ContaUsuario conta = new ContaUsuario("Wedley de Sousa Barbosa", "Corrente", 2000);
        int op = 0;

        while(op != 4){
            conta.exibirInformacoes();
            System.out.println("\n1 - Consultar Saldos");
            System.out.println("2 - Receber valor");
            System.out.println("3 - Transferir valor");
            System.out.println("4 - Sair");
            op = input.nextInt();
            if(op == 1){
                System.out.println("\nO saldo atual: " + conta.getSaldo());
            } else if (op == 2) {
                System.out.println("\nQuanto a ser recebido:");
                double receber  = input.nextDouble();
                receber += conta.getSaldo();
                conta.setSaldo(receber);
                System.out.println("\nTransferencia recebida!");
            } else if (op == 3) {
                System.out.println("\nQuanto a ser transferido");
                double transferir = input.nextDouble();
                if(transferir > conta.getSaldo()){
                    System.out.println("Erro! Saldo insuficiente para transferencia!");
                } else {
                    transferir -= conta.getSaldo();
                    conta.setSaldo(transferir);
                    System.out.println("Transferencia concluida!");
                }
            } else {
                System.out.println("Saindo...");
            }
        }
    }
}
