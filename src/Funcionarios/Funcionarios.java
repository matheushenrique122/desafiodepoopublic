package Funcionarios;

public class Funcionarios {

    public String nome;
    public int idade;
    public double[] salarios;

    public void imprimir() {
        System.out.println(this.nome);
        System.out.println(this.idade);

        if (salarios == null){
            return;
        }

        for (double salario : salarios) {
            System.out.print(salario + " ");
        }
    }

    public void imprimeMediaSalarial(){

        if (salarios == null){
            return;
        }

        double media = 0;
        for (double salario: salarios){
            media += salario;
        }
        media /= salarios.length;
        System.out.println("\nMedia salarial : " +  media);
    }
}
