package com.example.faculdade.entity;

public class AlunoTurma {
    private int matricula;
    private String nome;
    private double nota1;
    private double nota2;
    private double nota3;
    private double media;
    private boolean aprovado;

    public AlunoTurma(int matricula, String nome, double nota1, double nota2, double nota3) {
        this.matricula = matricula;
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
        this.media = (nota1 + nota2 + nota3) / 3;
        this.aprovado = this.media >= 6;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public double getNota1() {
        return nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public double getNota3() {
        return nota3;
    }

    public double getMedia() {
        return media;
    }

    public boolean isAprovado() {
        return aprovado;
    }
}