package br.edu.ifpb.daweb.iagoeantonio.projetodaweb.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Disciplina {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nome;
    private String professor;
    private String codigo;
    private String turno;

    public Disciplina() {
    }

    public Disciplina(String nome, String professor, String codigo, String turno) {
        this.nome = nome;
        this.professor = professor;
        this.codigo = codigo;
        this.turno = turno;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public String getProfessor() {
        return professor;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTurno() {
        return turno;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setProfessor(String professor) {
        this.professor = professor;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " Professor: " + professor + " Codigo: " + codigo + " Turno: " + turno;
    }
}