package escola;

import java.util.Scanner;

public class Funcionario extends Colaborador {
    String funcao;

    // Getter e Setter
    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String fun) {
        if (!fun.isEmpty()) {
            funcao = fun;
        }
    }

    // Construtores
    public Funcionario() {
        super();
    }

    public Funcionario(String nome, int idade, double salario, String funcao) {
        super(nome, idade, salario);
        setFuncao(funcao);
    }

    public Funcionario(String nome, int idade) {
        super(nome, idade);
    }

    public Funcionario(String matricula, String nome, int codigoCarreira,
        double salario, String funcao) {
        super(matricula, nome, codigoCarreira, salario);
        setFuncao(funcao);
    }

    public Funcionario(String matricula, String nome, String celular, int idade,
        int codigoCarreira, double salario, String funcao) {
        super(matricula, nome, celular, idade, codigoCarreira, salario);
        setFuncao(funcao);
    }

    public Funcionario(String matricula, String nome, String celular, int idade) {
        super(matricula, nome, celular, idade);
    }

    public Funcionario(String matricula, String nome, String funcao) {
        super(matricula, nome);
        setFuncao(funcao);
    }

    // Métodos
    public void cadastrar(String matricula, String nome, String celular, int idade,
        int codigoCarreira, double salario, String funcao) {
        super.cadastrar(matricula, nome, celular, idade, codigoCarreira, salario);
        setFuncao(funcao);
    }

    @Override
    public void imprimir() {
        // Reaproveitamento do método imprimir da superclasse.
        super.imprimir();
        System.out.println("Função         : " + getFuncao());
    }

    @Override
    public void entrada() {
        Scanner ent = new Scanner(System.in);

        // Reaproveitamento do método entrada da superclasse.
        super.entrada();

        System.out.print("Função         : ");
        setFuncao(ent.nextLine());

        // Não fechar o Scanner (para não fechar System.in)
    }
}
