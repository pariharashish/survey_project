package com.survey.project.repository;


import com.survey.project.entity.SurveyType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SurveyTypeRepository extends JpaRepository<SurveyType, Long> {
}
