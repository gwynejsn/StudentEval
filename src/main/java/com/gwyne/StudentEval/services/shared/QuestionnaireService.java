package com.gwyne.StudentEval.services.shared;

import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import com.gwyne.StudentEval.models.Questionnaire;
import com.gwyne.StudentEval.repos.QuestionnaireRepo;
import com.gwyne.StudentEval.models.Question;
import com.gwyne.StudentEval.repos.QuestionRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class QuestionnaireService {

    private final QuestionnaireRepo questionnaireRepo;
    private final QuestionRepo questionRepo;

    public QuestionnaireService(QuestionnaireRepo questionnaireRepo,
                                QuestionRepo questionRepo) {
        this.questionnaireRepo = questionnaireRepo;
        this.questionRepo = questionRepo;
    }

    // ============================================================
    //  GET OR CREATE THE ONLY QUESTIONNAIRE
    // ============================================================
    public Questionnaire getDefaultQuestionnaire() {
        return questionnaireRepo.findAll()
                .stream()
                .findFirst()
                .orElseGet(() -> {
                    Questionnaire q = new Questionnaire();
                    q.setTitle("Default Questionnaire");
                    q.setDescription("This is a default questionnaire for the student evaluation that will be used.");
                    return questionnaireRepo.save(q);
                });
    }

    // ============================================================
    //  UPDATE QUESTIONNAIRE
    // ============================================================
    public Questionnaire updateQuestionnaire(String id, String title, String description) {
        Questionnaire q = questionnaireRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Questionnaire not found"));

        q.setTitle(title);
        q.setDescription(description);

        return questionnaireRepo.save(q);
    }

    // ============================================================
    //  LIST ALL QUESTIONS (ordered)
    // ============================================================
    public List<Question> getQuestions(String questionnaireId) {
        return questionRepo.findByQuestionnaireIdOrderByQuestionOrderAsc(questionnaireId);
    }

    public Question getQuestion(String questionnaireId, String questionId) {
        return questionRepo.findByQuestionnaireIdAndId(questionnaireId, questionId);
    }


    // ============================================================
    //  ADD QUESTION
    // ============================================================
    public Question addQuestion(String questionnaireId, String text) {
        Questionnaire questionnaire = questionnaireRepo.findById(questionnaireId)
                .orElseThrow(() -> new ResourceNotFoundException("Questionnaire not found"));

        int nextOrder = questionRepo
                .findByQuestionnaireIdOrderByQuestionOrderAsc(questionnaireId)
                .size() + 1;

        Question q = new Question();
        q.setQuestionnaire(questionnaire);
        q.setQuestionText(text);
        q.setQuestionOrder(nextOrder);

        return questionRepo.save(q);
    }

    public Question addQuestionByOrder(String questionnaireId, String text, int order) {

        Questionnaire questionnaire = questionnaireRepo.findById(questionnaireId)
                .orElseThrow(() -> new ResourceNotFoundException("Questionnaire not found"));

        List<Question> questionsList =
                questionRepo.findByQuestionnaireIdOrderByQuestionOrderAsc(questionnaireId);

        // Ensure order is within bounds
        if (order < 1) order = 1;
        if (order > questionsList.size() + 1) order = questionsList.size() + 1;

        // Shift existing questions DOWN (increment) from the insert pos
        for (Question q : questionsList) {
            if (q.getQuestionOrder() >= order) {
                q.setQuestionOrder(q.getQuestionOrder() + 1);
            }
        }

        questionRepo.saveAll(questionsList);

        Question newQ = new Question();
        newQ.setQuestionnaire(questionnaire);
        newQ.setQuestionText(text);
        newQ.setQuestionOrder(order);

        return questionRepo.save(newQ);
    }


    // ============================================================
    //  UPDATE QUESTION
    // ============================================================
    @Transactional
    public Question updateQuestion(String id, String newText, int newOrder) {
        Question question = questionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));

        String questionnaireId = question.getQuestionnaire().getId();
        this.deleteQuestion(question.getId());


        question.setQuestionText(newText);
        question.setQuestionOrder(newOrder);

        return this.addQuestionByOrder(questionnaireId, newText, newOrder);
    }


    // ============================================================
    //  DELETE QUESTION (auto reorder remaining)
    // ============================================================
    @Transactional
    public void deleteQuestion(String id) {
        Question q = questionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));

        String questionnaireId = q.getQuestionnaire().getId();
        int deletedOrder = q.getQuestionOrder();

        // Delete question
        questionRepo.delete(q);

        // Fix order of remaining questions
        List<Question> remaining = questionRepo
                .findByQuestionnaireIdOrderByQuestionOrderAsc(questionnaireId);

        int order = 1;
        for (Question question : remaining) {
            question.setQuestionOrder(order++);
        }
        questionRepo.saveAll(remaining);
    }

    // ============================================================
    //  MOVE QUESTION UP
    // ============================================================
    @Transactional
    public void moveUp(String id) {
        Question q = questionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));

        if (q.getQuestionOrder() == 1) return; // already at top

        List<Question> list = questionRepo
                .findByQuestionnaireIdOrderByQuestionOrderAsc(q.getQuestionnaire().getId());

        Question prev = list.get(q.getQuestionOrder() - 2); // item before this

        // swap order
        int temp = prev.getQuestionOrder();
        prev.setQuestionOrder(q.getQuestionOrder());
        q.setQuestionOrder(temp);

        questionRepo.save(prev);
        questionRepo.save(q);
    }

    // ============================================================
    //  MOVE QUESTION DOWN
    // ============================================================
    @Transactional
    public void moveDown(String id) {
        Question q = questionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));

        List<Question> list = questionRepo
                .findByQuestionnaireIdOrderByQuestionOrderAsc(q.getQuestionnaire().getId());

        if (q.getQuestionOrder() == list.size()) return; // already last

        Question next = list.get(q.getQuestionOrder()); // item after this

        // swap
        int temp = next.getQuestionOrder();
        next.setQuestionOrder(q.getQuestionOrder());
        q.setQuestionOrder(temp);

        questionRepo.save(next);
        questionRepo.save(q);
    }
}
