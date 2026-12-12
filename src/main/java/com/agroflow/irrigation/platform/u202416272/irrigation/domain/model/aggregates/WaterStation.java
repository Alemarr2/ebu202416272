package com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.ActiveOrderId;

import com.agroflow.irrigation.platform.u202416272.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;
import org.apache.logging.log4j.util.Strings;

/**
 * WaterStation aggregate root.
 * </p>
 */
@Getter
public class WaterStation extends AbstractDomainAggregateRoot<WaterStation> {
    /**
     * The unique identifier for the course.
     */
    private Long id;

    /**
     * The title of the course.
     */
    private String stationCode;

    /**
     * The description of the course.
     */
    private WaterVolume availableVolume;

    /**
     * The learning path of the course.
     */
    private ActiveOrderId activeOrderId;

    /**
     * Default constructor for water station.
     * Initializes an empty title, description, and a new learning path.
     */
    public WaterStation(Long activeOrderId) {
        this.stationCode = Strings.EMPTY;
        this.activeOrderId = new ActiveOrderId(activeOrderId);
        this.availableVolume = new WaterVolume();
    }

    public static WaterStation reconstitute(Long id, String stationCode, WaterVolume availableVolume, ActiveOrderId activeOrderId) {
        var waterStation = new WaterStation(activeOrderId.activeOrderId());
        waterStation.id = id;
        return waterStation;
    }

}
