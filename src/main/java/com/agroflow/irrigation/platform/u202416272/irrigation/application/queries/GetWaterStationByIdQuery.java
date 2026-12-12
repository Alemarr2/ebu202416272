package com.agroflow.irrigation.platform.u202416272.irrigation.application.queries;

/**
 * Query to get waterStation by id.
 *
 * @param waterStationId The ID of the course to retrieve. Cannot be null or less than or equal to 0.
 */
public record GetWaterStationByIdQuery(Long waterStationId) {
    /**
     * Compact constructor for waterStationIdQuery.
     * Validates that the waterStationId is not null and is greater than 0.
     * @throws IllegalArgumentException if waterStationId is null or less than or equal to 0.
     */
    public GetWaterStationByIdQuery {
        if (waterStationId == null || waterStationId <= 0) throw new IllegalArgumentException("waterStation id is required.");
    }
}
