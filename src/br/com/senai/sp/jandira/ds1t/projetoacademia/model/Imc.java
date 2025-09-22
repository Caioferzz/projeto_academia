package br.com.senai.sp.jandira.ds1t.projetoacademia.model;

import java.util.Scanner;

public class Imc {
    String nomeDoAluno;
    double alturaDoAluno;
    double pesoDoAluno;
    double alturaXaltura;
    double imc;
    String condicaoFisicaDoAluno;

    public void receberDados(){
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o nome do aluno: ");
        nomeDoAluno = leitor.nextLine();

        System.out.print("Digite o peso: ");
        pesoDoAluno = leitor.nextDouble();

        System.out.print("Digite a altura: ");
        alturaDoAluno = leitor.nextDouble();

        calcularImc();
    }

    public void calcularImc(){
        alturaXaltura = alturaDoAluno * alturaXaltura;
        imc = pesoDoAluno / alturaXaltura;

        classficarCondicaoFisica();

    }

    public void classficarCondicaoFisica(){
        if (imc <= 18.5){
            condicaoFisicaDoAluno = "abaixo do peso";
        }
        else if( ){
            condicaoFisicaDoAluno = "peso ideal";
        }


    }

}
