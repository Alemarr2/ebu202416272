package com.agroflow.irrigation.platform.u202416272.irrigation.application.internal.queryservices;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetWaterStationByIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetLearningPathItemByCourseIdAndTutorialIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queryservices.CourseQueryService;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.exceptions.CourseNotFoundException;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.entities.LearningPathItem;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.repositories.WaterStationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Application service that resolves course read queries.
 */
@Service
public class CourseQueryServiceImpl implements CourseQueryService {
    private final WaterStationRepository waterStationRepository;

    public CourseQueryServiceImpl(WaterStationRepository courseRepository) {
        this.waterStationRepository = courseRepository;
    }

    @Override
    public Optional<WaterStation> handle(GetWaterStationByIdQuery query) {
        return waterStationRepository.findById(query.courseId());
    }

    @Override
    public List<WaterStation> handle(GetAllWaterStationsQuery query) {
        return waterStationRepository.findAll();
    }

    @Override
    public Optional<LearningPathItem> handle(GetLearningPathItemByCourseIdAndTutorialIdQuery query) {
        if (!waterStationRepository.existsById(query.courseId())) throw new CourseNotFoundException(query.courseId());
        return waterStationRepository.findById(query.courseId())
                .map(course -> course.getLearningPath().getLearningPathItemWithTutorialId(query.tutorialId()));
    }
}
