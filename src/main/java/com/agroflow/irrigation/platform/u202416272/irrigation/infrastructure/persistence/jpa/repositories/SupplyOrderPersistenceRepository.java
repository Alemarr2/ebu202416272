package com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.repositories;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.entities.SupplyOrderPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data repository for student persistence entities.
 */
@Repository
public interface SupplyOrderPersistenceRepository extends JpaRepository<SupplyOrderPersistenceEntity, Long> {

}

