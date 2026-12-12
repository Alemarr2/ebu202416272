package com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.OrderStatus;

import com.agroflow.irrigation.platform.u202416272.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class SupplyOrder extends AbstractDomainAggregateRoot<SupplyOrder> {

    private Long id;

    private Long stationId;

    private String farmCode;

    private WaterVolume requestedVolume;

    private OrderStatus orderStatus;

    private LocalDateTime requestedAt;


}
