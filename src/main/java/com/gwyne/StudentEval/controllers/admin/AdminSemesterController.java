package com.gwyne.StudentEval.controllers.admin;

import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceAlreadyExistException;
import com.gwyne.StudentEval.exceptions.controllerExceptions.WrongDatatypeException;
import com.gwyne.StudentEval.services.admin.AdminEvaluationPeriodService;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import com.gwyne.StudentEval.models.Semester;
import com.gwyne.StudentEval.dtos.SemesterDTO;
import com.gwyne.StudentEval.utils.mapper.SemesterMapper;
import com.gwyne.StudentEval.services.admin.AdminSemesterService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("admin/semester")
public class AdminSemesterController {

    private final AdminSemesterService adminSemesterService;
    private final AdminEvaluationPeriodService adminEvaluationPeriodService;

    public AdminSemesterController(AdminSemesterService adminSemesterService, AdminEvaluationPeriodService adminEvaluationPeriodService) {
        this.adminSemesterService = adminSemesterService;
        this.adminEvaluationPeriodService = adminEvaluationPeriodService;
    }

    @GetMapping("/manage")
    public String manageSemesters(Model model,
                                  @ModelAttribute("activeTab") String activeTab) {
        model.addAttribute("semesters", adminSemesterService.getAllSemesters());
        model.addAttribute("evaluationPeriods", adminEvaluationPeriodService.getAllEvaluationPeriods());
        if (activeTab == null || activeTab.isEmpty()) activeTab = "semesters";
        model.addAttribute("activeTab", activeTab);
        return "admin/semester/manage";
    }

    @GetMapping("/add")
    public String getAddSemester(Model model) {
        model.addAttribute("semesterDTO", new SemesterDTO(null, "", "", null, null));
        return "admin/semester/add";
    }

    @PostMapping("/add")
    public String addSemester(@ModelAttribute("semesterDTO") SemesterDTO semesterDTO, Model model) {
        try {
            adminSemesterService.saveSemester(SemesterMapper.toEntity(semesterDTO));
        } catch (ResourceAlreadyExistException | WrongDatatypeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("semesterDTO", semesterDTO);
            return "admin/semester/add";
        }
        return "redirect:/admin/semester/manage";
    }

    @GetMapping("/update/{id}")
    public String getUpdateSemester(@PathVariable String id, Model model) {
        Semester semester = adminSemesterService.getSemesterById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Semester not found"));
        model.addAttribute("semesterDTO", SemesterMapper.toDTO(semester));
        return "admin/semester/update";
    }

    @PostMapping("/update")
    public String updateSemester(@ModelAttribute("semesterDTO") SemesterDTO semesterDTO, Model model) {
        try {
            adminSemesterService.updateSemester(SemesterMapper.toEntity(semesterDTO));
        } catch (ResourceNotFoundException | WrongDatatypeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("semesterDTO", semesterDTO);
            return "admin/semester/update";
        }
        return "redirect:/admin/semester/manage";
    }

    @PostMapping("/{semesterId}/toggle-evaluation")
    public String toggleEvaluation(@PathVariable String semesterId,
                                   @RequestParam(value = "tab", defaultValue = "evaluation") String tab,
                                   RedirectAttributes redirectAttributes) {
        adminEvaluationPeriodService.toggleEvaluationPeriodBySemesterId(semesterId);
        redirectAttributes.addFlashAttribute("activeTab", tab);
        return "redirect:/admin/semester/manage";
    }


    @GetMapping("/delete/{id}")
    public String deleteSemester(@PathVariable String id) {
        // Optional: check if semester exists
        Semester semester = adminSemesterService.getSemesterById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Semester not found"));

        adminSemesterService.deleteSemester(id);
        return "redirect:/admin/semester/manage";
    }
}
