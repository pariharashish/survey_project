package com.survey.project.service;


import com.survey.project.dto.SurveyResponseDto;
import com.survey.project.dto.SurveyResponseRequest;
import com.survey.project.entity.Survey;
import com.survey.project.entity.SurveyQuestion;
import com.survey.project.entity.SurveyResponse;
import com.survey.project.repository.SurveyQuestionRepository;
import com.survey.project.repository.SurveyRepository;
import com.survey.project.repository.SurveyResponseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SurveyResponseService {

    private final SurveyResponseRepository surveyResponseRepository;
    private final SurveyRepository surveyRepository;
    private final SurveyQuestionRepository surveyQuestionRepository;

    @Transactional
    public SurveyResponseDto saveResponse(SurveyResponseRequest req) {
        Survey survey = surveyRepository.findById(req.getSurveyId())
                .orElseThrow(() -> new IllegalArgumentException("surveyId not found: " + req.getSurveyId()));

        SurveyQuestion question = surveyQuestionRepository.findById(req.getSurveyQuestionId())
                .orElseThrow(() -> new IllegalArgumentException("surveyQuestionId not found: " + req.getSurveyQuestionId()));

        SurveyResponse resp = SurveyResponse.builder()
                .survey(survey)
                .surveyQuestion(question)
                .responseData(req.getResponseData())
                .build();

        SurveyResponse saved = surveyResponseRepository.save(resp);
        return mapToDto(saved);
    }

    public List<SurveyResponseDto> getAllResponses() {
        return surveyResponseRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<SurveyResponseDto> getResponsesBySurveyId(Long surveyId) {
        return surveyResponseRepository.findAll()
                .stream()
                .filter(r -> r.getSurvey().getSurveyId().equals(surveyId))
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private SurveyResponseDto mapToDto(SurveyResponse r) {
        return SurveyResponseDto.builder()
                .surveyResponseId(r.getSurveyResponseId())
                .surveyId(r.getSurvey().getSurveyId())
                .surveyQuestionId(r.getSurveyQuestion().getSurveyQuestionId())
                .responseData(r.getResponseData())
                .build();
    }
}
