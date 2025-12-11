package com.survey.project.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "survey")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Survey {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "survey_id")
    private Long surveyId;

    @Column(name = "survey_name", nullable = false, length = 200)
    private String surveyName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "survey_type_id", nullable = false)
    private SurveyType surveyType;

    @Column(name = "active_survey", nullable = false)
    private Boolean activeSurvey;

    @OneToMany(mappedBy = "survey", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<SurveyQuestion> questions = new ArrayList<>();
}
