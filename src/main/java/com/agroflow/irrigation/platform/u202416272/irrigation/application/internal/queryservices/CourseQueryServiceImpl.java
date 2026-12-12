package com.agroflow.irrigation.platform.u202416272.irrigation.application.internal.queryservices;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetAllCoursesQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetCourseByIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetLearningPathItemByCourseIdAndTutorialIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queryservices.CourseQueryService;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.exceptions.CourseNotFoundException;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.entities.LearningPathItem;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.repositories.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Application service that resolves course read queries.
 */
@Service
public class CourseQueryServiceImpl implements CourseQueryService {
    private final CourseRepository courseRepository;

    public CourseQueryServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public Optional<WaterStation> handle(GetCourseByIdQuery query) {
        return courseRepository.findById(query.courseId());
    }

    @Override
    public List<WaterStation> handle(GetAllCoursesQuery query) {
        return courseRepository.findAll();
    }

    @Override
    public Optional<LearningPathItem> handle(GetLearningPathItemByCourseIdAndTutorialIdQuery query) {
        if (!courseRepository.existsById(query.courseId())) throw new CourseNotFoundException(query.courseId());
        return courseRepository.findById(query.courseId())
                .map(course -> course.getLearningPath().getLearningPathItemWithTutorialId(query.tutorialId()));
    }
}
