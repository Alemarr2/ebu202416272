package com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.entities;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.converters.WaterVolumePersistenceConverter;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.converters.ActiveOrderIdPersistenceConverter;
import com.agroflow.irrigation.platform.u202416272.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA persistence entity for students.
 */
@Entity
@Table(name = "supply-orders")
@Getter
@Setter
@NoArgsConstructor
public class SupplyOrderPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false)
    private Long stationId;

    @Column(nullable = false)
    private String farmCode;

    @Convert(converter = WaterVolumePersistenceConverter.class)
    @Column(name = "available_volume", nullable = false)
    private WaterVolume volumeRequested;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus orderStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}

