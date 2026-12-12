package com.agroflow.irrigation.platform.u202416272.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.WaterStation;

import java.util.List;
import java.util.Optional;

/**
 * Learning course repository port.
 */
public interface WaterStationRepository {
    Optional<WaterStation> findById(Long id);

    List<WaterStation> findAll();

    WaterStation save(WaterStation waterStation);

    boolean existsById(Long id);

}

