package lista.de.compras.modulos;

import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    private String text;
    Scanner input = new Scanner(System.in);
    ArrayList<String> compras = new ArrayList<>();


    public void exibirMenu(){
        System.out.println("\n---- LISTA DE COMPRAS ----");
        System.out.println("1 - Adicionar compra");
        System.out.println("2 - Remover compra");
        System.out.println("3 - mostrar Lista de compras");
        System.out.println("4 - Sair");
    }

    public void adicionarCompra(){
        String opcao;
        do {
            System.out.println("\nO que deseja adicionar a compra?");
            String compra = input.nextLine();
            compras.add(compra);

            System.out.println("Quer adicionar mais?");
            opcao = input.nextLine();

        }while(!opcao.equals("n"));
        System.out.println("Voltando ao menu...");
    }



    public void removerCompra(){
        String opcao;
        do {
            System.out.println("\nO que deseja remover da lista de compra?");
            String remover = input.nextLine();

            boolean conseguiu = compras.remove(remover);

            if (conseguiu) {
                System.out.println(remover + " Removido com sucesso!");
            } else {
                System.out.println("Item não encontrado!");
            }

            System.out.println("Quer remover mais?");
            opcao = input.nextLine();
        }while (!opcao.equals("n"));
        System.out.println("Voltando ao menu...");
    }




    public void mostrarLista(){
        System.out.println("\nLista de compras: " + this.compras);
    }

    public void sair(){
        System.out.println("\nSaindo...");
    }
}
