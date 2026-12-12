package com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.OrderStatus;

import com.agroflow.irrigation.platform.u202416272.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;
import org.aspectj.weaver.ast.Or;

import java.time.LocalDateTime;

@Getter
public class SupplyOrder extends AbstractDomainAggregateRoot<SupplyOrder> {

    private Long id;

    private Long stationId;

    private String farmCode;

    private WaterVolume requestedVolume;

    private OrderStatus orderStatus;

    private LocalDateTime requestedAt;



    public SupplyOrder(Long stationId, String farmCode, WaterVolume waterVolume, OrderStatus orderStatus, LocalDateTime requestedAt) {
        this.stationId = stationId;
        this.farmCode = farmCode;
        this.requestedVolume = waterVolume;
        this.orderStatus = orderStatus;
        this.requestedAt = requestedAt;
    }


    public Long getId() {
        return id;
    }

    public Long getStationId() {
        return stationId;
    }

    public String getFarmCode() {
        return farmCode;
    }

    public WaterVolume getRequestedVolume() {
        return requestedVolume;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public LocalDateTime getRequestedAt() {
        return requestedAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setStationId(Long stationId) {
        this.stationId = stationId;
    }

    public void setFarmCode(String farmCode) {
        this.farmCode = farmCode;
    }

    public void setRequestedVolume(WaterVolume requestedVolume) {
        this.requestedVolume = requestedVolume;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public void setRequestedAt(LocalDateTime requestedAt) {
        this.requestedAt = requestedAt;
    }
}
