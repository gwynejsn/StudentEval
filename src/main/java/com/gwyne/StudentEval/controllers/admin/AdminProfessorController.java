package com.gwyne.StudentEval.controllers.admin;

import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceAlreadyExistException;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import com.gwyne.StudentEval.exceptions.controllerExceptions.WrongDatatypeException;
import com.gwyne.StudentEval.models.Professor;
import com.gwyne.StudentEval.dtos.ProfessorDTO;
import com.gwyne.StudentEval.utils.mapper.ProfessorMapper;
import com.gwyne.StudentEval.services.admin.AdminProfessorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("admin/professor")
public class AdminProfessorController {

    private final AdminProfessorService adminProfessorService;

    public AdminProfessorController(AdminProfessorService adminProfessorService) {
        this.adminProfessorService = adminProfessorService;
    }

    // Manage professors page
    @GetMapping("/manage")
    public String manage(Model model) {
        model.addAttribute("professors", adminProfessorService.getAllProfessors());
        return "admin/professor/manage";
    }

    // GET Add professor form
    @GetMapping("/add")
    public String getAddProfessor(Model model) {
        model.addAttribute("professorDTO", new ProfessorDTO("", "", "", "", ""));
        return "admin/professor/add";
    }

    // POST Add professor
    @PostMapping("/add")
    public String saveProfessor(@ModelAttribute("professorDTO") ProfessorDTO professorDTO, Model model) {
        try {
            adminProfessorService.saveProfessor(ProfessorMapper.toEntity(professorDTO));
        } catch (ResourceAlreadyExistException | WrongDatatypeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("professorDTO", professorDTO);
            return "admin/professor/add";
        }
        return "redirect:/admin/professor/manage";
    }

    // GET Delete professor
    @GetMapping("/delete/{id}")
    public String deleteProfessor(@PathVariable("id") String id) {
        adminProfessorService.deleteProfessor(id);
        return "redirect:/admin/professor/manage";
    }

    // GET Update professor form
    @GetMapping("/update/{id}")
    public String getUpdateProfessor(@PathVariable("id") String id, Model model) {
        Optional<Professor> professor = adminProfessorService.getProfessorById(id);
        if (professor.isPresent()) {
            model.addAttribute("professorDTO", ProfessorMapper.toDTO(professor.get()));
            return "admin/professor/update";
        } else {
            return "error/data-not-found-error";
        }
    }

    // POST Update professor
    @PostMapping("/update")
    public String updateProfessor(@ModelAttribute("professorDTO") ProfessorDTO professorDTO, Model model) {
        try {
            adminProfessorService.updateProfessor(professorDTO);
        } catch (ResourceNotFoundException | ResourceAlreadyExistException | WrongDatatypeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("professorDTO", professorDTO);
            return "admin/professor/update";
        }
        return "redirect:/admin/professor/manage";
    }
}
