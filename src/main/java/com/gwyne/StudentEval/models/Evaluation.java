package com.gwyne.StudentEval.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "EVALUATION")
public class Evaluation {

  @Id
  @GeneratedValue(generator = "UUID")
  @GenericGenerator(
          name = "UUID",
          strategy = "uuid2"
  )
  @Column(name = "EVALUATION_ID", updatable = false, nullable = false, columnDefinition = "CHAR(36)")
  private String id;

  @OneToOne
  @JoinColumn(name = "REQUIRED_ID", nullable = false)
  private RequiredEvaluation requiredEvaluation;

  @ManyToOne
  @JoinColumn(name = "QUESTIONNAIRE_ID", nullable = false)
  private Questionnaire questionnaire;

  @Column(name = "EVALUATED_AT", nullable = false)
  private LocalDateTime evaluatedAt = LocalDateTime.now();

  @OneToMany(mappedBy = "evaluation", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  private List<EvaluationAnswer> answers = new ArrayList<>();

  public List<EvaluationAnswer> getAnswers() {
    return answers;
  }

  public void setAnswers(List<EvaluationAnswer> answers) {
    this.answers = answers;
  }

  public Evaluation() {}

  public Evaluation(RequiredEvaluation requiredEvaluation, Questionnaire questionnaire, LocalDateTime evaluatedAt) {
    this.requiredEvaluation = requiredEvaluation;
    this.questionnaire = questionnaire;
    this.evaluatedAt = evaluatedAt;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public RequiredEvaluation getRequiredEvaluation() {
    return requiredEvaluation;
  }

  public void setRequiredEvaluation(RequiredEvaluation requiredEvaluation) {
    this.requiredEvaluation = requiredEvaluation;
  }

  public Questionnaire getQuestionnaire() {
    return questionnaire;
  }

  public void setQuestionnaire(Questionnaire questionnaire) {
    this.questionnaire = questionnaire;
  }

  public LocalDateTime getEvaluatedAt() {
    return evaluatedAt;
  }

  public void setEvaluatedAt(LocalDateTime evaluatedAt) {
    this.evaluatedAt = evaluatedAt;
  }
}
