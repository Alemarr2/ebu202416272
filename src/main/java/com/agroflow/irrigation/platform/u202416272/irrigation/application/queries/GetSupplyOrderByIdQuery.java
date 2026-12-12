package com.agroflow.irrigation.platform.u202416272.irrigation.application.queries;

/**
 * Query to get supplyOrder by id.
 *
 * @param supplyOrderId The ID of the course to retrieve. Cannot be null or less than or equal to 0.
 */
public record GetSupplyOrderByIdQuery(Long supplyOrderId) {
    /**
     * Compact constructor for supplyOrderIdQuery.
     * Validates that the supplyOrderId is not null and is greater than 0.
     * @throws IllegalArgumentException if supplyOrderId is null or less than or equal to 0.
     */
    public GetSupplyOrderByIdQuery {
        if (supplyOrderId == null || supplyOrderId <= 0) throw new IllegalArgumentException("waterStation id is required.");
    }
}
