package com.escola.api;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class AlunoService {

    private final AlunoRepository repository;

    public List<Aluno> buscarAluno(){
        return repository.findAll();
    }

    public Aluno salvar(Aluno aluno){
        return repository.save(aluno);
    }

    public void deletarAluno(Long id){
        repository.deleteById(id);
    }

    public Aluno buscarAlunoById(Long id){
        return repository.findById(id).orElse(null);
    }

    
    
}
