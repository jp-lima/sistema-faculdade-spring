package com.example.faculdade.entity;

public class Turma {
    private int codigo;
    private String nome;
    private AlunoTurma[] alunos;

    public Turma(int codigo, String nome, AlunoTurma[] alunos) {
        this.codigo = codigo;
        this.nome = nome;
        this.alunos = alunos;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public AlunoTurma[] getAlunos() {
        return alunos;
    }
}