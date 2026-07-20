package br.edu.ifpb.daweb.iagoeantonio.projetodaweb.business.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.entity.Estudante;
import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.repository.EstudanteRepository;

@Service
public class EstudanteService {

    @Autowired
    private EstudanteRepository estudanteRepository;

    public List<Estudante> listarTodos() {
        return estudanteRepository.findAll();
    }

    public Estudante buscarPorId(Long id) {
        return estudanteRepository.findById(id).orElse(null);
    }

    public List<Estudante> buscarPorMatricula(String matricula) {
        return estudanteRepository.findByMatricula(matricula);
    }

    public List<Estudante> buscarPorNome(String nome) {
        return estudanteRepository.findByNome(nome);
    }

    public Estudante salvar(Estudante estudante) {
        return estudanteRepository.save(estudante);
    }

    public Estudante atualizar(Long id, Estudante dados) {
        Estudante existente = estudanteRepository.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        existente.setNome(dados.getNome());
        existente.setMatricula(dados.getMatricula());
        existente.setCurso(dados.getCurso());
        existente.setPeriodo(dados.getPeriodo());
        existente.setIdade(dados.getIdade());
        return estudanteRepository.save(existente);
    }

    public void deletar(Long id) {
        estudanteRepository.deleteById(id);
    }
}