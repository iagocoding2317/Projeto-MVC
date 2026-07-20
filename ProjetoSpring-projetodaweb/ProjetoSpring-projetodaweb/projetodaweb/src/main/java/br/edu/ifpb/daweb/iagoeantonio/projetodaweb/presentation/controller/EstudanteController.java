package br.edu.ifpb.daweb.iagoeantonio.projetodaweb.presentation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.business.service.EstudanteService;
import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.entity.Estudante;

@RestController
@RequestMapping("/estudantes")
public class EstudanteController {

    @Autowired
    private EstudanteService estudanteService;

    @GetMapping
    public List<Estudante> listar() {
        return estudanteService.listarTodos();
    }

    @GetMapping("/{id}")
    public Estudante buscarPorId(@PathVariable Long id) {
        return estudanteService.buscarPorId(id);
    }

    @GetMapping("/matricula/{matricula}")
    public List<Estudante> buscarPorMatricula(@PathVariable String matricula) {
        return estudanteService.buscarPorMatricula(matricula);
    }

    @PostMapping
    public Estudante criar(@RequestBody Estudante estudante) {
        return estudanteService.salvar(estudante);
    }

    @PutMapping("/{id}")
    public Estudante atualizar(@PathVariable Long id, @RequestBody Estudante estudante) {
        return estudanteService.atualizar(id, estudante);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        estudanteService.deletar(id);
    }
}