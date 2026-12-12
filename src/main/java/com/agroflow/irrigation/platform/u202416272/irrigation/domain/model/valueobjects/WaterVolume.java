package com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects;

public record WaterVolume(double amount) {

    public WaterVolume() {
        this(0);
    }


    public WaterVolume {
        if (amount <0)
            throw new IllegalArgumentException(" cannot be null or less than 0");

    }

}
