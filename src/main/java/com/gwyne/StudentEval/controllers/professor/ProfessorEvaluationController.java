package com.gwyne.StudentEval.controllers.professor;

import com.gwyne.StudentEval.dtos.QuestionAnswerDTO;
import com.gwyne.StudentEval.dtos.QuestionView;
import com.gwyne.StudentEval.models.Course;
import com.gwyne.StudentEval.services.professor.ProfessorCourseService;
import com.gwyne.StudentEval.services.professor.ProfessorEvaluationAnswerService;
import com.gwyne.StudentEval.services.shared.QuestionnaireService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/professor/evaluation")
public class ProfessorEvaluationController {
    private final QuestionnaireService questionnaireService;
    private final ProfessorEvaluationAnswerService professorEvaluationAnswerService;
    private final ProfessorCourseService professorCourseService;

    public ProfessorEvaluationController(QuestionnaireService questionnaireService,
                                         ProfessorEvaluationAnswerService professorEvaluationAnswerService,
                                         ProfessorCourseService professorCourseService
    ) {
        this.questionnaireService = questionnaireService;
        this.professorEvaluationAnswerService = professorEvaluationAnswerService;
        this.professorCourseService = professorCourseService;
    }

    @PostMapping("/view")
    public String viewEvaluation(@ModelAttribute("course") Course course,
                                 @RequestParam("professorId") String professorId,
                                 Model model) {

        model.addAttribute("course", course);
        model.addAttribute("questionnaire", questionnaireService.getDefaultQuestionnaire());

        // Get all answers grouped by question
        Map<String, List<QuestionAnswerDTO>> answers = professorEvaluationAnswerService
                .getAllEvaluationAnswer(professorId, course.getId());
        model.addAttribute("answers", answers);

        // Compute average per question for bar visualization
        List<QuestionView> questionViews = answers.entrySet().stream().map(entry -> {
            List<QuestionAnswerDTO> list = entry.getValue();
            double avgScore = list.stream().mapToInt(QuestionAnswerDTO::score).average().orElse(0.0);
            double barWidthPercent = avgScore / 5.0 * 100;

            return new QuestionView(
                    list.get(0).questionText(),
                    avgScore,
                    barWidthPercent,
                    list
            );
        }).toList();
        model.addAttribute("questionViews", questionViews);

        // Compute overall course average
        double totalScore = answers.values().stream()
                .flatMap(List::stream)
                .mapToInt(QuestionAnswerDTO::score)
                .sum();
        long totalCount = answers.values().stream()
                .flatMap(List::stream)
                .count();
        double courseAvg = totalCount == 0 ? 0.0 : totalScore / totalCount;
        model.addAttribute("avg", courseAvg);

        // Emoji and color for overall course average
        model.addAttribute("avgEmoji", courseAvg >= 4 ? "😃" :
                courseAvg >= 3 ? "🙂" :
                        courseAvg >= 2 ? "😐" : "😞");
        model.addAttribute("avgColor", courseAvg >= 4 ? "#28a745" :
                courseAvg >= 3 ? "#ffc107" :
                        courseAvg >= 2 ? "#fd7e14" : "#dc3545");

        return "professor/evaluation/view";
    }
}
