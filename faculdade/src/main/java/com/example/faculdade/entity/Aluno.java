package com.example.faculdade.entity; 

public class Aluno{
  String nome; 
  String endereco; 
  int matricula;
  String[] materias; 
  double media; 
  String criado_em; 

  
  
  public Aluno(String nome, String endereco, int matricula, double media ,String[] materias , String criado_em){
    this.nome = nome; 
    this.endereco = endereco; 
    this.matricula = matricula; 
    this.media = media; 
    this.materias = materias; 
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

  public String[] getMaterias(){
    return this.materias; 
  }
  public double getMedia(){
    return this.media; 
  }
  
  

}
