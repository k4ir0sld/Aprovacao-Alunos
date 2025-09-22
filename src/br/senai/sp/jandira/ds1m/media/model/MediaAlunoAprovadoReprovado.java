package br.senai.sp.jandira.ds1m.media.model;

import java.sql.SQLOutput;
import java.util.Scanner;

public class MediaAlunoAprovadoReprovado {

    String nomeDoAluno;
    double primeiraNota;
    double segundaNota;
    double terceiraNota;
    double quartaNota;
    double resultadoMedia;
    String resultadoAprovacaoAluno;
    double respostaParaRepetirMedia;

    public void obterDados(){
        Scanner leitor = new Scanner(System.in);
        System.out.println("*** CÁLCULO DE MÉDIA ESCOLAR ***");
        System.out.println("----------------------------------------------------");

        System.out.print("Digite o nome do aluno: ");
        nomeDoAluno = leitor.nextLine();

        System.out.print("Digite a primeira nota: ");
        primeiraNota = leitor.nextDouble();

        System.out.print("Digite a segunda nota: ");
        segundaNota = leitor.nextDouble();

        System.out.print("Digite a terceira nota: ");
        terceiraNota = leitor.nextDouble();

        System.out.print("Digite a quarta nota: ");
        quartaNota = leitor.nextDouble();

        System.out.println("----------------------------------------------------");

        calcularMedia();
    }

    public void calcularMedia(){

        resultadoMedia = (primeiraNota + segundaNota + terceiraNota + quartaNota ) / 4;

        aprovacaoOuReprovacaoAluno();
    }

    public void aprovacaoOuReprovacaoAluno(){

        if (resultadoMedia >= 5 ){
            resultadoAprovacaoAluno = "Aprovado";
        }

        else{
            resultadoAprovacaoAluno = "Reprovado";
        }

        exibirResultados();
    }

    public void exibirResultados(){
        System.out.println("Média do aluno: " + resultadoMedia);
        System.out.println("Resultado: O(a) aluno(a) " + nomeDoAluno + " está " + resultadoAprovacaoAluno + "(a)!" );

        calcularOutraMedia();
    }

    public void calcularOutraMedia(){
        Scanner resposta = new Scanner(System.in);
        System.out.println("Calcular a média de outro aluno? ");
        System.out.print("Digite 1 para sim e 0 para sair: ");
        respostaParaRepetirMedia = resposta.nextDouble();

        if (respostaParaRepetirMedia == 1) {
            obterDados();
        }
        else {
            System.out.println("Programa Encerrado");
        }

    }






}
