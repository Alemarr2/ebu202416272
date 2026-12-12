package com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects;

public record ActiveOrderId(Long activeOrderId) {

    public ActiveOrderId {
        if (activeOrderId == null || activeOrderId < 1) {
            throw new IllegalArgumentException("order id cannot be null or less than 1");
        }
    }

}
