package Questao3;

public class Main {
    public static void main(String[] args) {

        Funcionario dev = new Desenvolvedor(3000);
        Funcionario suporte = new Suporte(3000);

        System.out.println("Salário final do Desenvolvedor: " + dev.calcularSalarioFinal());
        System.out.println("Salário final do Suporte: " + suporte.calcularSalarioFinal());
    }
}
