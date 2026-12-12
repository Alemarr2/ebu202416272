package com.agroflow.irrigation.platform.u202416272.irrigation.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * WaterStation resource.
 */
@Schema(
    name = "WaterStationResponse",
    description = "WaterStation information response",
    example = "{}"
)
public record WaterStationResource(
    @Schema(description = "WaterStation unique identifier", example = "1")
    Long id,

    @Schema(description = "WaterStation station code ", example = "Introduction to Java")
    String stationCode,

    @Schema(description = "WaterStation volume", example = "Learn Java fundamentals and best practices")
    Double volume
) {
}
