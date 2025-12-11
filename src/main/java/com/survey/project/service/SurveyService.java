package com.survey.project.service;


import com.survey.project.dto.CreateSurveyRequest;
import com.survey.project.entity.Survey;
import com.survey.project.entity.SurveyQuestion;
import com.survey.project.entity.SurveyType;
import com.survey.project.repository.SurveyQuestionRepository;
import com.survey.project.repository.SurveyRepository;
import com.survey.project.repository.SurveyTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SurveyService {

    private final SurveyRepository surveyRepository;
    private final SurveyTypeRepository surveyTypeRepository;
    private final SurveyQuestionRepository surveyQuestionRepository;

    @Transactional
    public Survey createSurvey(CreateSurveyRequest req) {
        SurveyType type = surveyTypeRepository.findById(req.getSurveyTypeId())
                .orElseThrow(() -> new IllegalArgumentException("surveyTypeId not found: " + req.getSurveyTypeId()));

        Survey survey = Survey.builder()
                .surveyName(req.getSurveyName())
                .surveyType(type)
                .activeSurvey(req.getActiveSurvey())
                .build();

        Survey saved = surveyRepository.save(survey);

        List<String> questions = req.getQuestions();
        for (String q : questions) {
            SurveyQuestion qq = SurveyQuestion.builder()
                    .survey(saved)
                    .questions(q)
                    .build();
            surveyQuestionRepository.save(qq);
        }
        return surveyRepository.findById(saved.getSurveyId()).orElse(saved);
    }
}
