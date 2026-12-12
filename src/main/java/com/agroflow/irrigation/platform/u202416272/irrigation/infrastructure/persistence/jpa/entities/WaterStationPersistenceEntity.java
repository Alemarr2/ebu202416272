package com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.entities;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.ActiveOrderId;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.converters.ActiveOrderIdPersistenceConverter;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.converters.WaterVolumePersistenceConverter;
import com.agroflow.irrigation.platform.u202416272.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * JPA persistence entity for courses.
 */
@Entity
@Table(name = "water-stations")
@Getter
@Setter
@NoArgsConstructor
public class WaterStationPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false)
    private String stationCode;

    @Convert(converter = ActiveOrderIdPersistenceConverter.class)
    @Column(name = "activeOrder_id", nullable = false)
    private ActiveOrderId activeOrderId;

    @Convert(converter = WaterVolumePersistenceConverter.class)
    @Column(name = "available_volume", nullable = false)
    private WaterVolume waterVolume;
}

