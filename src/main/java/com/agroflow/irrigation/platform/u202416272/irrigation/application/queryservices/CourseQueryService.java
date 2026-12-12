package com.agroflow.irrigation.platform.u202416272.irrigation.application.queryservices;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetWaterStationByIdQuery;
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
     * @see GetWaterStationByIdQuery
     */
    Optional<WaterStation> handle(GetWaterStationByIdQuery query);

    /**
     * Handles retrieval of all courses.
     *
     * @param query query marker
     * @return list of courses
     * @see GetAllWaterStationsQuery
     */
    List<WaterStation> handle(GetAllWaterStationsQuery query);

    /**
     * Handles retrieval of a learning path item by course and tutorial ids.
     *
     * @param query course/tutorial query
     * @return matching learning path item, if found
     * @see GetLearningPathItemByCourseIdAndTutorialIdQuery
     */
    Optional<LearningPathItem> handle(GetLearningPathItemByCourseIdAndTutorialIdQuery query);
}

