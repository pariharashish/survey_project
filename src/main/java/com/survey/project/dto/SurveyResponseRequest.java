package com.survey.project.dto;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.constraints.NotNull;

public class SurveyResponseRequest {

    @NotNull
    private Long surveyId;

    @NotNull
    private Long surveyQuestionId;

    @NotNull
    private JsonNode responseData;

    // getters/setters
    public Long getSurveyId() { return surveyId; }
    public void setSurveyId(Long surveyId) { this.surveyId = surveyId; }

    public Long getSurveyQuestionId() { return surveyQuestionId; }
    public void setSurveyQuestionId(Long surveyQuestionId) { this.surveyQuestionId = surveyQuestionId; }

    public JsonNode getResponseData() { return responseData; }
    public void setResponseData(JsonNode responseData) { this.responseData = responseData; }
}
