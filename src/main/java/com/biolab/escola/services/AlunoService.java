package com.biolab.escola.services;

import com.biolab.escola.DTOs.AlunoDTO;
import com.biolab.escola.entities.Aluno;
import com.biolab.escola.repositories.AlunoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {
    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public String cadAluno(AlunoDTO dto){
        Aluno a = new Aluno();
        a.setNome(dto.getNome());
        a.setEmail(dto.getEmail());
        a.setRa(dto.getRa());
        alunoRepository.save(a);
        return "Aluno cadastrado com sucesso";
    }

    public List<AlunoDTO> mostrarAlunos(){
        return alunoRepository.findAll().stream().map(aluno -> new AlunoDTO(aluno.getId(), aluno.getNome(), aluno.getEmail(), aluno.getRa())).toList();
    }

    public AlunoDTO buscarPorId(long id){
        Aluno aluno = alunoRepository.findById(id).orElseThrow();
        return new AlunoDTO(aluno.getId(), aluno.getNome(), aluno.getEmail(), aluno.getRa());
    }

    public String delAluno (long id){
        Optional<Aluno> aluno = alunoRepository.findById(id);
        if (aluno.isEmpty()){
            return "Aluno não encontrado";
        } else {
            alunoRepository.deleteById(id);
            return "Aluno deletado com sucesso";
        }
    }

    public String editarAluno(long id, AlunoDTO dto){
        Aluno editarAluno = alunoRepository.findById(id).orElseThrow();

        if (dto.getNome() != null) {
            editarAluno.setNome(dto.getNome());
        }
        if (dto.getEmail() != null) {
            editarAluno.setEmail(dto.getEmail());
        }
        if (dto.getRa() != null) {
            editarAluno.setRa(dto.getRa());
        }

        alunoRepository.save(editarAluno);
        return "Informações alteradas com sucesso";
    }
}
