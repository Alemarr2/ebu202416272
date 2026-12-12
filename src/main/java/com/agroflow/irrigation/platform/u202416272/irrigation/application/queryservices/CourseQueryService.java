package com.agroflow.irrigation.platform.u202416272.irrigation.application.queryservices;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetAllCoursesQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetCourseByIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetLearningPathItemByCourseIdAndTutorialIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.entities.LearningPathItem;

import java.util.List;
import java.util.Optional;

/**
 * Application service contract for `course` read queries.
 */
public interface CourseQueryService {
    /**
     * Handles retrieval of a course by id.
     *
     * @param query course-id query
     * @return matching course, if found
     * @see GetCourseByIdQuery
     */
    Optional<WaterStation> handle(GetCourseByIdQuery query);

    /**
     * Handles retrieval of all courses.
     *
     * @param query query marker
     * @return list of courses
     * @see GetAllCoursesQuery
     */
    List<WaterStation> handle(GetAllCoursesQuery query);

    /**
     * Handles retrieval of a learning path item by course and tutorial ids.
     *
     * @param query course/tutorial query
     * @return matching learning path item, if found
     * @see GetLearningPathItemByCourseIdAndTutorialIdQuery
     */
    Optional<LearningPathItem> handle(GetLearningPathItemByCourseIdAndTutorialIdQuery query);
}

