package Main;

import Funcionarios.Funcionarios;

import java.util.Scanner;

public class Funcionariosteste01 {
    public static void main(String[] args) {

        Funcionarios funcionarios = new Funcionarios();
        Scanner teclado = new Scanner(System.in);

        System.out.println(" Digite o seu nome: ");
        funcionarios.nome = teclado.next();

        System.out.println(" Digite sua idade: ");
        funcionarios.idade = teclado.nextInt();

        funcionarios.salarios = new double[3];

        System.out.println(" Digite seus 3 salarios: ");

        for (int i = 0; i < funcionarios.salarios.length; i++){
            System.out.println(" Salario  " + i);
            funcionarios.salarios[i] = teclado.nextDouble();
        }

        funcionarios.imprimir();
        funcionarios.imprimeMediaSalarial();

    }
}