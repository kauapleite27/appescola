package psii.senai.appescola.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import psii.senai.appescola.model.Aluno;


public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}
