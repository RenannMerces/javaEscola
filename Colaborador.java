package escola;

import java.util.Scanner;

public class Colaborador extends Pessoa {
      //*------------------ Atributos----------------*//
    int codigoCarreira;
    double salario;

    //* ------------------ Getters e Setters--------------- *//
    public int getCodigoCarreira() {
        return codigoCarreira;
    }

    public void setCodigoCarreira(int cc) {
        if (cc >= 0) {
            codigoCarreira = cc;
        }
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double sal) {
        if (sal >= 0) {
            salario = sal;
        }
    }

   //* -------------- Construtores ----------------- *//
    public Colaborador() {
        super();
    }

    public Colaborador(String matricula, String nome) {
        super(matricula, nome);
    }

    public Colaborador(String nome, int idade) {
        super(nome, idade);
    }

    public Colaborador(String nome, int idade, double salario) {
        super(nome, idade);
        setSalario(salario);
    }

    public Colaborador(String matricula, String nome, int codigoCarreira, double salario) {
        super(matricula, nome);
        setCodigoCarreira(codigoCarreira);
        setSalario(salario);
    }

    public Colaborador(String matricula, String nome, String celular, int idade) {
        super(matricula, nome, celular, idade);
    }

    public Colaborador(String matricula, String nome, String celular, int idade,
        int codigoCarreira, double salario) {
        super(matricula, nome, celular, idade);
        setCodigoCarreira(codigoCarreira);
        setSalario(salario);
    }

    //* ----------------- Métodos ------------------ *//
    public void cadastrar(String matricula, String nome, String celular, int idade,
        int codigoCarreira, double salario) {
        // Reaproveitamento do método cadastrar da superclasse.
        super.cadastrar(matricula, nome, celular, idade);
        setCodigoCarreira(codigoCarreira);
        setSalario(salario);
    }

    public void imprimir() {
        // Reaproveitamento do método imprimir da superclasse.
        super.imprimir();
        System.out.println("Código Carreira: " + getCodigoCarreira());
        System.out.println("Salário        : " + getSalario());
    }

    public void entrada() {
        Scanner ent = new Scanner(System.in);

        // Reaproveitamento do método entrada da superclasse.
        super.entrada();

        System.out.print("Código Carreira: ");
        setCodigoCarreira(Integer.parseInt(ent.nextLine()));

        System.out.print("Salário        : ");
        setSalario(Double.parseDouble(ent.nextLine()));

        // Não fechar o Scanner aqui para não fechar System.in
    }
}
