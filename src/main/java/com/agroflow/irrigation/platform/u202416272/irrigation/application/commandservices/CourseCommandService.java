package com.agroflow.irrigation.platform.u202416272.irrigation.application.commandservices;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.commands.AddTutorialToCourseLearningPathCommand;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.commands.DeleteCourseCommand;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.commands.UpdateCourseCommand;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.WaterStation;
import com.acme.center.platform.shared.application.result.ApplicationError;
import com.acme.center.platform.shared.application.result.Result;

/**
 * Application service contract for commands over the {@link WaterStation} aggregate.
 */
public interface CourseCommandService {
    /**
     * Handles course creation.
     *
     * @param command command containing initial course data
     * @return created course identifier or an application error
     * @see CreateSupplyOrderCommand
     */
    Result<Long, ApplicationError> handle(CreateSupplyOrderCommand command);

    /**
     * Handler for course update.
     *
     * @param command command containing target course id and new data
     * @return updated course aggregate or an application error
     * @see UpdateCourseCommand
     */
    Result<WaterStation, ApplicationError> handle(UpdateCourseCommand command);

    /**
     * Handles course deletion.
     *
     * @param command command containing target course id
     * @return deleted course identifier or an application error
     * @see DeleteCourseCommand
     */
    Result<Long, ApplicationError> handle(DeleteCourseCommand command);

    /**
     * Handles tutorial addition to a course learning path.
     *
     * @param command command containing target course id and tutorial id
     * @return updated course identifier or an application error
     * @see AddTutorialToCourseLearningPathCommand
     */
    Result<Long, ApplicationError> handle(AddTutorialToCourseLearningPathCommand command);
}

