

import org.springframework.data.jpa.repository.JpaRepository;

import psii.senai.appescola.model.Aluno;

public class AlunoRepository {
public interface alunoRepository extends JpaRepository<Aluno, Long> {
}

public void save(psii.senai.appescola.controller.Aluno aluno) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'save'");
}

public Object findAll() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'findAll'");
}

}
 