package br.com.banco.modulos;

public class ContaUsuario {
    private String titular;
    private String conta;
    private double saldo;

    public ContaUsuario(String titular, String conta, double saldo) {
        this.titular = titular;
        this.conta = conta;
        this.saldo = saldo;
    }

    public void exibirInformacoes(){
        System.out.println("\n****************************");
        System.out.println("Nome do titular: " + this.titular);
        System.out.println("Conta: " + this.conta);
        System.out.println("Saldo: " + this.saldo);
        System.out.println("****************************");
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
