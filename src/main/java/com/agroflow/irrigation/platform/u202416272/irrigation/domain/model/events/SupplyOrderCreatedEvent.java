package com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.events;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.WaterVolume;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.time.LocalDateTime;

/**
 * Domain event representing the completion of a a supply.
 *
 * <p>
 * This event is published when a student successfully creating
 * </p>
 */
@Getter
public class SupplyOrderCreatedEvent extends ApplicationEvent {
    /**
     * The ID of the enrollment where the tutorial was completed.
     */
    private Long id;

    private Long stationId;

    private LocalDateTime requestedAt;

    private WaterVolume requestedVolume;



    public SupplyOrderCreatedEvent(Object source, Long orderId, Long stationId, LocalDateTime requestedAt, WaterVolume requestedVolume) {
        super(source);
        this.id = orderId;
        this.stationId = stationId;
        this.requestedAt = requestedAt;
        this.requestedVolume = requestedVolume;
    }
}
