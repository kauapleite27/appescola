package psii.senai.appescola.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

public class Aluno {
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
    
        private String nome;
        private String matricula;
        private String curso;
        private Integer idade;
    
        // Crie aqui automaticamente os Getters e Setters

}
