package com.gwyne.StudentEval.services.student;

import com.gwyne.StudentEval.dtos.CompletedEvaluationDTO;
import com.gwyne.StudentEval.dtos.EvaluationAnswerDTO;
import com.gwyne.StudentEval.dtos.PendingEvaluation;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import com.gwyne.StudentEval.models.*;
import com.gwyne.StudentEval.repos.EvaluationAnswerRepo;
import com.gwyne.StudentEval.repos.EvaluationRepo;
import com.gwyne.StudentEval.repos.QuestionnaireRepo;
import com.gwyne.StudentEval.repos.RequiredEvaluationRepo;
import com.gwyne.StudentEval.services.shared.QuestionnaireService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class StudentEvaluationService {
    private final StudentRequiredEvaluationService studentRequiredEvaluationService;
    private final QuestionnaireService questionnaireService;
    private final EvaluationAnswerRepo evaluationAnswerRepo;
    private final EvaluationRepo evaluationRepo;
    private final RequiredEvaluationRepo requiredEvaluationRepo;

    public StudentEvaluationService(StudentRequiredEvaluationService studentRequiredEvaluationService, QuestionnaireService questionnaireService, EvaluationAnswerRepo evaluationAnswerRepo, EvaluationRepo evaluationRepo, RequiredEvaluationRepo requiredEvaluationRepo) {
        this.studentRequiredEvaluationService = studentRequiredEvaluationService;
        this.questionnaireService = questionnaireService;
        this.evaluationAnswerRepo = evaluationAnswerRepo;
        this.evaluationRepo = evaluationRepo;
        this.requiredEvaluationRepo = requiredEvaluationRepo;
    }

    public Questionnaire createEvaluation(String requiredEvaluationId, List<EvaluationAnswerDTO> answers) {
        // save evaluation and its answers
        Questionnaire defaultQuestionnaire = questionnaireService.getDefaultQuestionnaire();
        RequiredEvaluation requiredEvaluation = studentRequiredEvaluationService.getRequiredEvaluation(requiredEvaluationId);
        Evaluation eval = new Evaluation(requiredEvaluation, defaultQuestionnaire, LocalDateTime.now());

        evaluationRepo.save(eval);

        for (EvaluationAnswerDTO dto : answers) {
            Question question = questionnaireService.getQuestion(defaultQuestionnaire.getId(), dto.questionId());
            EvaluationAnswer answer = new EvaluationAnswer();
            answer.setEvaluation(eval);
            answer.setQuestion(question);
            answer.setScore(dto.score());
            answer.setComment(dto.comment());
            evaluationAnswerRepo.save(answer);
        }

        // mark required evaluation as completed
        studentRequiredEvaluationService.setRequiredEvaluationToCompleted(requiredEvaluationId);

        return defaultQuestionnaire;
    }

    public void updateEvaluation(String evaluationId, List<EvaluationAnswerDTO> answers) {
        RequiredEvaluation reqEval = requiredEvaluationRepo.findById(evaluationId)
                .orElseThrow(() -> new RuntimeException("Evaluation not found"));

        Map<String, EvaluationAnswer> existingAnswers = reqEval.getEvaluation().getAnswers()
                .stream()
                .collect(Collectors.toMap(a -> a.getQuestion().getId(), a -> a));

        for (EvaluationAnswerDTO dto : answers) {
            EvaluationAnswer answer = existingAnswers.get(dto.questionId());
            if (answer != null) {
                // update existing answer
                answer.setScore(dto.score());
                answer.setComment(dto.comment());
                evaluationAnswerRepo.save(answer);
            } else {
                // optional: new question added, create answer
                Question question = questionnaireService.getQuestion(reqEval.getEvaluation().getQuestionnaire().getId(), dto.questionId());
                EvaluationAnswer newAnswer = new EvaluationAnswer();
                newAnswer.setEvaluation(reqEval.getEvaluation());
                newAnswer.setQuestion(question);
                newAnswer.setScore(dto.score());
                newAnswer.setComment(dto.comment());
                evaluationAnswerRepo.save(newAnswer);
            }
        }
    }

    public List<CompletedEvaluationDTO> getCompletedEvaluationsForStudent(String studentId) {
        return  studentRequiredEvaluationService.getAllCompletedEvaluation(studentId);
    }

    public Evaluation getEvaluationById(String evaluationId) {
        return evaluationRepo.getById(evaluationId);
    }

    public void deleteEvaluation(String reqEvaluationId) {
        RequiredEvaluation reqEval = requiredEvaluationRepo.findById(reqEvaluationId)
                .orElseThrow(() -> new RuntimeException("Evaluation not found"));

        Evaluation eval = reqEval.getEvaluation();
        reqEval.setEvaluation(null);
        reqEval.setCompleted(false);

        requiredEvaluationRepo.save(reqEval);
        evaluationRepo.delete(eval);
    }

    public List<EvaluationAnswerDTO> getAnswersForRequiredEvaluation(String reqEvaluationId) {
        RequiredEvaluation reqEval = requiredEvaluationRepo.findById(reqEvaluationId)
                .orElseThrow(() -> new RuntimeException("Required Evaluation not found"));

        Evaluation evaluation = reqEval.getEvaluation();
        List<EvaluationAnswer> evalAnswers = evaluation.getAnswers();

        List<EvaluationAnswerDTO> dtoList = new ArrayList<>();
        for (EvaluationAnswer ans : evalAnswers) {
            dtoList.add(new EvaluationAnswerDTO(
                    ans.getQuestion().getId(),
                    ans.getScore(),
                    ans.getComment()
            ));
        }
        return dtoList;
    }
}
