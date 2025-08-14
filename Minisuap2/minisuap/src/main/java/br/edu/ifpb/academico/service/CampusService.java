package br.edu.ifpb.academico.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifpb.academico.repository.CampusRepository;
import br.edu.ifpb.entity.Campus;

@Service
public class CampusService {
	
	@Autowired
	protected CampusRepository campusRepository;

	public Campus save(Campus campus) {
		return campusRepository.save(campus);
	}

	public List<Campus> list() {
		return campusRepository.findAll();
	}

	public Campus findById(Long id) {
		return campusRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Campus não encontrado"));
	}

	public void deleteById(Long id) {
		if (!campusRepository.existsById(id)) {
			throw new RuntimeException("Campus não encontrado");
		}
		campusRepository.deleteById(id);
	}
}