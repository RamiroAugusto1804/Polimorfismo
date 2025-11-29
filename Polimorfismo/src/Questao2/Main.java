package Questao2;
public class Main {
    public static void main(String[] args) {

        Funcionario[] listaDePagamento = new Funcionario[3];

        listaDePagamento[0] = new Gerente("João", "111.111.111-11");
        listaDePagamento[1] = new Programador("Maria", "222.222.222-22");
        listaDePagamento[2] = new Gerente("Ana", "333.333.333-33");

        for (Funcionario f : listaDePagamento) {
            System.out.println("Funcionário: " + f.nome + " | Salário: " + f.calcularSalario());
        }
    }
}
