package br.edu.ifpb.academico.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.ifpb.entity.Curso;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
	boolean existsByCodigo(String codigo);
}