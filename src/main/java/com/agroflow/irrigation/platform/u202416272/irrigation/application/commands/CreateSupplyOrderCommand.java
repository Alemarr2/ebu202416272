package com.agroflow.irrigation.platform.u202416272.irrigation.application.commands;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

/**
 * Command to create a supply.
 */
public record CreateSupplyOrderCommand(Long stationId, String farmCode, WaterVolume requestedVolume, OrderStatus orderStatus, LocalDateTime requestedAt) {
    /**
     * Compact constructor for CreateCourseCommand.
     * Validates that title and description are not null or blank.
     * @throws IllegalArgumentException if the title or description is null or blank.
     */
    public CreateSupplyOrderCommand {
        if (stationId == null) {
            throw new IllegalArgumentException("stationId cannot be null or blank");
        }
        if (farmCode == null || farmCode.isBlank()) {
            throw new IllegalArgumentException("farmCode cannot be null or blank");
        }

        if (requestedVolume == null) {
            throw new IllegalArgumentException("volume cannot be null or blank");
        }
    }
}
