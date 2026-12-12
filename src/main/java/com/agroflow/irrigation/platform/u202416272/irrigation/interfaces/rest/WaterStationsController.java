package com.agroflow.irrigation.platform.u202416272.irrigation.interfaces.rest;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.queryservices.WaterStationQueryService;
import com.agroflow.irrigation.platform.u202416272.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u202416272.shared.application.result.Result;
import com.agroflow.irrigation.platform.u202416272.shared.interfaces.rest.resources.MessageResource;
import com.agroflow.irrigation.platform.u202416272.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * REST controller that exposes course resources and course administration endpoints.
 */
@RestController
@RequestMapping(value = "/api/v1/water-stations", produces = APPLICATION_JSON_VALUE)
@Tag(name = "WaterStations", description = "Water Stations management endpoints")
public class WaterStationsController {
    private final WaterStationQueryService waterStationQueryService;

    /**
     * Constructor
     *instance
     * @param waterStationQueryService   The {@link waterStationQueryService} instance
     */
    public WaterStationsController(WaterStationQueryService waterStationQueryService) {
        this.waterStationQueryService = waterStationQueryService;
    }


    /**
     * Get course by id
     *
     * @param courseId The course id
     * @return The {@link CourseResource} resource for the course
     */
    @GetMapping("/{courseId}")
    @Operation(summary = "Get course by ID", description = "Retrieves a specific course by its unique identifier.")
    @ApiResponses(value = {
            @ApiResponse(
                responseCode = "200",
                description = "Course found",
                content = @Content(schema = @Schema(implementation = CourseResource.class))
            ),
            @ApiResponse(responseCode = "404", description = "Course not found")
    })
    public ResponseEntity<CourseResource> getCourseById(
            @PathVariable
            @Parameter(description = "Unique course identifier", example = "1", required = true)
            Long courseId
    ) {
        var getCourseByIdQuery = new GetCourseByIdQuery(courseId);
        var course = courseQueryService.handle(getCourseByIdQuery);
        if (course.isEmpty()) return ResponseEntity.notFound().build();
        var courseEntity = course.get();
        var courseResource = CourseResourceFromEntityAssembler.toResourceFromEntity(courseEntity);
        return ResponseEntity.ok(courseResource);
    }

    /**
     * Get all courses
     *
     * @return The list of {@link CourseResource} resources for all courses
     */
    @GetMapping
    @Operation(summary = "Get all courses", description = "Retrieves a list of all available courses.")
    @ApiResponses(value = {
            @ApiResponse(
                responseCode = "200",
                description = "Courses retrieved successfully",
                content = @Content(schema = @Schema(implementation = CourseResource.class))
            )
    })
    public ResponseEntity<List<CourseResource>> getAllCourses() {
        var courses = courseQueryService.handle(new GetAllCoursesQuery());
        var courseResources = courses.stream()
                .map(CourseResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(courseResources);
    }


}