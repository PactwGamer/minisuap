package br.edu.ifpb.academico.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.ifpb.academico.service.DisciplinaService;
import br.edu.ifpb.entity.Disciplina;

@Controller
@RequestMapping("/disciplina")
public class DisciplinaController {

	@Autowired
	protected DisciplinaService disciplinaService;

	@GetMapping("/form")
	public String home(Model model) {
		model.addAttribute("disciplina", new Disciplina());
		return "cadastrarDisciplina";
	}

	@PostMapping("save")
	public String saveDisciplina(@ModelAttribute Disciplina disciplina, Model model) {
		if (disciplinaService.existsByCodigo(disciplina.getCodigo())) {
			model.addAttribute("mensagemErro", "Disciplina com código " + disciplina.getCodigo() + " já existe");
			return "cadastrarDisciplina";
		}
		disciplinaService.save(disciplina);
		model.addAttribute("mensagemSucesso", "Disciplina " + disciplina.getNome() + " salva com sucesso");
		return home(model);
	}

	@GetMapping("/delete/{id}")
	public String deleteDisciplina(@PathVariable Long id, Model model) {
		try {
			Disciplina disciplina = disciplinaService.findById(id);
			disciplinaService.deleteById(id);
			model.addAttribute("disciplinas", disciplinaService.list());
			model.addAttribute("mensagemSucesso", "Disciplina " + disciplina.getNome() + " removida com sucesso");
			return "listarDisciplina";
		} catch (RuntimeException e) {
			model.addAttribute("mensagemErro", e.getMessage());
			model.addAttribute("disciplinas", disciplinaService.list());
			return "listarDisciplina";
		}
	}

	@GetMapping("/list")
	public String listarDisciplinas(Model model) {
		model.addAttribute("disciplinas", disciplinaService.list());
		return "listarDisciplina";
	}

	@GetMapping("/edit/{id}")
	public String editDisciplina(@PathVariable Long id, Model model) {
		Disciplina disciplina = disciplinaService.findById(id);
		model.addAttribute("disciplina", disciplina);
		return "editarDisciplina";
	}
	
	@PostMapping("/update")
    public String updateDisciplina(@ModelAttribute Disciplina disciplina, Model model) {
        disciplinaService.save(disciplina);
        model.addAttribute("mensagemSucesso", "Disciplina " + disciplina.getNome() + " atualizado com sucesso");
        model.addAttribute("disciplinas", disciplinaService.list());
        return "listarDisciplina";
    }
}