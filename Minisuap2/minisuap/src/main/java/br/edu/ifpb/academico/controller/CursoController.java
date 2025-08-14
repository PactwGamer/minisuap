package br.edu.ifpb.academico.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.ifpb.academico.service.CursoService;
import br.edu.ifpb.entity.Curso;

@Controller
@RequestMapping("/curso")
public class CursoController {

	@Autowired
	protected CursoService cursoService;

	@GetMapping("/form")
	public String home(Model model) {
		model.addAttribute("curso", new Curso());
		return "cadastrarCurso";
	}

	@PostMapping("save")
	public String saveCurso(@ModelAttribute Curso curso, Model model) {
		if (cursoService.existsByCodigo(curso.getCodigo())) {
			model.addAttribute("mensagemErro", "Curso com código " + curso.getCodigo() + " já existe");
			return "cadastrarCurso";
		}
		cursoService.save(curso);
		model.addAttribute("mensagemSucesso", "Curso " + curso.getNome() + " salvo com sucesso");
		return home(model);
	}

	@GetMapping("/delete/{id}")
	public String deleteCurso(@PathVariable Long id, Model model) {
		try {
			Curso curso = cursoService.findById(id);
			cursoService.deleteById(id);
			model.addAttribute("cursos", cursoService.list());
			model.addAttribute("mensagemSucesso", "Curso " + curso.getNome() + " removido com sucesso");
			return "listarCurso";
		} catch (RuntimeException e) {
			model.addAttribute("mensagemErro", e.getMessage());
			model.addAttribute("cursos", cursoService.list());
			return "listarCurso";
		}
	}

	@GetMapping("/list")
	public String listarCursos(Model model) {
		model.addAttribute("cursos", cursoService.list());
		return "listarCurso";
	}

	@GetMapping("/edit/{id}")
	public String editarCurso(@PathVariable Long id, Model model) {
		Curso curso = cursoService.findById(id);
		model.addAttribute("curso", curso);
		return "editarCurso";
	}
	
	@PostMapping("/update")
    public String updateCurso(@ModelAttribute Curso curso, Model model) {
        cursoService.save(curso);
        model.addAttribute("mensagemSucesso", "Curso " + curso.getNome() + " atualizado com sucesso");
        model.addAttribute("cursos", cursoService.list());
        return "listarCurso";
    }
}