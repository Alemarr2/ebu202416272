package com.agroflow.irrigation.platform.u202416272.irrigation.interfaces.rest;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetWaterStationByIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queryservices.WaterStationQueryService;
import com.agroflow.irrigation.platform.u202416272.irrigation.interfaces.rest.transform.WaterStationResourceFromEntityAssembler;
import com.agroflow.irrigation.platform.u202416272.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u202416272.shared.application.result.Result;
import com.agroflow.irrigation.platform.u202416272.shared.interfaces.rest.resources.MessageResource;
import com.agroflow.irrigation.platform.u202416272.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.agroflow.irrigation.platform.u202416272.irrigation.interfaces.rest.resources.WaterStationResource;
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
     * Get all waterStations
     *
     * @return The list of {@link WaterStationResource} resources for all courses
     */
    @GetMapping
    @Operation(summary = "Get all water Stations", description = "Retrieves a list of all available waterStations.")
    @ApiResponses(value = {
            @ApiResponse(
                responseCode = "200",
                description = "Courses retrieved successfully",
                content = @Content(schema = @Schema(implementation = WaterStationResource.class))
            )
    })
    public ResponseEntity<List<WaterStationResource>> getAllWaterStations() {
        var waterStations = waterStationQueryService.handle(new GetAllWaterStationsQuery());
        var waterStationResource = waterStations.stream()
                .map(WaterStationResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(waterStationResource);
    }


}