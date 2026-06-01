package com.example.faculdade.entity; 

public class Aluno{
  String nome; 
  String endereco; 
  int matricula;
  String criado_em; 

  
  
  public Aluno(String nome, String endereco, int matricula , String criado_em){
    this.nome = nome; 
    this.endereco = endereco; 
    this.matricula = matricula; 
    this.criado_em = criado_em; 
  }

  public String getNome(){
    return this.nome; 
  }
  public String getEndereco(){
    return this.endereco; 
  }
  public int getMatricula(){
    return this.matricula; 
  }
  public String getCriado(){
    return this.criado_em; 
  }
  
  

}
