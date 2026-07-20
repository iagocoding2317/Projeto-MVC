package br.edu.ifpb.daweb.iagoeantonio.projetodaweb.business.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.entity.Disciplina;
import br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.repository.DisciplinaRepository;

@Service
public class DisciplinaService {

    @Autowired
    private DisciplinaRepository disciplinaRepository;

    public List<Disciplina> listarTodas() {
        return disciplinaRepository.findAll();
    }

    public Disciplina buscarPorId(Long id) {
        return disciplinaRepository.findById(id).orElse(null);
    }

    public List<Disciplina> buscarPorCodigo(String codigo) {
        return disciplinaRepository.findByCodigo(codigo);
    }

    public List<Disciplina> buscarPorNome(String nome) {
        return disciplinaRepository.findByNome(nome);
    }

    public Disciplina salvar(Disciplina disciplina) {
        return disciplinaRepository.save(disciplina);
    }

    public Disciplina atualizar(Long id, Disciplina dados) {
        Disciplina existente = disciplinaRepository.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        existente.setNome(dados.getNome());
        existente.setProfessor(dados.getProfessor());
        existente.setCodigo(dados.getCodigo());
        existente.setTurno(dados.getTurno());
        return disciplinaRepository.save(existente);
    }

    public void deletar(Long id) {
        disciplinaRepository.deleteById(id);
    }
}