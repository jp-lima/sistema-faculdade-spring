package com.example.faculdade.entity;

public class Materia {
    private int codigo;
    private String nome;
    private String ementa;

    public Materia(int codigo, String nome, String ementa) {
        this.codigo = codigo;
        this.nome = nome;
        this.ementa = ementa;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getEmenta() {
        return ementa;
    }
}