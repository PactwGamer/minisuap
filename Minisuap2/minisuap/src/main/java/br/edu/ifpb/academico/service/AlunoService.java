package br.edu.ifpb.academico.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifpb.academico.repository.AlunoRepository;
import br.edu.ifpb.entity.Aluno;

@Service
public class AlunoService {
	
	@Autowired
	protected AlunoRepository alunoRepository;
	
	public Aluno save(Aluno a) {
		return alunoRepository.save(a);
	}
	
	public List<Aluno> list() {
		return alunoRepository.findAll();
	}
	
	public Aluno findById(Long id) {
		return alunoRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
	}
	
	public void deleteById(Long id) {
		if(!alunoRepository.existsById(id)) {
			throw new RuntimeException("Aluno não encontrado");
		}
		alunoRepository.deleteById(id);
	}
	
	public boolean existsByMatricula(String matricula) {
		return alunoRepository.existsByMatricula(matricula);
    }

}