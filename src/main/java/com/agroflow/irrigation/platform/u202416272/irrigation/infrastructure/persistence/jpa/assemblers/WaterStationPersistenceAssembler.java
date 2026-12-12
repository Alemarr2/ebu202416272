package com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.entities.WaterStationPersistenceEntity;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.entities.LearningPathItemPersistenceEntity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Static assembler between course domain and persistence representations.
 */
public final class WaterStationPersistenceAssembler {

    private WaterStationPersistenceAssembler() {
    }

    public static WaterStation toDomainFromPersistence(WaterStationPersistenceEntity entity) {
        if (entity == null) return null;
        return WaterStation.reconstitute(
                entity.getId(),
                entity.getStationCode(),
                entity.getWaterVolume(),
                entity.getActiveOrderId()
        );
    }

    public static WaterStationPersistenceEntity toPersistenceFromDomain(WaterStation waterStation) {
        if (waterStation == null) return null;
        var entity = new WaterStationPersistenceEntity();
        // Only set ID if the student is being updated (has a non-null ID)
        // For new students, leave ID null to allow JPA to generate it
        if (waterStation.getId() != null) {
            entity.setId(waterStation.getId());
        }
        return entity;
    }
    }
}
