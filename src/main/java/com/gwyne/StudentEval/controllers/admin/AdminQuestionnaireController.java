package com.gwyne.StudentEval.controllers.admin;

import com.gwyne.StudentEval.models.Questionnaire;
import com.gwyne.StudentEval.services.shared.QuestionnaireService;
import com.gwyne.StudentEval.models.Question;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("admin/questionnaire")
public class AdminQuestionnaireController {
    private final QuestionnaireService adminQuestionnaireService;

    public AdminQuestionnaireController(QuestionnaireService adminQuestionnaireService) {
        this.adminQuestionnaireService = adminQuestionnaireService;
    }

    @GetMapping("/manage")
    public String manageQuestionnaire(Model model) {
        Questionnaire questionnaire = adminQuestionnaireService.getDefaultQuestionnaire();
        model.addAttribute("questionnaire", questionnaire);
        model.addAttribute("questions", adminQuestionnaireService.getQuestions(questionnaire.getId()));
        return "admin/questionnaire/manage";
    }

    @PostMapping("/update")
    public String updateQuestionnaire(@RequestParam("id") String id,@RequestParam("title") String title, @RequestParam("description") String description, Model model) {
        adminQuestionnaireService.updateQuestionnaire(id, title, description);
        return "redirect:/admin/questionnaire/manage";
    }

    @GetMapping("/{id}/question/add")
    public String addQuestion(@PathVariable("id") String id, Model model) {
        model.addAttribute("id", id);
        return "admin/questionnaire/question-add";
    }

    @PostMapping("/question/add")
    public String addQuestion(@RequestParam("id") String id, @RequestParam("questionText") String questionText, @RequestParam("questionOrder") int questionOrder, Model model) {
        adminQuestionnaireService.addQuestionByOrder(id, questionText, questionOrder);
        return "redirect:/admin/questionnaire/manage";
    }

    @GetMapping("/{questionnaireId}/question/{questionId}/update")
    public String updateQuestion(@PathVariable("questionnaireId") String questionnaireId, @PathVariable("questionId") String questionId, Model model) {
        Question question = adminQuestionnaireService.getQuestion(questionnaireId, questionId);
        model.addAttribute("question", question);
        return "admin/questionnaire/question-update";
    }
    @PostMapping("/question/update")
    public String updateQuestion(@RequestParam("id") String id, @RequestParam("questionText") String questionText, @RequestParam("questionOrder") int questionOrder, Model model) {
        adminQuestionnaireService.updateQuestion(id, questionText, questionOrder);
        return "redirect:/admin/questionnaire/manage";
    }

    @GetMapping("/question/{id}/delete")
    public String deleteQuestion(@PathVariable("id") String id, Model model) {
        adminQuestionnaireService.deleteQuestion(id);
        return "redirect:/admin/questionnaire/manage";
    }

    @GetMapping("/question/{id}/move-up")
    public String moveUpQuestion(@PathVariable("id") String id, Model model) {
        adminQuestionnaireService.moveUp(id);
        return "redirect:/admin/questionnaire/manage";
    }

    @GetMapping("/question/{id}/move-down")
    public String moveDownQuestion(@PathVariable("id") String id, Model model) {
        adminQuestionnaireService.moveDown(id);
        return "redirect:/admin/questionnaire/manage";
    }
}
