package com.example.faculdade.controller;  
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.faculdade.dao.AlunosDao;
import java.util.List;
import java.util.Arrays;
import com.example.faculdade.entity.Aluno;
import com.example.faculdade.dto.AlunoDTO;
import org.springframework.web.bind.annotation.PathVariable;

@RestController 
public class AlunoRestController{

  @Autowired
   private AlunosDao alunosDao;   

  @GetMapping("api/alunos")
  public List<Aluno> getAlunos(){
    List<Aluno> alunosList = Arrays.asList(alunosDao.consultarAlunos()); 

    return alunosList; 
  }

  @PostMapping("api/alunos")
  public String insertAluno(@RequestBody AlunoDTO alunoDTO){

    String nome = alunoDTO.getNome();
    String endereco = alunoDTO.getEndereco(); 
    
    alunosDao.adicionarAluno(nome, endereco); 

    return "Aluno recebido";
  }

  @GetMapping("api/alunos/{matricula}")
  public Aluno getAlunoPorMatricula(@PathVariable int matricula) {
      return alunosDao.consultarAlunoPorMatricula(matricula);
  }
}



