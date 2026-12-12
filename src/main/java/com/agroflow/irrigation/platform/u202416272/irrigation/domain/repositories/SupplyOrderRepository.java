package com.agroflow.irrigation.platform.u202416272.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.SupplyOrder;

import java.util.List;
import java.util.Optional;

/**
 * Learning course repository port.
 */
public interface SupplyOrderRepository {
    Optional<SupplyOrder> findById(Long id);

    List<SupplyOrder> findAll();

    SupplyOrder save(SupplyOrder course);

    boolean existsById(Long id);

}

