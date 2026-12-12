package com.agroflow.irrigation.platform.u202416272.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.WaterStation;

import java.util.List;
import java.util.Optional;

/**
 * Learning course repository port.
 */
public interface CourseRepository {
    Optional<WaterStation> findById(Long id);

    List<WaterStation> findAll();

    Optional<WaterStation> findByTitle(String title);

    WaterStation save(WaterStation waterStation);

    boolean existsById(Long id);

    boolean existsByTitle(String title);

    boolean existsByTitleAndIdIsNot(String title, Long id);

    void deleteById(Long id);
}

