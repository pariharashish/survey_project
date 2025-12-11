package com.survey.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

public class CreateSurveyRequest {

    @NotBlank
    private String surveyName;

    @NotNull
    private Long surveyTypeId;

    @NotNull
    private Boolean activeSurvey;

    @Size(min = 1)
    private List<@NotBlank String> questions = new ArrayList<>();

    // getters/setters
    public String getSurveyName() { return surveyName; }
    public void setSurveyName(String surveyName) { this.surveyName = surveyName; }

    public Long getSurveyTypeId() { return surveyTypeId; }
    public void setSurveyTypeId(Long surveyTypeId) { this.surveyTypeId = surveyTypeId; }

    public Boolean getActiveSurvey() { return activeSurvey; }
    public void setActiveSurvey(Boolean activeSurvey) { this.activeSurvey = activeSurvey; }

    public List<String> getQuestions() { return questions; }
    public void setQuestions(List<String> questions) { this.questions = questions; }
}
