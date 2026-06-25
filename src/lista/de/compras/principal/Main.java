package lista.de.compras.principal;

import lista.de.compras.modulos.Menu;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Menu menu = new Menu();
        int opcao;
        do {
            menu.exibirMenu();
            opcao = input.nextInt();
            switch (opcao) {
                case 1:
                    menu.adicionarCompra();
                    break;
                case 2:
                    menu.removerCompra();
                    break;
                case 3:
                    menu.mostrarLista();
                    break;
                default:
                    menu.sair();
                    break;
            }
        }while (opcao != 4);
    }
}