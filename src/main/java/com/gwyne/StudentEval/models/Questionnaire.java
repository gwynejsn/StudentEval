package com.gwyne.StudentEval.models;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "QUESTIONNAIRE")
public class Questionnaire {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "uuid2")
    @Column(name = "QUESTIONNAIRE_ID", updatable = false, nullable = false, columnDefinition = "CHAR(36)")
    private String id;

    @Column(name = "TITLE", length = 100)
    private String title;

    @Column(name = "DESCRIPTION", length = 255)
    private String description;

    @OneToMany(mappedBy = "questionnaire", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Question> questions;

    public Questionnaire() {}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Question> getQuestions() {
        return questions.stream().sorted(Comparator.comparingInt(Question::getQuestionOrder)).collect(Collectors.toList());
    }

    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }


}
