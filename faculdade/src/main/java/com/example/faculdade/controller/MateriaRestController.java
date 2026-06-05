package com.example.faculdade.controller;

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.faculdade.dao.MateriasDao;
import com.example.faculdade.dto.MateriaDTO;
import com.example.faculdade.entity.Materia;

@RestController
public class MateriaRestController {

    @Autowired
    private MateriasDao materiasDao;

    @GetMapping("api/materias")
    public List<Materia> getMaterias() {
        return Arrays.asList(materiasDao.consultarMaterias());
    }

    @GetMapping("api/materias/{codigo}")
    public Materia getMateriaPorCodigo(@PathVariable int codigo) {
        return materiasDao.consultarMateriaPorCodigo(codigo);
    }

    @PostMapping("api/materias")
    public String insertMateria(@RequestBody MateriaDTO materiaDTO) {
        materiasDao.adicionarMateria(materiaDTO.getNome(), materiaDTO.getEmenta());
        return "Materia cadastrada com sucesso!";
    }
}