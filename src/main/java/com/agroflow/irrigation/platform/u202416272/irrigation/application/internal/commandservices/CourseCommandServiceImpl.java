package com.agroflow.irrigation.platform.u202416272.irrigation.application.internal.commandservices;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.commands.AddTutorialToCourseLearningPathCommand;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.commands.DeleteCourseCommand;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.commands.UpdateCourseCommand;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.commandservices.CourseCommandService;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.repositories.WaterStationRepository;
import com.acme.center.platform.shared.application.result.ApplicationError;
import com.acme.center.platform.shared.application.result.Result;
import org.springframework.stereotype.Service;

/**
 * Application service that executes course commands.
 */
@Service
public class CourseCommandServiceImpl implements CourseCommandService {
    private final WaterStationRepository courseRepository;

    public CourseCommandServiceImpl(WaterStationRepository waterStationRepository) {
        this.courseRepository = waterStationRepository;
    }

    @Override
    public Result<Long, ApplicationError> handle(CreateSupplyOrderCommand command) {
        if (courseRepository.existsByTitle(command.title()))
            return Result.failure(ApplicationError.conflict("Course", "Title '%s' already exists".formatted(command.title())));
        var course = new WaterStation(command.title(), command.description());
        try {
            course = courseRepository.save(course);
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("create-course", e.getMessage()));
        }
        return Result.success(course.getId());
    }

    @Override
    public Result<WaterStation, ApplicationError> handle(UpdateCourseCommand command) {
        if (courseRepository.existsByTitleAndIdIsNot(command.title(), command.courseId()))
            return Result.failure(ApplicationError.conflict("Course", "Title '%s' already exists".formatted(command.title())));
        var result = courseRepository.findById(command.courseId());
        if (result.isEmpty())
            return Result.failure(ApplicationError.notFound("Course", command.courseId().toString()));
        var courseToUpdate = result.get();
        try {
            var updatedCourse = courseRepository.save(courseToUpdate.updateInformation(command.title(), command.description()));
            return Result.success(updatedCourse);
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("update-course", e.getMessage()));
        }
    }

    @Override
    public Result<Long, ApplicationError> handle(DeleteCourseCommand command) {
        if (!courseRepository.existsById(command.courseId())) {
            return Result.failure(ApplicationError.notFound("Course", command.courseId().toString()));
        }
        try {
            courseRepository.deleteById(command.courseId());
            return Result.success(command.courseId());
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("delete-course", e.getMessage()));
        }
    }

    @Override
    public Result<Long, ApplicationError> handle(AddTutorialToCourseLearningPathCommand command) {
        if (!courseRepository.existsById(command.courseId())) {
            return Result.failure(ApplicationError.notFound("Course", command.courseId().toString()));
        }
        try {
            courseRepository.findById(command.courseId()).map(course -> {
                course.addTutorialToLearningPath(command.tutorialId());
                courseRepository.save(course);
                return course;
            });
            return Result.success(command.courseId());
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("add-tutorial-to-course", e.getMessage()));
        }
    }
}
