package com.gwyne.StudentEval.controllers.student;

import com.gwyne.StudentEval.dtos.EvaluationAnswerDTO;
import com.gwyne.StudentEval.dtos.PendingEvaluation;
import com.gwyne.StudentEval.models.*;
import com.gwyne.StudentEval.security.UserDetailsImp;
import com.gwyne.StudentEval.services.shared.QuestionnaireService;
import com.gwyne.StudentEval.services.student.StudentEvaluationService;
import com.gwyne.StudentEval.services.student.StudentRequiredEvaluationService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("student/evaluation")
public class StudentEvaluationController {
    private final StudentEvaluationService studentEvaluationService;
    private final QuestionnaireService questionnaireService;
    private final StudentRequiredEvaluationService studentRequiredEvaluationService;

    public StudentEvaluationController(StudentEvaluationService studentEvaluationService, QuestionnaireService questionnaireService, StudentRequiredEvaluationService studentRequiredEvaluationService) {
        this.studentEvaluationService = studentEvaluationService;
        this.questionnaireService = questionnaireService;
        this.studentRequiredEvaluationService = studentRequiredEvaluationService;
    }

    @PostMapping("/evaluate")
    public String evaluate(@RequestParam("requiredEvaluationId") String requiredEvaluationId, Model model) {
        Questionnaire questionnaire = questionnaireService.getDefaultQuestionnaire();
        List<Question> questions = questionnaire.getQuestions();
        model.addAttribute("questionnaire", questionnaire);
        model.addAttribute("questions", questions);
        model.addAttribute("requiredEvaluationId", requiredEvaluationId);
        return "student/evaluation/evaluate";
    }

    @GetMapping("/reevaluate")
    public String reevaluate(
            @RequestParam("reqEvaluationId") String reqEvaluationId,
            @RequestParam(value = "error", required = false) String error,
            Model model
    ) {
        Questionnaire questionnaire = questionnaireService.getDefaultQuestionnaire();
        List<Question> questions = questionnaire.getQuestions();
        model.addAttribute("error", error);

        List<EvaluationAnswerDTO> previousAnswers =
                studentEvaluationService.getAnswersForRequiredEvaluation(reqEvaluationId);


        // convert list -> map keyed by questionId for O(1) lookup in template
        Map<String, EvaluationAnswerDTO> answersMap = previousAnswers.stream()
                .collect(Collectors.toMap(EvaluationAnswerDTO::questionId, dto -> dto));


        model.addAttribute("questionnaire", questionnaire);
        model.addAttribute("questions", questions);
        model.addAttribute("answersMap", answersMap);
        model.addAttribute("requiredEvaluationId", reqEvaluationId);

        return "student/evaluation/reevaluate";
    }

    @PostMapping("/submit")
    public String submitEvaluation(
            @RequestParam("requiredEvaluationId") String requiredEvaluationId,
            @RequestParam Map<String, String> formData
    ) {
        List<EvaluationAnswerDTO> answers;
        try {
            answers = parseAnswers(formData);
        } catch (NumberFormatException e) {
            return "redirect:/student/evaluation/reevaluate?reqEvaluationId=" + requiredEvaluationId + "&error=Invalid+score+value";
        }

        if (!studentRequiredEvaluationService.isCompleted(requiredEvaluationId)) {
            studentEvaluationService.createEvaluation(requiredEvaluationId, answers);
        } else {
            studentEvaluationService.updateEvaluation(requiredEvaluationId, answers);
        }

        return "redirect:/student/evaluation/success";
    }

    @GetMapping("success")
    public String success(Model model) {
        return "student/evaluation/success";
    }

    private List<EvaluationAnswerDTO> parseAnswers(Map<String, String> form) {
        List<EvaluationAnswerDTO> list = new ArrayList<>();

        int index = 0;

        while (form.containsKey("answers[" + index + "].questionId")) {
            String qId = form.get("answers[" + index + "].questionId");
            System.out.println(Integer.valueOf(form.get("answers[" + index + "].score")));
            Integer score = Integer.valueOf(form.get("answers[" + index + "].score"));
            String comment = form.getOrDefault("answers[" + index + "].comment", "");

            EvaluationAnswerDTO dto = new EvaluationAnswerDTO(qId, score, comment);
            list.add(dto);

            index++;
        }

        return list;
    }

    // evaluations
    @GetMapping("/completed")
    public String completedEvaluations(Model model, Authentication auth) {
        Student student = ((UserDetailsImp) auth.getPrincipal()).getStudent();
        var evaluations = studentEvaluationService.getCompletedEvaluationsForStudent(student.getId());
        model.addAttribute("completedEvaluations", evaluations);
        return "student/evaluation/completed"; // Thymeleaf page we just created
    }

    @PostMapping("/delete")
    public String deleteEvaluation(@RequestParam("reqEvaluationId") String reqEvaluationId, Model model) {
        studentEvaluationService.deleteEvaluation(reqEvaluationId);
        return "redirect:/student/evaluation/completed";
    }
}
