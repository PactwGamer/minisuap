package br.edu.ifpb.academico.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.ifpb.academico.service.AlunoService;
import br.edu.ifpb.entity.Aluno;

@Controller
@RequestMapping("/aluno")
public class AlunoController {

	@Autowired
	protected AlunoService alunoService;

	@GetMapping("/form")
	public String home(Model model) {
		model.addAttribute("aluno", new Aluno());
		return "cadastrarAluno";
	}

	@PostMapping("save")
	public String saveAluno(@ModelAttribute Aluno aluno, Model model) {
		if (alunoService.existsByMatricula(aluno.getMatricula())) {
			model.addAttribute("mensagemErro", "Aluno com matrícula " + aluno.getMatricula() + " já existe");
			return "cadastrarAluno";
		}
		alunoService.save(aluno);
		model.addAttribute("mensagemSucesso", "Aluno " + aluno.getNome() + " salvo com sucesso");
		return home(model);
	}

	@GetMapping("/delete/{id}")
	public String deleteAluno(@PathVariable Long id, Model model) {
		try {
			Aluno aluno = alunoService.findById(id);
			alunoService.deleteById(id);
			model.addAttribute("alunos", alunoService.list());
			model.addAttribute("mensagemSucesso", "Aluno(a) " + aluno.getNome() + " removido(a) com sucesso");
			return "listarAluno";
		} catch (RuntimeException e) {
			model.addAttribute("mensagemErro", e.getMessage());
			model.addAttribute("alunos", alunoService.list());
			return "listarAluno";
		}
	}

	@GetMapping("/list")
	public String listarAlunos(Model model) {
		model.addAttribute("alunos", alunoService.list());
		return "listarAluno";
	}

	@GetMapping("/edit/{id}")
	public String editAluno(@PathVariable Long id, Model model) {
		Aluno aluno = alunoService.findById(id);
		model.addAttribute("aluno", aluno);
		return "editarAluno";
	}

	@PostMapping("/update")
	public String updateAluno(@ModelAttribute Aluno aluno, Model model) {
		if (alunoService.existsByMatricula(aluno.getMatricula())) {
			model.addAttribute("mensagemErro", "Aluno com matrícula " + aluno.getMatricula() + " já existe");
			return "editarAluno";
		}
		alunoService.save(aluno);
		model.addAttribute("mensagemSucesso", "Cadastro do(a) Aluno(a) " + aluno.getNome() + " editado com sucesso");
		model.addAttribute("alunos", alunoService.list());
		return "listarAluno";
	}	
}