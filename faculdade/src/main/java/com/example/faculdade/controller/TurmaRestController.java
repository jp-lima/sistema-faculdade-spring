package com.example.faculdade.controller;

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.faculdade.dao.TurmasDao;
import com.example.faculdade.dto.TurmaDTO;
import com.example.faculdade.entity.Turma;
import org.springframework.web.bind.annotation.PutMapping;
import com.example.faculdade.dto.NotasDTO;

@RestController
public class TurmaRestController {

    @Autowired
    private TurmasDao turmasDao;

    @GetMapping("api/turmas")
    public List<Turma> getTurmas() {
        return Arrays.asList(turmasDao.consultarTurmas());
    }

    @GetMapping("api/turmas/{codigo}")
    public Turma getTurmaPorCodigo(@PathVariable int codigo) {
        return turmasDao.consultarTurmaPorCodigo(codigo);
    }

    @PostMapping("api/turmas")
    public String insertTurma(@RequestBody TurmaDTO turmaDTO) {
        turmasDao.adicionarTurma(turmaDTO.getNome());
        return "Turma cadastrada com sucesso!";
    }
    
    @PostMapping("api/turmas/{codigo}/alunos/{matricula}")
    public String matricularAluno(@PathVariable int codigo, @PathVariable int matricula) {
        turmasDao.matricularAluno(codigo, matricula);
        return "Aluno matriculado com sucesso!";
    }
    
    @PutMapping("api/turmas/{codigo}/alunos/{matricula}/notas")
    public String lancarNotas(@PathVariable int codigo, @PathVariable int matricula, @RequestBody NotasDTO notasDTO) {
        turmasDao.lancarNotas(codigo, matricula, notasDTO.getNota1(), notasDTO.getNota2(), notasDTO.getNota3());
        return "Notas lançadas com sucesso!";
    }
}